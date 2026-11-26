package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.*;

/**
 * Potatura (v0.3.0): toglie da una classe di test i metodi indicati (quelli che falliscono), lasciando il resto
 * del file com'e'. Dalla v0.6.0 (indicazione del professore) i test che falliscono non si tolgono piu': si disattivano
 * con @Disabled e il motivo del fallimento (metodo disable), cosi' restano nel file e sono tracciati. Come JavaOutline, conta le graffe ignorando commenti, stringhe, caratteri e text block;
 * lavora sul testo originale, quindi gli altri metodi, i commenti e la formattazione non cambiano.
 */
public final class Pruner {

    /** Un metodo della classe di test: nome, posizione nel testo [start, end), se ha @Test e se ha gia' @Disabled. */
    public record MethodRange(String name, int start, int end, boolean isTest, boolean disabled) {}

    /** Esito di disable: codice con i test disattivati, test disattivati, nomi chiesti ma non trovati. */
    public record DisableResult(String code, List<String> disabled, List<String> notFound) {}

    /** Esito: codice potato, test tolti, nomi chiesti ma non trovati come metodi della classe. */
    public record Result(String code, List<String> removed, List<String> notFound) {}

    private static final Pattern TYPE_DECL = Pattern.compile("\\b(class|interface|record|enum)\\s+([A-Za-z_$][\\w$]*)");
    private static final Pattern LEADING_ANNOTATIONS = Pattern.compile("^(?:\\s*@[\\w.]+(?:\\s*\\([^)]*\\))?)+");
    private static final Pattern NAME_BEFORE_PAREN = Pattern.compile("([A-Za-z_$][\\w$]*)\\s*$");
    private static final Pattern TEST_ANNOTATION = Pattern.compile("@(?:org\\.junit\\.jupiter\\.api\\.)?(?:Test|ParameterizedTest|RepeatedTest|TestFactory|TestTemplate)\\b");
    private static final Pattern DISABLED_ANNOTATION = Pattern.compile("@(?:org\\.junit\\.jupiter\\.api\\.)?Disabled\\b");
    private static final String DISABLED_IMPORT = "import org.junit.jupiter.api.Disabled;";
    /** Lunghezza massima del motivo scritto in @Disabled. */
    static final int MAX_REASON = 160;

    private Pruner() {}

    /** Nomi dei test ancora attivi (senza @Disabled), in ordine. */
    public static List<String> activeTestMethodNames(String code) {
        List<String> out = new ArrayList<>();
        for (MethodRange m : methods(code)) if (m.isTest() && !m.disabled()) out.add(m.name());
        return out;
    }

    /**
     * v0.6.0: disattiva i test indicati aggiungendo, sopra la loro annotazione @Test, la riga
     * {@code @Disabled("Fallisce sul codice attuale: <motivo>")} con la stessa indentazione; aggiunge l'import se manca.
     * I test gia' disattivati non si toccano. reasons: nome del test -> motivo (puo' mancare).
     */
    public static DisableResult disable(String code, Collection<String> names, Map<String, String> reasons) {
        Set<String> wanted = new LinkedHashSet<>(names);
        String masked = maskCommentsAndLiterals(code);
        List<MethodRange> hit = new ArrayList<>();
        Set<String> found = new HashSet<>();
        for (MethodRange m : methods(code))
            if (m.isTest() && wanted.contains(m.name())) { found.add(m.name()); if (!m.disabled()) hit.add(m); }
        List<String> notFound = new ArrayList<>();
        for (String w : wanted) if (!found.contains(w)) notFound.add(w);
        StringBuilder sb = new StringBuilder(code);
        String nl = code.contains("\r\n") ? "\r\n" : "\n";
        hit.sort(Comparator.comparingInt(MethodRange::start).reversed());
        List<String> disabled = new ArrayList<>();
        for (MethodRange m : hit) {
            Matcher ta = TEST_ANNOTATION.matcher(masked);
            if (!ta.find(m.start()) || ta.start() >= m.end()) continue;
            int at = ta.start();
            int lineStart = code.lastIndexOf('\n', at - 1) + 1;
            String indent = code.substring(lineStart, at).isBlank() ? code.substring(lineStart, at) : "";
            String line = indent + "@Disabled(\"" + reasonLiteral(reasons.get(m.name())) + "\")" + (indent.isEmpty() && lineStart != at ? " " : nl);
            if (indent.isEmpty() && lineStart != at) sb.insert(at, line); else sb.insert(lineStart, line);
            disabled.add(0, m.name());
        }
        String out = disabled.isEmpty() ? code : addDisabledImport(sb.toString());
        return new DisableResult(out, disabled, notFound);
    }

