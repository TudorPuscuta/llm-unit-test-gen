package it.unife.llmtestgen;

import java.util.regex.*;

/** Estrae il codice Java dalla risposta del modello. */
public class CodeExtractor {

    private static final Pattern FENCE = Pattern.compile("```(?:java|Java)?[ \\t]*\\r?\\n(.*?)```", Pattern.DOTALL);
    private static final Pattern THINK = Pattern.compile("(?s)<think>.*?</think>");
    private static final Pattern CLASS_NAME = Pattern.compile("\\bclass\\s+(\\w+)");

    /** @return il codice, o null se non sembra Java */
    public static String extract(String response) {
        String text = THINK.matcher(response == null ? "" : response).replaceAll("");
        Matcher m = FENCE.matcher(text);
        String best = null;
        while (m.find()) { // se ci sono piu' blocchi prende il piu' lungo che contiene una classe
            String c = m.group(1);
            if (c.contains("class ") && (best == null || c.length() > best.length())) best = c;
        }
        if (best == null) {
            // blocco aperto e mai chiuso (risposta tagliata da num_predict)
            int i = text.indexOf("```");
            if (i >= 0) {
                String rest = text.substring(i + 3);
                int nl = rest.indexOf('\n');
                if (nl >= 0) rest = rest.substring(nl + 1);
                if (rest.contains("class ")) best = rest;
            } else if (text.contains("class ") && text.contains("@Test")) {
                best = text;
            }
        }
        return best == null ? null : best.strip() + "\n";
    }

    /** Risultato del recupero di una risposta troncata: codice chiuso e numero di metodi @Test completi tenuti. */
    public record Recovered(String code, int tests) {}

    /**
     * v0.6.3: recupera una risposta troncata al limite di token. Tiene la classe fino all'ultimo membro completo
     * (l'ultima graffa che riporta la profondita' a 1, ignorando stringhe, caratteri e commenti), scarta il pezzo
     * incompleto dopo e chiude la classe. Prove del 21/11: 13 risposte del 9B su 27 troncate, 3 metodi su 10 persi.
     * @return il codice recuperato, oppure null se non resta nemmeno un metodo @Test completo
     */
    public static Recovered recoverTruncated(String response) {
        String code = extract(response);
        if (code == null) return null;
        Matcher cm = CLASS_NAME.matcher(code);
        if (!cm.find()) return null;
        int open = code.indexOf('{', cm.end());
        if (open < 0) return null;
        int depth = 0, lastCut = -1;
        for (int i = open; i < code.length(); i++) {
            char c = code.charAt(i);
            char next = i + 1 < code.length() ? code.charAt(i + 1) : 0;
            if (c == '/' && next == '/') { int e = code.indexOf('\n', i); if (e < 0) break; i = e; continue; }
            if (c == '/' && next == '*') { int e = code.indexOf("*/", i + 2); if (e < 0) break; i = e + 1; continue; }
            if (c == '"' || c == '\'') {
                int j = i + 1;
                while (j < code.length() && code.charAt(j) != c && code.charAt(j) != '\n') {
                    if (code.charAt(j) == '\\') j++;
                    j++;
                }
                if (j >= code.length()) break;
                i = j;
                continue;
            }
            if (c == '{') depth++;
            else if (c == '}') {
                depth--;
                if (depth == 1) lastCut = i + 1;
                if (depth == 0) return null; // la classe e' gia' chiusa: non e' un troncamento da recuperare
            }
        }
        if (lastCut < 0) return null;
        String kept = code.substring(0, lastCut);
        int tests = 0;
        Matcher t = Pattern.compile("@Test\\b").matcher(kept);
        while (t.find()) tests++;
        if (tests == 0) return null;
        return new Recovered(kept.stripTrailing() + "\n}\n", tests);
    }

    /** Nome della prima classe dichiarata nel codice, o null. */
    public static String className(String code) {
        Matcher m = CLASS_NAME.matcher(code);
        return m.find() ? m.group(1) : null;
    }
}
