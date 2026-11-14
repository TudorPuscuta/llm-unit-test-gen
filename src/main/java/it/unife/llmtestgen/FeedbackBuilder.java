package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Ricava dall'output di Maven il testo breve da restituire al modello (il contesto e' piccolo). */
public class FeedbackBuilder {

    private static final int MAX_CHARS = 1800;
    private static final int MAX_CODE_CHARS = 120;
    private static final Pattern ERROR_COUNT = Pattern.compile("^\\[INFO\\] \\d+ errors?\\s*$");
    private static final Pattern JAVA_PATH = Pattern.compile("(?:[^\\s\\[\\]()]*[/\\\\])?([\\w$]+\\.java)");
    /** Intestazione del dettaglio di un test fallito: "[ERROR] pkg.Classe.metodo -- Time elapsed: 0.01 s <<< FAILURE!" */
    private static final Pattern TEST_HEADER = Pattern.compile("^\\[ERROR\\] (?:[\\w$]+\\.)*([\\w$]+)\\.([\\w$]+) -- Time elapsed: .*<<< (?:FAILURE|ERROR)!\\s*$");
    /** Riferimento a una riga di un file: "X.java:50" oppure "X.java:[8,32]". */
    private static final Pattern LINE_REF = Pattern.compile("([\\w$]+)\\.java:\\[?(\\d+)");
    /** Riga dello stack trace, es. "\tat it.unife.x.Test.metodo(Test.java:50)" o "\tat java.base/java.util.Optional.ifPresent(Optional.java:178)". */
    private static final Pattern STACK = Pattern.compile("^\\s+at (\\S+)\\(([^)]*)\\)");
    /** Riga di Mockito con lo stub inutile: "  1. -> at pkg.Test.setUp(Test.java:41)". */
    private static final Pattern MOCKITO_REF = Pattern.compile("^\\s*\\d+\\. -> at (?:[\\w$]+\\.)*([\\w$<>]+)\\(([\\w$]+\\.java:\\d+)\\)");

    /** Come prima di F1 (senza il testo delle righe citate). */
    public static String build(Outcome outcome, String mavenOutput) {
        return build(outcome, mavenOutput, null);
    }

    /**
     * @param testCode codice del test appena provato: serve ad aggiungere il testo delle righe citate
     *                 (il modello non vede i numeri di riga). Puo' essere null.
     */
    public static String build(Outcome outcome, String mavenOutput, String testCode) {
        List<String> lines = mavenOutput.lines().toList();
        List<String> picked = new ArrayList<>();
        if (outcome == Outcome.COMPILE_ERROR) {
            // Maven stampa gli errori due volte: ci si limita al primo blocco, che contiene anche le righe symbol/location
            boolean in = false;
            for (String l : lines) {
                if (l.contains("COMPILATION ERROR")) { in = true; continue; }
                if (!in) continue;
                if (ERROR_COUNT.matcher(l).matches()) break;
                if (l.startsWith("[ERROR]") && l.contains(".java")) picked.add(shorten(l));
                else if (!l.startsWith("[") && !l.isBlank()) picked.add(l.strip());
            }
        } else if (outcome == Outcome.TEST_FAILURE) {
            picked.addAll(testDetails(lines));
            if (picked.isEmpty()) { // formato inatteso: riepilogo finale come prima
                boolean in = false;
                for (String l : lines) {
                    if (l.startsWith("[ERROR] Failures:") || l.startsWith("[ERROR] Errors:")) { in = true; continue; }
                    if (in) {
                        if (l.startsWith("[ERROR]   ") || l.startsWith("[ERROR] ") && l.contains(":") && !l.contains("Tests run")) picked.add(shorten(l));
                        else if (l.startsWith("[INFO]") || l.isBlank()) in = false;
                    }
                }
            }
            if (picked.isEmpty())
                for (String l : lines)
                    if (l.contains("FAILURE!") || l.contains("ERROR!") || l.contains("expected:") || l.contains("Exception"))
                        picked.add(shorten(l));
        }
        if (picked.isEmpty())
            for (String l : lines) if (l.startsWith("[ERROR]")) picked.add(shorten(l));
        if (testCode != null) picked = withCodeLines(picked, testCode, CodeExtractor.className(testCode));
        // elimina i duplicati (mantenendo l'ordine) e limita la lunghezza
        StringBuilder sb = new StringBuilder();
        Set<String> seen = new HashSet<>();
        for (String l : picked) {
            // le righe "unnecessary stubbing in ..." si ripetono per ogni test che le riguarda; il resto si scrive una volta
            if (!seen.add(l) && !l.startsWith("  unnecessary stubbing in ")) continue;
            if (sb.length() + l.length() > MAX_CHARS) { sb.append("... (truncated)\n"); break; }
            sb.append(l).append('\n');
        }
        return sb.length() == 0 ? "(no details available)" : sb.toString().strip();
    }

