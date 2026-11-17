package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.*;

/**
 * Potatura (v0.3.0): toglie da una classe di test i metodi indicati (quelli che falliscono), lasciando il resto
 * del file com'e'. Come JavaOutline, conta le graffe ignorando commenti, stringhe, caratteri e text block;
 * lavora sul testo originale, quindi gli altri metodi, i commenti e la formattazione non cambiano.
 */
public final class Pruner {

    /** Un metodo della classe di test: nome, posizione nel testo [start, end) e se ha l'annotazione @Test. */
    public record MethodRange(String name, int start, int end, boolean isTest) {}

    /** Esito: codice potato, test tolti, nomi chiesti ma non trovati come metodi della classe. */
    public record Result(String code, List<String> removed, List<String> notFound) {}

    private static final Pattern TYPE_DECL = Pattern.compile("\\b(class|interface|record|enum)\\s+([A-Za-z_$][\\w$]*)");
    private static final Pattern LEADING_ANNOTATIONS = Pattern.compile("^(?:\\s*@[\\w.]+(?:\\s*\\([^)]*\\))?)+");
    private static final Pattern NAME_BEFORE_PAREN = Pattern.compile("([A-Za-z_$][\\w$]*)\\s*$");
    private static final Pattern TEST_ANNOTATION = Pattern.compile("@(?:org\\.junit\\.jupiter\\.api\\.)?(?:Test|ParameterizedTest|RepeatedTest|TestFactory|TestTemplate)\\b");

    private Pruner() {}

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
        boolean isTest = TEST_ANNOTATION.matcher(code.substring(start, brace)).find();
        out.add(new MethodRange(nm.group(1), cut, stop, isTest));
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
