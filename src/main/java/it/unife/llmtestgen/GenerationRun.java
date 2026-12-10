package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Una prova su un metodo: copia di lavoro, ciclo di generazione e riparazione (RepairLoop), scelta del tentativo
 * da valutare, recupero dei test che compilano (CompileRescue), valutazione (Evaluation) e result.json.
 */
public class GenerationRun {

    private final Config cfg;
    private final OllamaClient llm;
    private final MavenRunner mvn;
    private final Evaluation evaluation;
    private final CompileRescue compileRescue;
    private final RepairLoop repairLoop;
    private final ObjectMapper json = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public GenerationRun(Config cfg) {
        this.cfg = cfg;
        this.llm = new OllamaClient(cfg);
        this.mvn = new MavenRunner(cfg);
        this.evaluation = new Evaluation(cfg, mvn);
        this.compileRescue = new CompileRescue(mvn);
        this.repairLoop = new RepairLoop(cfg, llm, mvn);
    }

    /** @return l'esito finale */
    public Outcome run() throws IOException, InterruptedException {
        SourceReader.Target target = new SourceReader().read(cfg.project(), cfg.sourceFile(), cfg.method());
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMdd-HHmmss"));
        // nome corto: data-ora, modello abbreviato, versione dei prompt, metodo (classe e dettagli sono in result.json)
        String runName = stamp + "_" + RunNames.versionTag() + "_" + RunNames.shortModel(cfg.model()) + "_" + cfg.promptVersion() + "_" + cfg.method();
        Path runDir = cfg.outDir().resolve(runName);
        Path ws = runDir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(cfg.project(), ws);
        System.out.println("Cartella della prova: " + runDir);
        String mockitoJupiter = WorkspaceCopier.addMockitoJunitJupiter(ws.resolve("pom.xml"));
        if (mockitoJupiter != null)
            System.out.println("      aggiunta mockito-junit-jupiter " + mockitoJupiter + " al pom della copia di lavoro");

        ObjectNode summary = json.createObjectNode();
        summary.put("prototypeVersion", Main.VERSION);
        if (mockitoJupiter != null) summary.put("mockitoJunitJupiterAdded", mockitoJupiter);
        summary.put("model", cfg.model());
        summary.put("class", target.className());
        summary.put("method", cfg.method());
        summary.put("temperature", cfg.temperature());
        summary.put("seed", cfg.seed());
        summary.put("numCtx", cfg.numCtx());
        summary.put("maxAttempts", cfg.maxAttempts());
        summary.put("promptVersion", cfg.promptVersion());
        if (cfg.think() != null) summary.put("think", cfg.think());
        EnvInfo.writeTo(summary.putObject("environment"), cfg, llm);
        ArrayNode attempts = summary.putArray("attempts");

        PromptBuilder pb = new PromptBuilder(cfg.promptVersion(), ContextBuilder.budget(cfg));
        PromptBuilder.Built built = pb.generate(target, cfg.method(), null);
        Path testDir = ws.resolve("src/test/java").resolve(target.packageName().replace('.', '/'));
        Files.createDirectories(testDir);
        long t0 = System.currentTimeMillis();
        RepairLoop.Result loop = repairLoop.run(target, pb, built, runDir, ws, testDir, attempts);
        Outcome outcome = loop.outcome();
        Path lastTestFile = loop.lastTestFile();
        int lastPassing = loop.lastPassing(), bestN = loop.bestN(), bestPassing = loop.bestPassing(), ceN = loop.ceN();
        String bestCode = loop.bestCode(), ceCode = loop.ceCode(), ceOutput = loop.ceOutput();
        Outcome bestOutcome = loop.bestOutcome();

        // v0.5.0: se un tentativo precedente era migliore dell'ultimo, si valuta quello (l'ultimo resta registrato)
        Outcome lastOutcome = outcome;
        int lastScore = (outcome == Outcome.PASS || outcome == Outcome.TEST_FAILURE) ? lastPassing : -1;
        int evaluatedAttempt = attempts.size();
        if (bestCode != null && bestPassing > lastScore) {
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(CodeExtractor.className(bestCode) + ".java");
            Files.writeString(lastTestFile, bestCode);
            outcome = bestOutcome;
            evaluatedAttempt = bestN;
            System.out.printf("      l'ultimo tentativo (%s) e' peggiore del tentativo %d (%d test passano): valuto il tentativo %d%n",
                    lastOutcome, bestN, bestPassing, bestN);
        }
        // v0.7.0: nessun tentativo compila -> si tolgono i test che non compilano dall'ultimo tentativo con COMPILE_ERROR
        CompileRescue.Rescue rescue = null;
        if (bestCode == null && ceCode != null) {
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(CodeExtractor.className(ceCode) + ".java");
            Files.writeString(lastTestFile, ceCode);
            rescue = compileRescue.run(summary.putObject("compileRescue"), ceCode, ceOutput, ceN, lastTestFile, ws, runDir);
        }
        summary.put("lastAttemptOutcome", lastOutcome.name());
        summary.put("evaluatedAttempt", evaluatedAttempt);
        summary.put("finalOutcome", outcome.name());
        summary.put("attemptsUsed", attempts.size());
        summary.put("totalSeconds", (System.currentTimeMillis() - t0) / 1000);
        if (outcome == Outcome.PASS && lastTestFile != null)
            Files.copy(lastTestFile, runDir.resolve("FINAL_" + lastTestFile.getFileName() + ".txt"), StandardCopyOption.REPLACE_EXISTING);
        long e0 = System.currentTimeMillis();
        String line = evaluation.evaluate(summary.putObject("evaluation"), outcome, lastTestFile, ws, runDir, target, cfg.method(), rescue);
        summary.put("evaluationSeconds", (System.currentTimeMillis() - e0) / 1000);
        if (!cfg.keepWorkspace()) {
            boolean removed = FileUtils.deleteTree(ws); // F3: i file utili sono gia' salvati nella cartella della prova
            summary.put("workspaceKept", !removed);
            if (!removed) System.out.println("      non sono riuscito a cancellare tutta la cartella workspace (file in uso?): cancellala a mano");
        } else summary.put("workspaceKept", true);
        json.writeValue(runDir.resolve("result.json").toFile(), summary);
        System.out.println("ESITO FINALE: " + outcome + " dopo " + attempts.size() + " tentativo/i"
                + (evaluatedAttempt != attempts.size() ? " (valutato il tentativo " + evaluatedAttempt + ")" : ""));
        // riga per lo script delle prove: esito|tentativi|secondi|generati|passano|potatura|tenuti|righe%|branch%|validi|sospetti
        System.out.println("RIEPILOGO|" + outcome + "|" + attempts.size() + "|" + summary.path("totalSeconds").asLong() + "|" + line);
        return outcome;
    }
}
