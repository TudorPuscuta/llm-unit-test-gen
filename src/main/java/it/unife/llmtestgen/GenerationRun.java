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
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMdd-HHmmss"));
        // nome corto: data-ora, modello abbreviato, versione dei prompt, metodo (classe e dettagli sono in result.json)
        String runName = stamp + "_" + shortModel(cfg.model()) + "_" + cfg.promptVersion() + "_" + cfg.method();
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
        summary.put("promptVersion", cfg.promptVersion());
        if (cfg.think() != null) summary.put("think", cfg.think());
        ArrayNode attempts = summary.putArray("attempts");

        PromptBuilder pb = new PromptBuilder(cfg.promptVersion(), ContextBuilder.budget(cfg));
        PromptBuilder.Built built = pb.generate(target, cfg.method(), null);
        Path testDir = ws.resolve("src/test/java").resolve(target.packageName().replace('.', '/'));
        Files.createDirectories(testDir);
        Path lastTestFile = null;
        String previousCode = null; // F2: per riconoscere quando il modello restituisce lo stesso codice
        int repeats = 0;
        Outcome outcome = Outcome.NO_CODE;
        long t0 = System.currentTimeMillis();

        for (int n = 1; n <= cfg.maxAttempts(); n++) {
            ObjectNode att = attempts.addObject();
            att.put("attempt", n);
            att.put("kind", n == 1 ? "generate" : "repair");
            String prompt = built.text();
            Files.writeString(runDir.resolve("attempt" + n + "_prompt.txt"), prompt);
            att.put("estimatedTokens", built.estimatedTokens());
            if (pb.adaptive()) {
                att.put("contextLevel", built.level());
                att.put("budget", pb.budget());
                ArrayNode lt = att.putArray("levelsTried");
                built.levelsTried().forEach(lt::add);
                System.out.printf("      contesto livello %d, stima %d token (budget %d)%n", built.level(), built.estimatedTokens(), pb.budget());
            }
            if (built.skipped()) {
                outcome = Outcome.SKIPPED_CONTEXT;
                att.put("outcome", outcome.name());
                System.out.println("      il prompt non sta nel budget nemmeno al livello " + ContextBuilder.MAX_LEVEL + ": metodo saltato, il modello non viene chiamato");
                break;
            }

            System.out.printf("[%d/%d] %s: chiedo al modello %s ...%n", n, cfg.maxAttempts(), n == 1 ? "generazione" : "riparazione", cfg.model());
            OllamaClient.Reply reply = llm.chat(prompt);
            Files.writeString(runDir.resolve("attempt" + n + "_response.txt"), reply.content());
            att.put("evalTokens", reply.evalCount());
            att.put("tokensPerSecond", Math.round(reply.tokensPerSecond() * 100) / 100.0);
            att.put("llmSeconds", Math.round(reply.totalSeconds() * 10) / 10.0);
            System.out.printf("      %d token, %.2f tok/s, %.0f s%n", reply.evalCount(), reply.tokensPerSecond(), reply.totalSeconds());

            att.put("promptTokens", reply.promptTokens());
            if (reply.promptTokens() + cfg.numPredict() > cfg.numCtx()) {
                att.put("contextWarning", true);
                System.out.printf("      ATTENZIONE: prompt (%d token) + num_predict (%d) superano num_ctx (%d): il prompt potrebbe essere stato tagliato%n",
                        reply.promptTokens(), cfg.numPredict(), cfg.numCtx());
            }
            if (reply.evalCount() >= cfg.numPredict()) {
                outcome = Outcome.TRUNCATED;
                att.put("outcome", outcome.name());
                System.out.println("      risposta arrivata al limite di token (" + cfg.numPredict() + "): la scarto e riparto dal prompt iniziale");
                built = pb.generate(target, cfg.method(),
                        "Your previous answer was cut off. Be concise: write only the test class, do not repeat imports or code.");
                continue;
            }
            String code = CodeExtractor.extract(reply.content());
            if (code == null || CodeExtractor.className(code) == null) {
                outcome = Outcome.NO_CODE;
                att.put("outcome", outcome.name());
                System.out.println("      nessun codice Java nella risposta: riparto dal prompt iniziale");
                built = pb.generate(target, cfg.method(),
                        "Your previous answer did not contain a Java class. Output the complete test class in a single code block.");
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
            boolean same = code.equals(previousCode);
            repeats = same ? repeats + 1 : 0;
            previousCode = code;
            if (same) {
                att.put("sameCodeAsPrevious", true);
                System.out.println("      ATTENZIONE: il codice e' identico al tentativo precedente");
            }
            String testClass = CodeExtractor.className(code);
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(testClass + ".java");
            Files.writeString(lastTestFile, code);
            Files.writeString(runDir.resolve("attempt" + n + "_" + testClass + ".java.txt"), code);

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
            String feedback = FeedbackBuilder.build(outcome, r.output(), code);
            att.put("feedback", feedback);
            if (repeats >= 2) {
                att.put("stopReason", "same code twice in a row");
                System.out.println("      il modello ha restituito lo stesso codice due volte di fila, anche dopo l'avviso: mi fermo.");
                break;
            }
            String note = repeats == 1
                    ? "Your previous fix did not change the code and the same errors remain. You must change the code to fix them."
                    : null;
            built = pb.repair(target, cfg.method(), code, outcome, feedback, note);
        }

        summary.put("finalOutcome", outcome.name());
        summary.put("attemptsUsed", attempts.size());
        summary.put("totalSeconds", (System.currentTimeMillis() - t0) / 1000);
        if (outcome == Outcome.PASS && lastTestFile != null)
            Files.copy(lastTestFile, runDir.resolve("FINAL_" + lastTestFile.getFileName() + ".txt"), StandardCopyOption.REPLACE_EXISTING);
        if (!cfg.keepWorkspace()) {
            boolean removed = deleteTree(ws);
            summary.put("workspaceKept", !removed);
            if (!removed) System.out.println("      non sono riuscito a cancellare tutta la cartella workspace (file in uso?): cancellala a mano");
        } else summary.put("workspaceKept", true);
        json.writeValue(runDir.resolve("result.json").toFile(), summary);
        System.out.println("ESITO FINALE: " + outcome + " dopo " + attempts.size() + " tentativo/i");
        return outcome;
    }

    /** Nome breve del modello per le cartelle: qwen2.5-coder:7b -> q25c-7b, qwen3:8b -> q3-8b, qwen3.5:9b -> q35-9b. */
    static String shortModel(String model) {
        return model.toLowerCase()
                .replace("qwen", "q").replace("-coder", "c").replace(".", "")
                .replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

    /** F3: cancella la copia del progetto a fine prova (i file utili sono gia' salvati nella cartella della prova). */
    static boolean deleteTree(Path root) {
        if (!Files.exists(root)) return true;
        boolean ok = true;
        try (var s = Files.walk(root)) {
            for (Path p : s.sorted(java.util.Comparator.reverseOrder()).toList()) {
                try { Files.delete(p); } catch (IOException e) { ok = false; }
            }
        } catch (IOException e) {
            return false;
        }
        return ok;
    }

    /** --dry-run: costruisce solo il prompt di generazione, lo salva con la stima dei token, non chiama ne' il modello ne' Maven. */
    public void dryRun() throws IOException {
        SourceReader.Target target = new SourceReader().read(cfg.project(), cfg.sourceFile(), cfg.method());
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMdd-HHmmss"));
        Path dir = cfg.outDir().resolve(stamp + "_dryrun_" + cfg.promptVersion() + "_" + cfg.method());
        Files.createDirectories(dir);
        PromptBuilder pb = new PromptBuilder(cfg.promptVersion(), ContextBuilder.budget(cfg));
        PromptBuilder.Built b = pb.generate(target, cfg.method(), null);
        Files.writeString(dir.resolve("prompt.txt"), b.text());
        ObjectNode o = json.createObjectNode();
        o.put("dryRun", true);
        o.put("promptVersion", cfg.promptVersion());
        o.put("class", target.className());
        o.put("method", cfg.method());
        o.put("numCtx", cfg.numCtx());
        o.put("numPredict", cfg.numPredict());
        o.put("budget", pb.budget());
        o.put("estimatedTokens", b.estimatedTokens());
        o.put("promptChars", b.text().length());
        if (pb.adaptive()) {
            o.put("contextLevel", b.level());
            o.put("skipped", b.skipped());
            ArrayNode lt = o.putArray("levelsTried");
            b.levelsTried().forEach(lt::add);
        }
        json.writeValue(dir.resolve("result.json").toFile(), o);
        System.out.printf("%s.%s [%s]: %d caratteri, stima %d token, budget %d%s%n",
                target.className(), cfg.method(), cfg.promptVersion(), b.text().length(), b.estimatedTokens(), pb.budget(),
                pb.adaptive() ? (b.skipped() ? ", NON STA (saltato)" : ", livello " + b.level() + " " + b.levelsTried()) : "");
        System.out.println("  prompt salvato in " + dir.resolve("prompt.txt"));
    }

    /** Il test deve stare nello stesso package della classe testata (accede ai metodi package-private). */
    static String forcePackage(String code, String pkg) {
        String decl = pkg.isEmpty() ? "" : "package " + pkg + ";\n";
        if (code.matches("(?s)^\\s*package\\s+[\\w.]+\\s*;.*"))
            return code.replaceFirst("^\\s*package\\s+[\\w.]+\\s*;[ \\t]*\\r?\\n?", decl);
        return decl + code;
    }
}
