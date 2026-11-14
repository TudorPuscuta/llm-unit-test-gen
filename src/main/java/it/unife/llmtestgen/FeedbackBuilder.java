package it.unife.llmtestgen;

import java.util.ArrayList;
import java.util.List;

/** Ricava dall'output di Maven il testo breve da restituire al modello (il contesto e' piccolo). */
public class FeedbackBuilder {

    private static final int MAX_CHARS = 1800;

    public static String build(Outcome outcome, String mavenOutput) {
        List<String> lines = mavenOutput.lines().toList();
        List<String> picked = new ArrayList<>();
        if (outcome == Outcome.COMPILE_ERROR) {
            for (String l : lines)
                if (l.startsWith("[ERROR]") && (l.contains(".java") || l.trim().startsWith("[ERROR]   symbol")
                        || l.trim().startsWith("[ERROR]   location")))
                    picked.add(shorten(l));
        } else if (outcome == Outcome.TEST_FAILURE) {
            boolean in = false;
            for (String l : lines) {
                if (l.startsWith("[ERROR] Failures:") || l.startsWith("[ERROR] Errors:")) { in = true; continue; }
                if (in) {
                    if (l.startsWith("[ERROR]   ") || l.startsWith("[ERROR] ") && l.contains(":") && !l.contains("Tests run")) picked.add(shorten(l));
                    else if (l.startsWith("[INFO]") || l.isBlank()) in = false;
                }
            }
            if (picked.isEmpty())
                for (String l : lines)
                    if (l.contains("FAILURE!") || l.contains("ERROR!") || l.contains("expected:") || l.contains("Exception"))
                        picked.add(shorten(l));
        }
        if (picked.isEmpty())
            for (String l : lines) if (l.startsWith("[ERROR]")) picked.add(shorten(l));
        // elimina duplicati consecutivi e limita la lunghezza
        StringBuilder sb = new StringBuilder();
        String prev = null;
        for (String l : picked) {
            if (l.equals(prev)) continue;
            prev = l;
            if (sb.length() + l.length() > MAX_CHARS) { sb.append("... (truncated)\n"); break; }
            sb.append(l).append('\n');
        }
        return sb.length() == 0 ? "(no details available)" : sb.toString().strip();
    }

    /** Toglie il prefisso [ERROR] e il percorso assoluto, che per il modello sono rumore. */
    static String shorten(String l) {
        String s = l.replaceFirst("^\\[ERROR\\]\\s*", "");
        s = s.replaceAll("(?:[A-Za-z]:)?[^\\s:\\[]*[/\\\\]((?:[\\w$]+[/\\\\])*[\\w$]+\\.java)", "$1");
        return s.stripTrailing();
    }
}
