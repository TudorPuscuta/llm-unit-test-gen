package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.*;

/**
 * Struttura essenziale del primo tipo (class, interface, record, enum) di un file Java:
 * dichiarazione, campi, costruttori, metodi. Si ottiene contando le graffe e ignorando
 * commenti, stringhe, caratteri e text block. NON e' un parser Java completo (limite dichiarato).
 */
public final class JavaOutline {

    public enum Kind { FIELD, CONSTRUCTOR, METHOD, TYPE }

    /** Un membro del tipo. signature = dichiarazione senza corpo; text = testo completo (gia' senza commenti). */
    public record Member(Kind kind, String name, String signature, String text) {}

    private static final Pattern TYPE_DECL = Pattern.compile("\\b(class|interface|record|enum)\\s+([A-Za-z_$][\\w$]*)");
    private static final Pattern LEADING_ANNOTATIONS = Pattern.compile("^(?:\\s*@[\\w.]+(?:\\s*\\([^)]*\\))?)+");
    private static final Pattern NAME_BEFORE_PAREN = Pattern.compile("([A-Za-z_$][\\w$]*)\\s*$");
    private static final Pattern FIELD_NAME = Pattern.compile("([A-Za-z_$][\\w$]*)\\s*(?:=|;|$)");

    private final String typeKind;
    private final String name;
    private final String declaration;
    private final String enumConstants;
    private final List<Member> members;
    private final String full;
    private final List<String> imports;

    private JavaOutline(String typeKind, String name, String declaration, String enumConstants,
                        List<Member> members, String full, List<String> imports) {
        this.imports = imports;
        this.typeKind = typeKind;
        this.name = name;
        this.declaration = declaration;
        this.enumConstants = enumConstants;
        this.members = members;
        this.full = full;
    }

    public String typeKind() { return typeKind; }
    public String name() { return name; }
    /** Es. "public class LoanService" oppure "public record Book(String isbn, String title, boolean available)". */
    public String declaration() { return declaration; }
    public List<Member> members() { return members; }
    /** Sorgente del tipo senza commenti, package e import. */
    public String full() { return full; }

    /** Righe "import ...;" del file. */
    public List<String> imports() { return imports; }

    public List<Member> of(Kind k) {
        return members.stream().filter(m -> m.kind() == k).toList();
    }

    /** Primo metodo con quel nome, o null. */
    public Member method(String methodName) {
        for (Member m : members) if (m.kind() == Kind.METHOD && m.name().equals(methodName)) return m;
        return null;
    }

    /** Versione con le sole firme: campi, firme dei costruttori e dei metodi, tipi annidati senza corpo. */
    public String signatures() {
        StringBuilder sb = new StringBuilder(declaration).append(" {\n");
        if (enumConstants != null && !enumConstants.isBlank()) sb.append("    ").append(enumConstants).append(";\n");
        for (Member m : members) {
            switch (m.kind()) {
                case FIELD -> sb.append("    ").append(shortField(m.text())).append('\n');
                case CONSTRUCTOR, METHOD -> sb.append("    ").append(m.signature()).append(";\n");
                case TYPE -> sb.append("    ").append(m.signature()).append(" { ... }\n");
            }
        }
        return sb.append('}').toString();
    }

    /** Un campo su una riga; se l'inizializzazione e' lunga viene omessa. */
    static String shortField(String text) {
        String one = collapse(text);
        if (one.length() <= 120) return one;
        int eq = one.indexOf('=');
        return eq > 0 ? one.substring(0, eq).strip() + " = ...;" : one;
    }

    // ------------------------------------------------------------------ analisi

    public static JavaOutline parse(String source) {
        String s = stripComments(source.replace("\r\n", "\n").replace('\r', '\n'));
        String masked = maskLiterals(s);
        int[] depth = depths(masked);

        Matcher tm = TYPE_DECL.matcher(masked);
        int typeAt = -1;
        String kind = null, name = null;
        while (tm.find()) {
            if (depth[tm.start()] == 0) { typeAt = tm.start(); kind = tm.group(1); name = tm.group(2); break; }
        }
        if (typeAt < 0) throw new IllegalArgumentException("Nessuna dichiarazione di tipo trovata");

        // inizio della dichiarazione: dopo l'ultimo ';' di livello 0 (fine di package/import), annotazioni comprese
        int declStart = 0;
        for (int i = typeAt - 1; i >= 0; i--) if (masked.charAt(i) == ';' && depth[i] == 0) { declStart = i + 1; break; }
        int open = -1;
        for (int i = tm.end(); i < masked.length(); i++) if (masked.charAt(i) == '{' && depth[i] == 0) { open = i; break; }
        if (open < 0) throw new IllegalArgumentException("Corpo del tipo non trovato");
        int close = matching(masked, open);
        String declaration = collapse(s.substring(declStart, open));
        String full = removeBlankLines(s.substring(declStart, close + 1).strip());

        int bodyStart = open + 1;
        String enumConstants = null;
        if (kind.equals("enum")) {
            int semi = -1;
            int d = 0;
            for (int i = bodyStart; i < close; i++) {
                char c = masked.charAt(i);
                if (c == '{' || c == '(') d++;
                else if (c == '}' || c == ')') d--;
                else if (c == ';' && d == 0) { semi = i; break; }
            }
            int end = semi < 0 ? close : semi;
            enumConstants = collapse(s.substring(bodyStart, end));
            bodyStart = semi < 0 ? close : semi + 1;
        }

        List<Member> members = new ArrayList<>();
        int d = 0, start = bodyStart, blockStart = -1;
        for (int i = bodyStart; i < close; i++) {
            char c = masked.charAt(i);
            if (c == '{') {
                if (d == 0) blockStart = i;
                d++;
            } else if (c == '}') {
                d--;
                if (d == 0) {
                    String prefixMasked = masked.substring(start, blockStart);
                    if (hasTopLevelEquals(prefixMasked)) continue; // inizializzazione di un campo: si arriva fino al ';'
                    addMember(members, name, s.substring(start, i + 1), masked.substring(start, i + 1));
                    start = i + 1;
                }
            } else if (c == ';' && d == 0) {
                addMember(members, name, s.substring(start, i + 1), masked.substring(start, i + 1));
                start = i + 1;
            }
        }
        List<String> imports = s.substring(0, declStart).lines().map(String::strip)
                .filter(l -> l.startsWith("import ")).toList();
        return new JavaOutline(kind, name, declaration, enumConstants, List.copyOf(members), full, imports);
    }

