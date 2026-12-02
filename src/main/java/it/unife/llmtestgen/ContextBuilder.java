package it.unife.llmtestgen;

import java.util.*;
import java.util.regex.*;

/**
 * Contesto adattivo per i prompt v3 (ispirato all'"adaptive focal context" di ChatUniTest,
 * ma con livelli di riduzione scritti qui, in ordine di rilevanza):
 *  L1 classe ridotta (campi, costruttori, metodo intero, firme degli altri metodi) + classi collegate intere
 *  L2 come L1, ma classi collegate ridotte a firme
 *  L3 come L2, ma solo le classi collegate usate dal metodo
 *  L4 come L3, senza le firme degli altri metodi della classe
 *  L5 (v0.6.2) come L4, ma delle classi collegate solo i membri chiamati dal metodo (prove del 20/11: le firme intere
 *     di ArrayUtils e StringUtils facevano saltare ObjectUtils.mode e CharSetUtils.keep)
 * Il metodo da testare non viene mai tolto. v0.8.1: nemmeno i metodi privati della classe che chiama (anche
 * indirettamente), che restano interi a tutti i livelli: un test non li puo' chiamare, ma decidono il comportamento
 * del metodo (pilota petclinic del 1/12: senza il corpo di findPaginatedForOwnersLastName il 7B ha indovinato una
 * pagina da 10 invece che da 5, e tutti i test sono falliti).
 */
public final class ContextBuilder {

    public static final int MAX_LEVEL = 5;
    /** Stima prudente (per eccesso): misurati ~4,3 caratteri/token su OrderService con qwen2.5-coder. */
    public static final double CHARS_PER_TOKEN = 3.5;
    /** Token lasciati liberi per cio' che Ollama aggiunge al messaggio (template della chat). */
    public static final int MARGIN = 64;

    private static final Pattern TYPE_NAME = Pattern.compile("\\b([A-Z][A-Za-z0-9_]*)\\b");

    private final JavaOutline cls;
    private final JavaOutline.Member focal;
    private final Map<String, JavaOutline> related = new LinkedHashMap<>();
    private final Set<String> usedByMethod;

    public ContextBuilder(SourceReader.Target t, String methodName) {
        this.cls = JavaOutline.parse(t.classSource());
        this.focal = cls.method(methodName);
        if (focal == null) throw new IllegalArgumentException("Metodo '" + methodName + "' non trovato da JavaOutline");
        for (var e : t.related().entrySet()) {
            try {
                related.put(e.getKey(), JavaOutline.parse(e.getValue()));
            } catch (IllegalArgumentException ex) {
                // file che lo scanner non sa leggere: lo si ignora (limite dichiarato)
            }
        }
        this.usedByMethod = namesUsedByMethod();
    }

    public static int estimate(String text) {
        return (int) Math.ceil(text.length() / CHARS_PER_TOKEN);
    }

    public static int budget(Config cfg) {
        return cfg.numCtx() - cfg.numPredict() - MARGIN;
    }

    /** Import e classe da testare ridotta, con il metodo da testare per intero. */
    public String classContext(int level) {
        StringBuilder sb = new StringBuilder();
        if (!cls.imports().isEmpty()) sb.append(String.join("\n", cls.imports())).append("\n\n");
        sb.append(cls.declaration()).append(" {\n");
        for (var f : cls.of(JavaOutline.Kind.FIELD)) sb.append("    ").append(JavaOutline.shortField(f.text())).append('\n');
        for (var c : cls.of(JavaOutline.Kind.CONSTRUCTOR)) sb.append('\n').append(c.text()).append('\n');
        sb.append('\n').append(focal.text()).append('\n');
        List<JavaOutline.Member> helpers = privateHelpers();
        if (!helpers.isEmpty()) {
            sb.append("\n    // private methods called by ").append(focal.name()).append(" (full source):\n");
            for (var h : helpers) sb.append(h.text()).append('\n');
        }
        if (level < 4) {
            List<String> others = new ArrayList<>();
            for (var m : cls.members()) {
                if (m == focal || helpers.contains(m)) continue;
                if (m.kind() == JavaOutline.Kind.METHOD) others.add("    " + m.signature() + ";");
                else if (m.kind() == JavaOutline.Kind.TYPE) others.add("    " + m.signature() + " { ... }");
            }
            if (!others.isEmpty()) sb.append("\n    // other members (bodies omitted):\n").append(String.join("\n", others)).append('\n');
        }
        return sb.append('}').toString();
    }

