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

    /** Nome della prima classe dichiarata nel codice, o null. */
    public static String className(String code) {
        Matcher m = CLASS_NAME.matcher(code);
        return m.find() ? m.group(1) : null;
    }
}