    /**
     * Dettaglio di ogni test fallito (blocchi "[ERROR] Classe.test -- Time elapsed ... <<< FAILURE!"):
     * eccezione e messaggio, righe di Mockito sugli stub inutili, prima riga dello stack nella classe di test.
     */
    static List<String> testDetails(List<String> lines) {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            Matcher h = TEST_HEADER.matcher(lines.get(i));
            if (!h.matches()) continue;
            String testClass = h.group(1), test = h.group(2);
            String header = null;
            List<String> body = new ArrayList<>();
            String where = null;
            int j = i + 1;
            for (; j < lines.size(); j++) {
                String l = lines.get(j);
                if (l.startsWith("[")) break;
                Matcher st = STACK.matcher(l);
                if (st.find()) {
                    if (where == null && st.group(2).startsWith(testClass + ".java:")) where = st.group(2);
                    continue;
                }
                if (l.isBlank()) continue;
                if (header == null) { header = test + ": " + simpleException(l.strip()); continue; }
                Matcher mr = MOCKITO_REF.matcher(l);
                if (mr.find()) { body.add("  unnecessary stubbing in " + mr.group(1) + ", " + mr.group(2)); continue; }
                String s = l.strip()
                        .replace(" (click to navigate to relevant line of code)", "")
                        .replace(" More info: javadoc for UnnecessaryStubbingException class.", "");
                if (s.startsWith("Clean & maintainable") || s.startsWith("Following stubbings are unnecessary")) continue;
                body.add("  " + s);
            }
            if (header == null) header = test + ": failed";
            out.add(where == null ? header : header + "  (at " + where + ")");
            out.addAll(body);
            i = j - 1;
        }
        return out;
    }

    /** "org.mockito.exceptions.misusing.UnnecessaryStubbingException: x" -> "UnnecessaryStubbingException: x". */
    static String simpleException(String l) {
        return l.replaceFirst("^(?:[a-z_$][\\w$]*\\.)+([A-Z][\\w$]*)", "$1").strip();
    }

    /** Dopo ogni riga che cita una riga del test, aggiunge il testo di quella riga. */
    static List<String> withCodeLines(List<String> picked, String testCode, String testClass) {
        if (testClass == null) return picked;
        String[] code = testCode.replace("\r\n", "\n").split("\n", -1);
        List<String> out = new ArrayList<>();
        for (String l : picked) {
            out.add(l);
            Matcher m = LINE_REF.matcher(l);
            while (m.find()) {
                if (!m.group(1).equals(testClass)) continue;
                int n = Integer.parseInt(m.group(2));
                if (n < 1 || n > code.length) continue;
                String c = code[n - 1].strip();
                if (c.length() > MAX_CODE_CHARS) c = c.substring(0, MAX_CODE_CHARS) + " ...";
                if (!c.isEmpty()) out.add("    line " + n + ": " + c);
                break;
            }
        }
        return out;
    }

    /** Toglie il prefisso [ERROR] e il percorso del file, che per il modello sono rumore. */
    static String shorten(String l) {
        String s = l.replaceFirst("^\\[ERROR\\]\\s*", "");
        s = JAVA_PATH.matcher(s).replaceAll("$1");
        return s.stripTrailing();
    }
}