    private static void addMember(List<Member> out, String typeName, String text, String masked) {
        if (masked.isBlank() || masked.strip().equals(";")) return;
        String body = reindent(text);
        int brace = topLevelBrace(masked);
        String prefixMasked = brace >= 0 ? masked.substring(0, brace) : masked.strip().replaceAll(";$", "");
        String prefixText = brace >= 0 ? text.substring(0, brace) : text.strip().replaceAll(";$", "");
        // le annotazioni iniziali non servono per classificare e si tolgono anche dalla firma
        Matcher am = LEADING_ANNOTATIONS.matcher(prefixMasked);
        int cut = am.find() ? am.end() : 0;
        String pm = prefixMasked.substring(cut);
        String pt = collapse(prefixText.substring(cut));

        if (brace >= 0 && pm.isBlank() || pm.strip().equals("static")) return; // blocco di inizializzazione
        Matcher td = TYPE_DECL.matcher(pm);
        int paren = pm.indexOf('(');
        if (td.find() && (paren < 0 || td.start() < paren) && !hasTopLevelEquals(pm)) {
            out.add(new Member(Kind.TYPE, td.group(2), pt, body));
            return;
        }
        if (paren >= 0 && pm.substring(0, paren).indexOf('=') < 0) {
            Matcher nm = NAME_BEFORE_PAREN.matcher(pm.substring(0, paren));
            String n = nm.find() ? nm.group(1) : "?";
            Kind k = n.equals(typeName) ? Kind.CONSTRUCTOR : Kind.METHOD;
            out.add(new Member(k, n, pt, body));
            return;
        }
        if (brace >= 0) { // costruttore compatto di un record: "public Book {"
            String[] words = pm.strip().split("\\s+");
            if (words[words.length - 1].equals(typeName)) {
                out.add(new Member(Kind.CONSTRUCTOR, typeName, pt, body));
                return;
            }
        }
        String beforeEq = pm.contains("=") ? pm.substring(0, pm.indexOf('=')) : pm;
        Matcher fm = FIELD_NAME.matcher(beforeEq.strip());
        String fname = "?";
        while (fm.find()) fname = fm.group(1);
        out.add(new Member(Kind.FIELD, fname, pt, body));
    }

    // ------------------------------------------------------------------ utilita'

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

    /** Stessa lunghezza dell'input, con il contenuto di stringhe/caratteri/text block sostituito da spazi. */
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

    private static int[] depths(String masked) {
        int[] d = new int[masked.length() + 1];
        int cur = 0;
        for (int i = 0; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '}') cur--;
            d[i] = cur;
            if (c == '{') cur++;
        }
        d[masked.length()] = cur;
        return d;
    }

    private static int matching(String masked, int open) {
        int d = 0;
        for (int i = open; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '{') d++;
            else if (c == '}' && --d == 0) return i;
        }
        throw new IllegalArgumentException("Graffe non bilanciate");
    }

    private static int topLevelBrace(String masked) {
        int p = 0;
        for (int i = 0; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '(') p++;
            else if (c == ')') p--;
            else if (c == '{' && p == 0) return i;
        }
        return -1;
    }

    private static boolean hasTopLevelEquals(String masked) {
        int p = 0, a = 0;
        for (int i = 0; i < masked.length(); i++) {
            char c = masked.charAt(i);
            if (c == '(') p++;
            else if (c == ')') p--;
            else if (c == '<') a++;
            else if (c == '>' && a > 0) a--;
            else if (c == '=' && p == 0) {
                char next = i + 1 < masked.length() ? masked.charAt(i + 1) : ' ';
                char prev = i > 0 ? masked.charAt(i - 1) : ' ';
                if (next != '=' && prev != '=' && prev != '!' && prev != '<' && prev != '>') return true;
            }
        }
        return false;
    }

    static String collapse(String s) {
        return s.strip().replaceAll("\\s+", " ");
    }

    /** Toglie le righe vuote iniziali e porta il testo a un rientro di 4 spazi. */
    static String reindent(String text) {
        String t = text.replaceFirst("^(?:[ \\t]*\\n)+", "").stripTrailing();
        return removeBlankLines(t.stripIndent()).lines().map(l -> "    " + l).reduce((a, b) -> a + "\n" + b).orElse("");
    }

    static String removeBlankLines(String s) {
        return s.replaceAll("\\n[ \\t]*\\n(?:[ \\t]*\\n)+", "\n\n");
    }
}
