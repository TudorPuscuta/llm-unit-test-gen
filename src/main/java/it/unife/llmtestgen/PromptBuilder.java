package it.unife.llmtestgen;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** Compone i prompt a partire dai modelli in src/main/resources/prompts. */
public class PromptBuilder {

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

    public String generate(SourceReader.Target t, String method) throws IOException {
        return fill(template("generate_v1.txt"), base(t, method));
    }

    public String repair(SourceReader.Target t, String method, String testCode,
                         Outcome outcome, String feedback) throws IOException {
        Map<String, String> v = base(t, method);
        v.put("TEST_CODE", testCode);
        v.put("FEEDBACK", feedback);
        if (outcome == Outcome.COMPILE_ERROR) {
            v.put("PROBLEM", "it does not compile");
            v.put("FEEDBACK_TITLE", "Compiler errors");
        } else {
            v.put("PROBLEM", "some of its tests fail");
            v.put("FEEDBACK_TITLE", "Failing tests");
        }
        return fill(template("repair_v1.txt"), v);
    }
}
