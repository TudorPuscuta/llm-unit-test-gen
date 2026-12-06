package it.unife.llmtestgen;

import java.util.regex.Pattern;

/**
 * Funzioni comuni per leggere codice Java come testo, usate da JavaOutline (classe da testare) e da Pruner
 * (classe di test generata): togliere o mascherare commenti, stringhe, caratteri e text block, trovare la graffa
 * che chiude un blocco. Lavorano sui caratteri, non sono un parser Java completo (limite dichiarato).
 */
final class JavaText {

    /** Dichiarazione di un tipo: gruppo 1 = class/interface/record/enum, gruppo 2 = nome. */
    static final Pattern TYPE_DECL = Pattern.compile("\\b(class|interface|record|enum)\\s+([A-Za-z_$][\\w$]*)");
    /** Annotazioni all'inizio di una dichiarazione, con eventuali argomenti. */
    static final Pattern LEADING_ANNOTATIONS = Pattern.compile("^(?:\\s*@[\\w.]+(?:\\s*\\([^)]*\\))?)+");
    /** Nome subito prima di una parentesi aperta (nome del metodo o del costruttore). */
    static final Pattern NAME_BEFORE_PAREN = Pattern.compile("([A-Za-z_$][\\w$]*)\\s*$");

    private JavaText() {}

    /** Toglie i commenti (di riga e di blocco), lasciando intatte stringhe, caratteri e text block. */
    static String stripComments(String s) {
        StringBuilder out = new StringBuilder(s.length());
        int i = 0, n = s.length();
        while (i < n) {
            char c = s.charAt(i);
            if (c == '/' && i + 1 < n && s.charAt(i + 1) == '/') {
                while (i < n && s.charAt(i) != '\n') i++;
            } else if (c == '/' && i + 1 < n && s.charAt(i + 1) == '*') {
                int end = s.indexOf("*/", i + 2);
                i = end < 0 ? n : end + 2;
                out.append(' ');
            } else if (s.startsWith("\"\"\"", i)) {
                int end = s.indexOf("\"\"\"", i + 3);
                end = end < 0 ? n : end + 3;
                out.append(s, i, end);
                i = end;
            } else if (c == '"' || c == '\'') {
                int j = skipQuoted(s, i);
                out.append(s, i, j);
                i = j;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }

    /** Stessa lunghezza dell'input, con il contenuto di stringhe, caratteri e text block sostituito da spazi. */
    static String maskLiterals(String s) {
        char[] out = s.toCharArray();
        int i = 0, n = s.length();
        while (i < n) {
            if (s.startsWith("\"\"\"", i)) {
                int end = s.indexOf("\"\"\"", i + 3);
                end = end < 0 ? n : end + 3;
                for (int k = i + 3; k < end - 3; k++) if (out[k] != '\n') out[k] = ' ';
                i = end;
            } else if (s.charAt(i) == '"' || s.charAt(i) == '\'') {
                int j = skipQuoted(s, i);
                for (int k = i + 1; k < j - 1; k++) out[k] = ' ';
                i = j;
            } else i++;
        }
        return new String(out);
    }

    /**
     * Stessa lunghezza dell'input: commenti e contenuto di stringhe, caratteri e text block diventano spazi
     * (gli a capo restano), cosi' le posizioni corrispondono a quelle del testo originale.
     */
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

    /** Posizione della graffa che chiude quella aperta in {@code open} (testo gia' mascherato), -1 se manca. */
    static int matching(String masked, int open) {
        int d = 0;
        for (int i = open; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '{') d++;
            else if (c == '}' && --d == 0) return i;
        }
        return -1;
    }

    private static int skipQuoted(String s, int i) {
        char q = s.charAt(i);
        int j = i + 1;
        while (j < s.length()) {
            char c = s.charAt(j);
            if (c == '\\') j += 2;
            else if (c == q || c == '\n') return j + 1;
            else j++;
        }
        return s.length();
    }

    private static void blank(char[] a, int from, int to) {
        for (int k = Math.max(from, 0); k < to && k < a.length; k++) if (a[k] != '\n' && a[k] != '\r') a[k] = ' ';
    }
}