    /** Classi del progetto collegate, intere (L1) o ridotte a firme (L2+), tutte (L1-L2) o solo quelle usate dal metodo (L3+). */
    public String dependencies(int level) {
        StringBuilder sb = new StringBuilder();
        for (var e : related.entrySet()) {
            if (level >= 3 && !usedByMethod.contains(e.getKey())) continue;
            String code = level == 1 ? e.getValue().full()
                    : level >= 5 ? calledMembers(e.getValue()) : e.getValue().signatures();
            sb.append("// ").append(e.getKey()).append(".java\n").append(code).append("\n\n");
        }
        return sb.length() == 0 ? "(none)" : sb.toString().strip();
    }

    public static String dependenciesNote(int level) {
        return switch (level) {
            case 1 -> "full source";
            case 2 -> "signatures only";
            case 3, 4 -> "only those used by the method, signatures only";
            default -> "only those used by the method, and only the members it calls";
        };
    }

    /** v0.6.2 (L5): dichiarazione della classe collegata con le sole firme dei metodi chiamati dal metodo da testare. */
    String calledMembers(JavaOutline o) {
        String body = JavaOutline.maskLiterals(focal.text());
        StringBuilder sb = new StringBuilder(o.declaration()).append(" {\n");
        for (var m : o.members()) {
            if (m.kind() != JavaOutline.Kind.METHOD && m.kind() != JavaOutline.Kind.CONSTRUCTOR) continue;
            if (Pattern.compile("\\b" + Pattern.quote(m.name()) + "\\s*\\(").matcher(body).find())
                sb.append("    ").append(m.signature()).append(";\n");
        }
        return sb.append("    // other members omitted\n}").toString();
    }

    /** v0.8.1: metodi privati della classe chiamati dal metodo da testare, anche attraverso altri metodi privati. */
    List<JavaOutline.Member> privateHelpers() {
        List<JavaOutline.Member> out = new ArrayList<>();
        Deque<String> todo = new ArrayDeque<>();
        todo.push(JavaOutline.maskLiterals(focal.text()));
        while (!todo.isEmpty()) {
            String body = todo.pop();
            for (var m : cls.members()) {
                if (m.kind() != JavaOutline.Kind.METHOD || m == focal || out.contains(m)) continue;
                if (!m.signature().matches("(?s).*\\bprivate\\b.*")) continue;
                if (Pattern.compile("\\b" + Pattern.quote(m.name()) + "\\s*\\(").matcher(body).find()) {
                    out.add(m);
                    todo.push(JavaOutline.maskLiterals(m.text()));
                }
            }
        }
        return out;
    }

    public Set<String> usedByMethod() { return usedByMethod; }

    /** v4: la classe ha dipendenze se ha campi non statici o costruttori con parametri. */
    public boolean hasDependencies() {
        for (var f : cls.of(JavaOutline.Kind.FIELD))
            if (!f.text().matches("(?s).*\\bstatic\\b.*")) return true;
        for (var c : cls.of(JavaOutline.Kind.CONSTRUCTOR))
            if (!c.signature().matches(".*\\(\\s*\\).*")) return true;
        return false;
    }

    /** Tipi nominati nel metodo, piu' i tipi dei campi che il metodo usa (es. il repository chiamato nel corpo). */
    private Set<String> namesUsedByMethod() {
        Set<String> names = new LinkedHashSet<>(typeNames(focal.text()));
        for (var f : cls.of(JavaOutline.Kind.FIELD)) {
            if (Pattern.compile("\\b" + Pattern.quote(f.name()) + "\\b").matcher(focal.text()).find())
                names.addAll(typeNames(f.text()));
        }
        names.retainAll(related.keySet());
        return names;
    }

    private static Set<String> typeNames(String code) {
        Set<String> out = new LinkedHashSet<>();
        Matcher m = TYPE_NAME.matcher(JavaOutline.maskLiterals(code));
        while (m.find()) out.add(m.group(1));
        return out;
    }
}
