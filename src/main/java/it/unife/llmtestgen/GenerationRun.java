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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        String runName = stamp + "_" + versionTag() + "_" + shortModel(cfg.model()) + "_" + cfg.promptVersion() + "_" + cfg.method();
        Path runDir = cfg.outDir().resolve(runName);
        Path ws = runDir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(cfg.project(), ws);
        System.out.println("Cartella della prova: " + runDir);

        ObjectNode summary = json.createObjectNode();
        summary.put("prototypeVersion", Main.VERSION);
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
        Path lastTestFile = null;
        String previousCode = null; // F2: per riconoscere quando il modello restituisce lo stesso codice
        int repeats = 0;
        Outcome outcome = Outcome.NO_CODE;
        // v0.5.0: si ricorda il tentativo migliore (piu' test che passano tra quelli che compilano)
        int bestN = 0, bestPassing = -1, lastPassing = -1;
        String bestCode = null;
        Outcome bestOutcome = null;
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
            String escaped = escapeNonAscii(code);
            if (!escaped.equals(code)) {
                att.put("nonAsciiEscaped", true);
                System.out.println("      caratteri non ASCII convertiti in \\uXXXX");
                code = escaped;
            }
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
            lastPassing = (outcome == Outcome.PASS || outcome == Outcome.TEST_FAILURE)
                    ? res.testsRun() - res.failures() - res.errors() : -1;
            if (lastPassing >= 0 && lastPassing >= bestPassing) { // a parita' vince il tentativo piu' recente
                bestN = n; bestPassing = lastPassing; bestCode = code; bestOutcome = outcome;
            }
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
        summary.put("lastAttemptOutcome", lastOutcome.name());
        summary.put("evaluatedAttempt", evaluatedAttempt);
        summary.put("finalOutcome", outcome.name());
        summary.put("attemptsUsed", attempts.size());
        summary.put("totalSeconds", (System.currentTimeMillis() - t0) / 1000);
        if (outcome == Outcome.PASS && lastTestFile != null)
            Files.copy(lastTestFile, runDir.resolve("FINAL_" + lastTestFile.getFileName() + ".txt"), StandardCopyOption.REPLACE_EXISTING);
        long e0 = System.currentTimeMillis();
        String line = evaluate(summary.putObject("evaluation"), outcome, lastTestFile, ws, runDir, target);
        summary.put("evaluationSeconds", (System.currentTimeMillis() - e0) / 1000);
        if (!cfg.keepWorkspace()) {
            boolean removed = deleteTree(ws);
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

    /**
     * v0.3.0: misure "prima" (metriche del professore, con tutti i test) e potatura con misure "dopo".
     * v0.6.0: la potatura non toglie piu' i test che falliscono, li disattiva con @Disabled e il motivo
     * (indicazione del professore: i test falliti restano tracciati). La copertura "dopo" non cambia: i test
     * disattivati non vengono eseguiti.
     * @return la parte della riga RIEPILOGO dopo i secondi
     */
    private String evaluate(ObjectNode eval, Outcome outcome, Path testFile, Path ws, Path runDir,
                            SourceReader.Target target) throws IOException, InterruptedException {
        String code = testFile == null ? null : Files.readString(testFile);
        List<String> tests = code == null ? List.of() : Pruner.testMethodNames(code);
        boolean compiles = outcome == Outcome.PASS || outcome == Outcome.TEST_FAILURE;
        eval.put("testsGenerated", tests.size());
        eval.put("compiles", compiles);
        String testClass = testFile == null ? null : testFile.getFileName().toString().replace(".java", "");
        String internal = (target.packageName().isEmpty() ? "" : target.packageName().replace('.', '/') + "/") + target.className();
        boolean pomHasJacoco = Files.readString(ws.resolve("pom.xml")).contains("jacoco-maven-plugin");
        ObjectNode pruning = eval.putObject("pruning");
        if (!compiles) {
            eval.put("testsPassed", 0);
            pruning.put("outcome", "NOT_APPLICABLE");
            System.out.println("      valutazione: il test non compila, 0 test su " + tests.size() + " utilizzabili");
            eval.put("testsValid", 0);
            eval.putArray("suspicious");
            return tests.size() + "|0|NOT_APPLICABLE|0|-|-|0|-";
        }
        System.out.println("      misuro la copertura (JaCoCo) con tutti i test ...");
        Measure before = measure(ws, testClass, pomHasJacoco, internal, runDir.resolve("copertura_prima_jacoco.xml"),
                runDir.resolve("copertura_prima_maven.txt"));
        long passed = before.cases.stream().filter(c -> c.status() == SurefireReport.Status.PASSED).count();
        List<SurefireReport.TestCase> failing = before.cases.stream().filter(SurefireReport.TestCase::failing).toList();
        eval.put("testsRun", before.cases.size());
        eval.put("testsPassed", passed);
        eval.put("testsFailing", failing.size());
        if (!tests.isEmpty()) eval.put("passRate", Math.round(1000.0 * passed / tests.size()) / 10.0);
        if (before.coverage != null) before.coverage.writeTo(eval.putObject("coverageBefore"));
        else eval.putNull("coverageBefore");
        System.out.printf("      prima: %d test su %d passano; copertura del metodo: righe %s, branch %s%n",
                passed, tests.size(), pct(before.coverage, true), pct(before.coverage, false));

        String pruneOutcome;
        JacocoReport.Coverage after = null;
        int kept = 0;
        if (failing.isEmpty()) {
            pruneOutcome = "NOT_NEEDED";
            after = before.coverage;
            kept = (int) passed;
        } else if (cfg.noPrune()) {
            pruneOutcome = "DISABLED";
        } else {
            Path pd = runDir.resolve("potatura");
            Files.createDirectories(pd);
            ArrayNode removed = pruning.putArray("disabled");
            StringBuilder report = new StringBuilder("Test disattivati con @Disabled perche' falliscono sul codice attuale\n"
                    + "(restano nella classe di test; da controllare: su codice con un bug potrebbero essere quelli giusti)\n\n");
            String current = code;
            pruneOutcome = "PRUNE_FAILED";
            for (int round = 1; round <= 2; round++) {
                List<String> names = failing.stream().map(SurefireReport.TestCase::name).distinct().toList();
                Map<String, String> reasons = new HashMap<>();
                for (SurefireReport.TestCase f : failing) reasons.putIfAbsent(f.name(), f.message());
                Pruner.DisableResult pr = Pruner.disable(current, names, reasons);
                for (SurefireReport.TestCase f : failing) {
                    if (!pr.disabled().contains(f.name())) continue;
                    ObjectNode r = removed.addObject();
                    r.put("test", f.name()); r.put("round", round); r.put("reason", f.message());
                    report.append("- ").append(f.name()).append(" (giro ").append(round).append("): ").append(f.message()).append('\n');
                }
                if (!pr.notFound().isEmpty()) {
                    ArrayNode nf = pruning.putArray("notFound");
                    pr.notFound().forEach(nf::add);
                }
                if (pr.disabled().isEmpty()) break; // test che falliscono ma non trovati come metodi: non si puo' potare
                current = pr.code();
                kept = Pruner.activeTestMethodNames(current).size();
                if (kept == 0) { pruneOutcome = "NOTHING_LEFT"; break; }
                Files.writeString(testFile, current);
                System.out.println("      potatura, giro " + round + ": disattivati con @Disabled " + pr.disabled().size()
                        + " test, ne restano attivi " + kept + "; rilancio Maven ...");
                Measure m = measure(ws, testClass, pomHasJacoco, internal, pd.resolve("copertura_dopo_jacoco.xml"),
                        pd.resolve("giro" + round + "_maven.txt"));
                if (!m.compiled) break;
                failing = m.cases.stream().filter(SurefireReport.TestCase::failing).toList();
                if (failing.isEmpty() && !m.cases.isEmpty()) {
                    pruneOutcome = "PRUNED_PASS";
                    after = m.coverage;
                    kept = (int) m.cases.stream().filter(c -> c.status() == SurefireReport.Status.PASSED).count();
                    break;
                }
            }
            pruning.put("rounds", removed.size() == 0 ? 0 : removed.get(removed.size() - 1).path("round").asInt());
            pruning.put("testsDisabled", removed.size());
            Files.writeString(pd.resolve("test_disattivati.txt"), report.toString());
            // la classe con i test disattivati si salva sempre: e' la traccia dei test falliti
            Files.writeString(pd.resolve(testClass + "_con_disabled.java.txt"), current);
            if (!pruneOutcome.equals("PRUNED_PASS")) {
                Files.writeString(testFile, code); // si torna al test originale
                kept = 0;
            }
        }
        pruning.put("outcome", pruneOutcome);
        pruning.put("testsKept", kept);
        if (after != null) after.writeTo(eval.putObject("coverageAfter"));
        else eval.putNull("coverageAfter");
        System.out.printf("      potatura: %s, test tenuti %d; copertura del metodo dopo: righe %s, branch %s%n",
                pruneOutcome, kept, pct(after, true), pct(after, false));
        // v0.4.0: test sospetti (passano ma non verificano il codice vero)
        List<String> flags = suspicious(code, target.className(), kept, after);
        ArrayNode fl = eval.putArray("suspicious");
        flags.forEach(fl::add);
        int valid = flags.contains("METODO_NON_ESEGUITO") ? 0 : kept;
        eval.put("testsValid", valid);
        if (!flags.isEmpty())
            System.out.println("      ATTENZIONE, test sospetti: " + flags + (valid == 0 && kept > 0 ? " -> i " + kept + " test tenuti NON contano come validi" : ""));
        return tests.size() + "|" + passed + "|" + pruneOutcome + "|" + kept + "|" + pct(after, true) + "|" + pct(after, false)
                + "|" + valid + "|" + (flags.isEmpty() ? "-" : String.join(",", flags));
    }

    /**
     * v0.4.0: MOCK_CLASSE_TESTATA = il test usa @Mock/@Spy/mock()/spy() sulla classe da testare;
     * METODO_NON_ESEGUITO = restano test che passano ma la copertura del metodo e' 0 righe.
     */
    static List<String> suspicious(String code, String cls, int kept, JacocoReport.Coverage after) {
        List<String> out = new ArrayList<>();
        if (code != null) {
            String c = Pruner.maskCommentsAndLiterals(code);
            String q = java.util.regex.Pattern.quote(cls);
            boolean annotated = java.util.regex.Pattern.compile("@(Mock|Spy)\\b[^;{]*?\\b" + q + "\\s+\\w+\\s*[;=]").matcher(c).find();
            boolean call = java.util.regex.Pattern.compile("\\b(mock|spy)\\s*\\(\\s*" + q + "\\.class").matcher(c).find();
            if (annotated || call) out.add("MOCK_CLASSE_TESTATA");
        }
        if (kept > 0 && after != null && after.methodLine().total() > 0 && after.methodLine().covered() == 0)
            out.add("METODO_NON_ESEGUITO");
        return out;
    }

    /** "v040" per la versione 0.4.0: entra nel nome delle cartelle. */
    static String versionTag() {
        return "v" + Main.VERSION.replace(".", "");
    }

    private record Measure(boolean compiled, List<SurefireReport.TestCase> cases, JacocoReport.Coverage coverage) {}

    /** Esegue i test con JaCoCo e legge esiti (Surefire) e copertura; salva report e output di Maven. */
    private Measure measure(Path ws, String testClass, boolean pomHasJacoco, String classInternalName,
                            Path jacocoCopy, Path mavenLog) throws IOException, InterruptedException {
        Path target = ws.resolve("target");
        deleteTree(target.resolve("surefire-reports"));
        deleteTree(target.resolve("site").resolve("jacoco"));
        Files.deleteIfExists(target.resolve("jacoco.exec"));
        MavenRunner.Run r = mvn.testWithCoverage(ws, testClass, pomHasJacoco);
        Files.writeString(mavenLog, r.output());
        if (r.timedOut() || r.output().contains("COMPILATION ERROR")) return new Measure(false, List.of(), null);
        List<SurefireReport.TestCase> cases = SurefireReport.read(target.resolve("surefire-reports"), testClass);
        Path xml = target.resolve("site").resolve("jacoco").resolve("jacoco.xml");
        JacocoReport.Coverage cov = JacocoReport.read(xml, classInternalName, cfg.method());
        if (Files.exists(xml)) Files.copy(xml, jacocoCopy, StandardCopyOption.REPLACE_EXISTING);
        return new Measure(true, cases, cov);
    }

    /** Percentuale di righe (line=true) o branch del metodo testato, "-" se non disponibile. */
    private static String pct(JacocoReport.Coverage c, boolean line) {
        if (c == null) return "-";
        Double p = (line ? c.methodLine() : c.methodBranch()).pct();
        return p == null ? "n/a" : p + "%";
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
        Path dir = cfg.outDir().resolve(stamp + "_" + versionTag() + "_dryrun_" + cfg.promptVersion() + "_" + cfg.method());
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

    /**
     * v0.6.1: ogni carattere non ASCII diventa un escape unicode, che Java legge allo stesso modo con qualsiasi
     * codifica dei sorgenti (Commons Lang usa ISO-8859-1, il test viene scritto in UTF-8).
     */
    static String escapeNonAscii(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            if (c < 128) b.append(c); else b.append(String.format("\\u%04x", (int) c));
        }
        return b.toString();
    }

    /** Il test deve stare nello stesso package della classe testata (accede ai metodi package-private). */
    static String forcePackage(String code, String pkg) {
        String decl = pkg.isEmpty() ? "" : "package " + pkg + ";\n";
        if (code.matches("(?s)^\\s*package\\s+[\\w.]+\\s*;.*"))
            return code.replaceFirst("^\\s*package\\s+[\\w.]+\\s*;[ \\t]*\\r?\\n?", decl);
        return decl + code;
    }
}
