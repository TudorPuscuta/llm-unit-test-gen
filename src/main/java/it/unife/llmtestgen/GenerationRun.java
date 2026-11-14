package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Ciclo genera -> compila/esegui -> riparazione, con salvataggio di tutto cio' che succede. */
public class GenerationRun {

    private final Config cfg;
    private final OllamaClient llm;
    private final MavenRunner mvn;
    private final ObjectMapper json = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public GenerationRun(Config cfg) {
        this.cfg = cfg;
        this.llm = new OllamaClient(cfg);
        this.mvn = new MavenRunner(cfg);
    }

    /** @return l'esito finale */
    public Outcome run() throws IOException, InterruptedException {
        SourceReader.Target target = new SourceReader().read(cfg.project(), cfg.sourceFile(), cfg.method());
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String runName = stamp + "_" + cfg.model().replaceAll("[^A-Za-z0-9.]+", "-") + "_" + target.className() + "." + cfg.method();
        Path runDir = cfg.outDir().resolve(runName);
        Path ws = runDir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(cfg.project(), ws);
        System.out.println("Cartella della prova: " + runDir);

        ObjectNode summary = json.createObjectNode();
        summary.put("model", cfg.model());
        summary.put("class", target.className());
        summary.put("method", cfg.method());
        summary.put("temperature", cfg.temperature());
        summary.put("seed", cfg.seed());
        summary.put("numCtx", cfg.numCtx());
        summary.put("maxAttempts", cfg.maxAttempts());
        if (cfg.think() != null) summary.put("think", cfg.think());
        ArrayNode attempts = summary.putArray("attempts");

        PromptBuilder pb = new PromptBuilder();
        String prompt = pb.generate(target, cfg.method());
        Path testDir = ws.resolve("src/test/java").resolve(target.packageName().replace('.', '/'));
        Files.createDirectories(testDir);
        Path lastTestFile = null;
        Outcome outcome = Outcome.NO_CODE;
        long t0 = System.currentTimeMillis();

        for (int n = 1; n <= cfg.maxAttempts(); n++) {
            ObjectNode att = attempts.addObject();
            att.put("attempt", n);
            att.put("kind", n == 1 ? "generate" : "repair");
            Files.writeString(runDir.resolve("attempt" + n + "_prompt.txt"), prompt);

            System.out.printf("[%d/%d] %s: chiedo al modello %s ...%n", n, cfg.maxAttempts(), n == 1 ? "generazione" : "riparazione", cfg.model());
            OllamaClient.Reply reply = llm.chat(prompt);
            Files.writeString(runDir.resolve("attempt" + n + "_response.txt"), reply.content());
            att.put("evalTokens", reply.evalCount());
            att.put("tokensPerSecond", Math.round(reply.tokensPerSecond() * 100) / 100.0);
            att.put("llmSeconds", Math.round(reply.totalSeconds() * 10) / 10.0);
            System.out.printf("      %d token, %.2f tok/s, %.0f s%n", reply.evalCount(), reply.tokensPerSecond(), reply.totalSeconds());

            String code = CodeExtractor.extract(reply.content());
            if (code == null || CodeExtractor.className(code) == null) {
                outcome = Outcome.NO_CODE;
                att.put("outcome", outcome.name());
                System.out.println("      nessun codice Java nella risposta");
                prompt = pb.repair(target, cfg.method(), reply.content(), Outcome.COMPILE_ERROR,
                        "The answer did not contain a Java class in a code block.");
                continue;
            }
            code = forcePackage(code, target.packageName());
            List<String> added = new ArrayList<>();
            code = ImportFixer.fix(code, added);
            if (!added.isEmpty()) {
                ArrayNode a = att.putArray("importsAdded");
                added.forEach(a::add);
                System.out.println("      import aggiunti automaticamente: " + added);
            }
            String testClass = CodeExtractor.className(code);
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(testClass + ".java");
            Files.writeString(lastTestFile, code);
            Files.writeString(runDir.resolve("attempt" + n + "_" + testClass + ".java"), code);

            System.out.println("      lancio Maven su " + testClass + " ...");
            MavenRunner.Run r = mvn.test(ws, testClass);
            Files.writeString(runDir.resolve("attempt" + n + "_maven.txt"), r.output());
            OutcomeClassifier.Result res = OutcomeClassifier.classify(r.output(), r.timedOut());
            outcome = res.outcome();
            att.put("outcome", outcome.name());
            att.put("mavenSeconds", Math.round(r.millis() / 100.0) / 10.0);
            att.put("testsRun", res.testsRun());
            att.put("failures", res.failures());
            att.put("errors", res.errors());
            System.out.printf("      esito: %s (test eseguiti %d, falliti %d, errori %d)%n", outcome, res.testsRun(), res.failures(), res.errors());
            if (outcome == Outcome.PASS) break;
            if (outcome == Outcome.BUILD_ERROR) {
                System.out.println("      Maven non ha dato un esito riconoscibile: controlla attempt" + n + "_maven.txt. Mi fermo.");
                break;
            }
            String feedback = FeedbackBuilder.build(outcome, r.output());
            att.put("feedback", feedback);
            prompt = pb.repair(target, cfg.method(), code, outcome, feedback);
        }

        summary.put("finalOutcome", outcome.name());
        summary.put("attemptsUsed", attempts.size());
        summary.put("totalSeconds", (System.currentTimeMillis() - t0) / 1000);
        if (outcome == Outcome.PASS && lastTestFile != null)
            Files.copy(lastTestFile, runDir.resolve("FINAL_" + lastTestFile.getFileName()), StandardCopyOption.REPLACE_EXISTING);
        json.writeValue(runDir.resolve("result.json").toFile(), summary);
        System.out.println("ESITO FINALE: " + outcome + " dopo " + attempts.size() + " tentativo/i");
        return outcome;
    }

    /** Il test deve stare nello stesso package della classe testata (accede ai metodi package-private). */
    static String forcePackage(String code, String pkg) {
        String decl = pkg.isEmpty() ? "" : "package " + pkg + ";\n";
        if (code.matches("(?s)^\\s*package\\s+[\\w.]+\\s*;.*"))
            return code.replaceFirst("^\\s*package\\s+[\\w.]+\\s*;[ \\t]*\\r?\\n?", decl);
        return decl + code;
    }
}
