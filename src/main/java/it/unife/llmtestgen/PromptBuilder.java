package it.unife.llmtestgen;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Compone i prompt a partire dai modelli in src/main/resources/prompts. */
public class PromptBuilder {

    /** Minimo di token garantito al messaggio di errore nei prompt di riparazione v3. */
    public static final int MIN_FEEDBACK_TOKENS = 300;

    /**
     * Prompt pronto. level = livello di contesto usato (0 = v1/v2, senza livelli);
     * estimatedTokens = stima a caratteri; skipped = non sta nel budget nemmeno al livello 4;
     * levelsTried = stima per ogni livello provato (solo v3).
     */
    public record Built(String text, int level, int estimatedTokens, boolean skipped, List<String> levelsTried) {}

    private final String version;
    private final int budget;
    private ContextBuilder ctx; // creato alla prima richiesta v3

    public PromptBuilder(String version, int budget) {
        this.version = version;
        this.budget = budget;
    }

    public boolean adaptive() { return version.equals("v3") || version.equals("v4"); }

    public int budget() { return budget; }

    public static String template(String name) throws IOException {
        try (InputStream in = PromptBuilder.class.getResourceAsStream("/prompts/" + name)) {
            if (in == null) throw new IOException("Prompt mancante: " + name);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    static String fill(String tpl, Map<String, String> vars) {
        String out = tpl;
        for (var e : vars.entrySet()) out = out.replace("{{" + e.getKey() + "}}", e.getValue());
        return out;
    }

    private static Map<String, String> base(SourceReader.Target t, String method) {
        String rule = t.packageName().isEmpty()
                ? "Use no package declaration"
                : "Use the package declaration \"package " + t.packageName() + ";\"";
        return new java.util.HashMap<>(Map.of(
                "METHOD", method, "CLASS", t.className(), "PACKAGE_RULE", rule,
                "CLASS_SOURCE", t.classSource(), "METHOD_SOURCE", t.methodSource(),
                "CONTEXT", t.context()));
    }

    private Map<String, String> baseV3(SourceReader.Target t, String method, int level) {
        if (ctx == null) ctx = new ContextBuilder(t, method);
        Map<String, String> v = base(t, method);
        v.remove("CLASS_SOURCE");
        v.remove("METHOD_SOURCE");
        v.put("CLASS_CONTEXT", ctx.classContext(level));
        v.put("CONTEXT", ctx.dependencies(level));
        v.put("DEPS_NOTE", ContextBuilder.dependenciesNote(level));
        v.put("MOCKITO_RULE", mockitoRule(t.className(), method, isStaticMethod(t.methodSource(), method),
                ctx.hasDependencies()));
        return v;
    }

    /** Prompt di generazione; note != null aggiunge una riga (dopo una risposta troncata o senza codice). */
    public Built generate(SourceReader.Target t, String method, String note) throws IOException {
        String suffix = note == null ? "" : "\nImportant: " + note + "\n";
        if (!adaptive()) {
            String text = fill(template("generate_" + version + ".txt"), base(t, method)) + suffix;
            return new Built(text, 0, ContextBuilder.estimate(text), false, List.of());
        }
        String tpl = template("generate_" + version + ".txt");
        List<String> tried = new ArrayList<>();
        String text = null;
        int est = 0;
        for (int level = 1; level <= ContextBuilder.MAX_LEVEL; level++) {
            text = fill(tpl, baseV3(t, method, level)) + suffix;
            est = ContextBuilder.estimate(text);
            tried.add("L" + level + "=" + est);
            if (est <= budget) return new Built(text, level, est, false, tried);
        }
        return new Built(text, ContextBuilder.MAX_LEVEL, est, true, tried);
    }

    /** note != null aggiunge una riga in fondo (es. quando il modello ha restituito lo stesso codice). */
    public Built repair(SourceReader.Target t, String method, String testCode,
                        Outcome outcome, String feedback, String note) throws IOException {
        String suffix = note == null ? "" : "\nImportant: " + note + "\n";
        if (!adaptive()) {
            Map<String, String> v = base(t, method);
            putRepairVars(v, testCode, outcome, feedback);
            String text = fill(template("repair_" + version + ".txt"), v) + suffix;
            return new Built(text, 0, ContextBuilder.estimate(text), false, List.of());
        }
        String tpl = template("repair_" + version + ".txt");
        List<String> tried = new ArrayList<>();
        String text = null;
        int est = 0;
        for (int level = 1; level <= ContextBuilder.MAX_LEVEL; level++) {
            Map<String, String> v = baseV3(t, method, level);
            putRepairVars(v, testCode, outcome, "");
            int fixed = ContextBuilder.estimate(fill(tpl, v) + suffix);
            int free = budget - fixed;
            putRepairVars(v, testCode, outcome, feedback);
            text = fill(tpl, v) + suffix;
            est = ContextBuilder.estimate(text);
            tried.add("L" + level + "=" + est);
            if (est <= budget) return new Built(text, level, est, false, tried);
            if (free >= MIN_FEEDBACK_TOKENS) { // c'e' spazio per una parte dell'errore: lo si accorcia
                putRepairVars(v, testCode, outcome, trimFeedback(feedback, free));
                text = fill(tpl, v) + suffix;
                est = ContextBuilder.estimate(text);
                tried.set(tried.size() - 1, "L" + level + "=" + est + " (feedback accorciato)");
                return new Built(text, level, est, false, tried);
            }
        }
        return new Built(text, ContextBuilder.MAX_LEVEL, est, true, tried);
    }

    /**
     * v4: la regola su Mockito la decide il programma, guardando se la classe ha dipendenze (campi non statici).
     * v0.6.1: se il metodo e' statico si chiede di chiamarlo direttamente, senza creare l'oggetto (prova pilota
     * del 18/11: "new Util()" con costruttore privato, il 9B obbediva alla regola e non compilava mai).
     */
    static String mockitoRule(String cls, String method, boolean isStatic, boolean hasDependencies) {
        if (isStatic)
            return method + " is static: call it directly as " + cls + "." + method + "(...). Do not create a "
                    + cls + " object (its constructor may be private) and do not use Mockito.";
        return hasDependencies
                ? "Use Mockito to isolate the dependencies of " + cls + ": @ExtendWith(MockitoExtension.class), one @Mock for each dependency and @InjectMocks for the " + cls + " object."
                : cls + " has no dependencies: do not use Mockito at all, create the object with new " + cls + "().";
    }

    /** v0.6.1: vero se nell'intestazione del metodo (prima del nome, commenti esclusi) c'e' la parola static. */
    static boolean isStaticMethod(String methodSource, String method) {
        if (methodSource == null) return false;
        String s = methodSource.replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        int i = s.indexOf(method + "(");
        return i > 0 && s.substring(0, i).matches("(?s).*\\bstatic\\b.*");
    }

    private static void putRepairVars(Map<String, String> v, String testCode, Outcome outcome, String feedback) {
        v.put("TEST_CODE", testCode);
        v.put("FEEDBACK", feedback);
        if (outcome == Outcome.COMPILE_ERROR) {
            v.put("PROBLEM", "it does not compile");
            v.put("FEEDBACK_TITLE", "Compiler errors");
        } else {
            v.put("PROBLEM", "some of its tests fail");
            v.put("FEEDBACK_TITLE", "Failing tests");
        }
    }

    /**
     * Tiene le righe dell'errore finche' stanno in maxTokens; una riga che non sta viene saltata
     * ma si provano le successive (come in ChatUniTest, PromptGenerator.processRepair).
     */
    static String trimFeedback(String feedback, int maxTokens) {
        String mark = "... (truncated)";
        int limit = maxTokens - ContextBuilder.estimate(mark + "\n");
        StringBuilder sb = new StringBuilder();
        boolean cut = false;
        for (String line : feedback.split("\n")) {
            if (ContextBuilder.estimate(sb + line + "\n") <= limit) sb.append(line).append('\n');
            else cut = true;
        }
        if (cut) sb.append(mark).append('\n');
        return sb.toString().strip();
    }
}