    /** Testo del motivo dentro le virgolette di @Disabled: una riga, virgolette e barre protette, lunghezza limitata. */
    static String reasonLiteral(String reason) {
        String r = "Fallisce sul codice attuale" + (reason == null || reason.isBlank() ? "" : ": " + reason.strip());
        r = r.replaceAll("\\s+", " ");
        if (r.length() > MAX_REASON) r = r.substring(0, MAX_REASON - 3).stripTrailing() + "...";
        return r.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /** Aggiunge import org.junit.jupiter.api.Disabled se manca (dopo l'ultimo import, o dopo il package). */
    static String addDisabledImport(String code) {
        String masked = maskCommentsAndLiterals(code);
        if (masked.contains(DISABLED_IMPORT) || masked.matches("(?s).*import\\s+org\\.junit\\.jupiter\\.api\\.\\*\\s*;.*")) return code;
        Matcher im = Pattern.compile("(?m)^\\s*import\\s+[^;]+;[ \\t]*\\r?\\n?").matcher(masked);
        int pos = -1;
        while (im.find()) pos = im.end();
        if (pos < 0) {
            Matcher pk = Pattern.compile("(?m)^\\s*package\\s+[^;]+;[ \\t]*\\r?\\n?").matcher(masked);
            pos = pk.find() ? pk.end() : 0;
        }
        String nl = code.contains("\r\n") ? "\r\n" : "\n";
        String prefix = pos > 0 && code.charAt(pos - 1) != '\n' ? nl : "";
        return code.substring(0, pos) + prefix + DISABLED_IMPORT + nl + code.substring(pos);
    }

    /** Nomi dei metodi di test (@Test, @ParameterizedTest, ...) del primo tipo del file, in ordine. */
    public static List<String> testMethodNames(String code) {
        List<String> out = new ArrayList<>();
        for (MethodRange m : methods(code)) if (m.isTest()) out.add(m.name());
        return out;
    }

    /** Toglie i metodi di test con i nomi dati (con annotazioni, commenti che li precedono e riga vuota). */
    public static Result prune(String code, Collection<String> toRemove) {
        Set<String> wanted = new LinkedHashSet<>(toRemove);
        List<MethodRange> ranges = methods(code);
        List<MethodRange> hit = new ArrayList<>();
        for (MethodRange m : ranges) if (m.isTest() && wanted.contains(m.name())) hit.add(m);
        Set<String> found = new HashSet<>();
        hit.forEach(m -> found.add(m.name()));
        List<String> notFound = new ArrayList<>();
        for (String w : wanted) if (!found.contains(w)) notFound.add(w);
        StringBuilder sb = new StringBuilder(code);
        // dal fondo verso l'inizio, cosi' le posizioni dei metodi precedenti restano valide
        hit.sort(Comparator.comparingInt(MethodRange::start).reversed());
        for (MethodRange m : hit) sb.delete(m.start(), m.end());
        List<String> removed = new ArrayList<>();
        for (MethodRange m : ranges) if (found.contains(m.name()) && m.isTest() && !removed.contains(m.name())) removed.add(m.name());
        return new Result(sb.toString(), removed, notFound);
    }

    /** v0.7.0: un errore di compilazione della classe di test: riga (da 1) e messaggio di javac. */
    public record CompileError(int line, String message) {}

    /** v0.7.0: test che contengono le righe con errori; outside = righe che non stanno dentro nessun test. */
    public record TestsAtLines(Map<String, String> tests, List<Integer> outside) {}

    /**
     * v0.7.0: errori di compilazione della classe di test letti dall'output di Maven, righe del tipo
     * {@code [ERROR] /.../XxxLlmTest.java:[60,9] messaggio}. Maven li stampa due volte: si tengono una volta sola.
     */
    public static List<CompileError> compileErrors(String mavenOutput, String testClass) {
        Pattern p = Pattern.compile("(?m)^\\[ERROR\\]\\s+\\S*?" + Pattern.quote(testClass) + "\\.java:\\[(\\d+),\\d+\\]\\s*(.*)$");
        Map<String, CompileError> seen = new LinkedHashMap<>();
        Matcher m = p.matcher(mavenOutput);
        while (m.find()) {
            CompileError e = new CompileError(Integer.parseInt(m.group(1)), m.group(2).strip());
            seen.putIfAbsent(e.line() + "|" + e.message(), e);
        }
        return new ArrayList<>(seen.values());
    }

    /**
     * v0.7.0: per ogni errore trova il metodo @Test che contiene la sua riga. tests: nome del test -> primo
     * messaggio di errore; outside: righe fuori dai test (import, campi, @BeforeEach, metodi di appoggio).
     */
    public static TestsAtLines testsAtLines(String code, List<CompileError> errors) {
        List<Integer> lineStart = new ArrayList<>();
        lineStart.add(0);
        for (int i = 0; i < code.length(); i++) if (code.charAt(i) == '\n') lineStart.add(i + 1);
        List<MethodRange> ms = methods(code);
        Map<String, String> tests = new LinkedHashMap<>();
        List<Integer> outside = new ArrayList<>();
        for (CompileError e : errors) {
            if (e.line() < 1 || e.line() > lineStart.size()) { outside.add(e.line()); continue; }
            int off = lineStart.get(e.line() - 1);
            MethodRange hit = null;
            for (MethodRange m : ms) if (m.isTest() && m.start() <= off && off < m.end()) { hit = m; break; }
            if (hit == null) outside.add(e.line());
            else tests.putIfAbsent(hit.name(), e.message());
        }
        return new TestsAtLines(tests, outside);
    }

    /** Metodi del primo tipo del file, con la loro posizione nel testo originale. */
    static List<MethodRange> methods(String code) {
        String masked = maskCommentsAndLiterals(code);
        Matcher tm = TYPE_DECL.matcher(masked);
        int open = -1;
        while (tm.find()) {
            if (depthAt(masked, tm.start()) != 0) continue;
            for (int i = tm.end(); i < masked.length(); i++) if (masked.charAt(i) == '{') { open = i; break; }
            break;
        }
        List<MethodRange> out = new ArrayList<>();
        if (open < 0) return out;
        int close = matching(masked, open);
        if (close < 0) return out;

        int d = 0, start = open + 1, blockStart = -1;
        for (int i = open + 1; i < close; i++) {
            char c = masked.charAt(i);
            if (c == '{') {
                if (d == 0) blockStart = i;
                d++;
            } else if (c == '}') {
                d--;
                if (d == 0) {
                    String prefix = masked.substring(start, blockStart);
                    Matcher pa = LEADING_ANNOTATIONS.matcher(prefix);
                    String body = pa.find() ? prefix.substring(pa.end()) : prefix;
                    int par = body.indexOf('(');
                    if (body.substring(0, par < 0 ? body.length() : par).contains("=")) continue; // inizializzazione di un campo
                    addMethod(out, code, masked, start, blockStart, i + 1);
                    start = i + 1;
                }
            } else if (c == ';' && d == 0) {
                start = i + 1;
            }
        }
        return out;
    }

    private static void addMethod(List<MethodRange> out, String code, String masked, int start, int brace, int end) {
        String prefix = masked.substring(start, brace);
        Matcher am = LEADING_ANNOTATIONS.matcher(prefix);
        String annotations = am.find() ? prefix.substring(0, am.end()) : "";
        String rest = prefix.substring(annotations.length());
        int paren = rest.indexOf('(');
        if (paren < 0 || TYPE_DECL.matcher(rest.substring(0, paren)).find()) return; // classe annidata o blocco
        Matcher nm = NAME_BEFORE_PAREN.matcher(rest.substring(0, paren));
        if (!nm.find()) return;
        // il taglio parte dall'inizio della riga del primo carattere non vuoto e include l'a capo finale
        int first = start;
        while (first < brace && Character.isWhitespace(code.charAt(first))) first++;
        int lineStart = code.lastIndexOf('\n', first - 1) + 1;
        if (lineStart < start) lineStart = start;
        // se prima c'e' una riga vuota la togliamo insieme al metodo
        int cut = lineStart;
        int prevNl = code.lastIndexOf('\n', lineStart - 2);
        if (lineStart >= 1 && prevNl + 1 >= start && code.substring(prevNl + 1, lineStart).isBlank()) cut = prevNl + 1;
        int stop = end;
        while (stop < code.length() && (code.charAt(stop) == ' ' || code.charAt(stop) == '\t' || code.charAt(stop) == '\r')) stop++;
        if (stop < code.length() && code.charAt(stop) == '\n') stop++;
        String head = masked.substring(start, brace);
        boolean isTest = TEST_ANNOTATION.matcher(head).find();
        boolean disabled = DISABLED_ANNOTATION.matcher(head).find();
        out.add(new MethodRange(nm.group(1), cut, stop, isTest, disabled));
    }

    /** Stessa lunghezza dell'input: commenti, stringhe, caratteri e text block diventano spazi (gli a capo restano). */
    static String maskCommentsAndLiterals(String s) {
        char[] out = s.toCharArray();
        int i = 0, n = s.length();
        while (i < n) {
            char c = s.charAt(i);
            int end;
            if (c == '/' && i + 1 < n && s.charAt(i + 1) == '/') {
                end = s.indexOf('\n', i);
                if (end < 0) end = n;
                blank(out, i, end);
            } else if (c == '/' && i + 1 < n && s.charAt(i + 1) == '*') {
                end = s.indexOf("*/", i + 2);
                end = end < 0 ? n : end + 2;
                blank(out, i, end);
            } else if (s.startsWith("\"\"\"", i)) {
                end = s.indexOf("\"\"\"", i + 3);
                end = end < 0 ? n : end + 3;
                blank(out, i + 3, end - 3);
            } else if (c == '"' || c == '\'') {
                end = i + 1;
                while (end < n) {
                    char e = s.charAt(end);
                    if (e == '\\') end += 2;
                    else if (e == c || e == '\n') { end++; break; }
                    else end++;
                }
                end = Math.min(end, n);
                blank(out, i + 1, end - 1);
            } else { i++; continue; }
            i = end;
        }
        return new String(out);
    }

    private static void blank(char[] a, int from, int to) {
        for (int k = Math.max(from, 0); k < to && k < a.length; k++) if (a[k] != '\n' && a[k] != '\r') a[k] = ' ';
    }

    private static int depthAt(String masked, int pos) {
        int d = 0;
        for (int i = 0; i < pos; i++) {
            char c = masked.charAt(i);
            if (c == '{') d++;
            else if (c == '}') d--;
        }
        return d;
    }

    private static int matching(String masked, int open) {
        int d = 0;
        for (int i = open; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '{') d++;
            else if (c == '}' && --d == 0) return i;
        }
        return -1;
    }
}
