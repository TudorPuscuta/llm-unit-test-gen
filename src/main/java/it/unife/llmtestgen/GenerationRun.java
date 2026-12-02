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
        Path lastTestFile = null;
        String previousCode = null; // F2: per riconoscere quando il modello restituisce lo stesso codice
        int repeats = 0;
        Outcome outcome = Outcome.NO_CODE;
        // v0.5.0: si ricorda il tentativo migliore (piu' test che passano tra quelli che compilano)
        int bestN = 0, bestPassing = -1, lastPassing = -1;
        String bestCode = null;
        Outcome bestOutcome = null;
        // v0.7.0: ultimo tentativo con COMPILE_ERROR (codice e output di Maven), per il recupero dei test che compilano
        int ceN = 0;
        String ceCode = null, ceOutput = null;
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
            String code;
            if (reply.evalCount() >= cfg.numPredict()) {
                CodeExtractor.Recovered rec = CodeExtractor.recoverTruncated(reply.content());
                if (rec == null) {
                    outcome = Outcome.TRUNCATED;
                    att.put("outcome", outcome.name());
                    System.out.println("      risposta arrivata al limite di token (" + cfg.numPredict() + "): la scarto e riparto dal prompt iniziale");
                    built = pb.generate(target, cfg.method(),
                            "Your previous answer was cut off. Be concise: write only the test class, do not repeat imports or code.");
                    continue;
                }
                // v0.6.3: si tengono i metodi completi e si chiude la classe, invece di buttare la risposta
                att.put("truncatedRecovered", rec.tests());
                System.out.println("      risposta arrivata al limite di token (" + cfg.numPredict() + "): recuperati " + rec.tests()
                        + " metodi @Test completi, scartato il pezzo incompleto");
                code = rec.code();
            } else {
                code = CodeExtractor.extract(reply.content());
            }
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
            code = ImportFixer.fix(code, added, sourceImports(target));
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
            if (outcome == Outcome.COMPILE_ERROR) { ceN = n; ceCode = code; ceOutput = r.output(); }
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
        // v0.7.0: nessun tentativo compila -> si tolgono i test che non compilano dall'ultimo tentativo con COMPILE_ERROR
        Rescue rescue = null;
        if (bestCode == null && ceCode != null) {
            if (lastTestFile != null) Files.deleteIfExists(lastTestFile);
            lastTestFile = testDir.resolve(CodeExtractor.className(ceCode) + ".java");
            Files.writeString(lastTestFile, ceCode);
            rescue = rescueCompile(summary.putObject("compileRescue"), ceCode, ceOutput, ceN, lastTestFile, ws, runDir);
        }
        summary.put("lastAttemptOutcome", lastOutcome.name());
        summary.put("evaluatedAttempt", evaluatedAttempt);
        summary.put("finalOutcome", outcome.name());
        summary.put("attemptsUsed", attempts.size());
        summary.put("totalSeconds", (System.currentTimeMillis() - t0) / 1000);
        if (outcome == Outcome.PASS && lastTestFile != null)
            Files.copy(lastTestFile, runDir.resolve("FINAL_" + lastTestFile.getFileName() + ".txt"), StandardCopyOption.REPLACE_EXISTING);
        long e0 = System.currentTimeMillis();
        String line = evaluate(summary.putObject("evaluation"), outcome, lastTestFile, ws, runDir, target, cfg.method(), rescue);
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
                            SourceReader.Target target, String method, Rescue rescue) throws IOException, InterruptedException {
        String code = testFile == null ? null : Files.readString(testFile);
        List<String> tests = code == null ? List.of() : Pruner.testMethodNames(code);
        // v0.7.0: dopo il recupero si valuta la classe senza i test che non compilavano; i test generati restano quelli del modello
        boolean rescued = rescue != null && rescue.ok();
        if (rescued) outcome = rescue.outcome();
        int generated = rescue != null ? rescue.generated() : tests.size();
        boolean compiles = outcome == Outcome.PASS || outcome == Outcome.TEST_FAILURE;
        eval.put("testsGenerated", generated);
        eval.put("compiles", compiles);
        if (rescued) eval.put("testsRemovedNotCompiling", rescue.removed().size());
        String testClass = testFile == null ? null : testFile.getFileName().toString().replace(".java", "");
        String internal = (target.packageName().isEmpty() ? "" : target.packageName().replace('.', '/') + "/") + target.className();
        boolean pomHasJacoco = Files.readString(ws.resolve("pom.xml")).contains("jacoco-maven-plugin");
        ObjectNode pruning = eval.putObject("pruning");
        if (!compiles) {
            eval.put("testsPassed", 0);
            pruning.put("outcome", "NOT_APPLICABLE");
            System.out.println("      valutazione: il test non compila, 0 test su " + generated + " utilizzabili");
            eval.put("testsValid", 0);
            eval.putArray("suspicious");
            return generated + "|0|NOT_APPLICABLE|0|-|-|0|-";
        }
        System.out.println("      misuro la copertura (JaCoCo) con tutti i test ...");
        Measure before = measure(ws, testClass, pomHasJacoco, internal, method, runDir.resolve("copertura_prima_jacoco.xml"),
                runDir.resolve("copertura_prima_maven.txt"));
        long passed = before.cases.stream().filter(c -> c.status() == SurefireReport.Status.PASSED).count();
        List<SurefireReport.TestCase> failing = before.cases.stream().filter(SurefireReport.TestCase::failing).toList();
        eval.put("testsRun", before.cases.size());
        eval.put("testsPassed", passed);
        eval.put("testsFailing", failing.size());
        if (generated > 0) eval.put("passRate", Math.round(1000.0 * passed / generated) / 10.0);
        if (before.coverage != null) before.coverage.writeTo(eval.putObject("coverageBefore"));
        else eval.putNull("coverageBefore");
        System.out.printf("      prima: %d test su %d passano; copertura del metodo: righe %s, branch %s%n",
                passed, generated, pct(before.coverage, true), pct(before.coverage, false));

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
                Measure m = measure(ws, testClass, pomHasJacoco, internal, method, pd.resolve("copertura_dopo_jacoco.xml"),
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
        if (rescued) pruneOutcome = "RESCUED_" + pruneOutcome; // v0.7.0: si vede che i test vengono dal recupero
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
        return generated + "|" + passed + "|" + pruneOutcome + "|" + kept + "|" + pct(after, true) + "|" + pct(after, false)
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

    /** v0.8.1: righe "import ..." della classe testata e delle classi collegate, per ImportFixer. */
    static List<String> sourceImports(SourceReader.Target t) {
        List<String> out = new ArrayList<>();
        List<String> sources = new ArrayList<>();
        sources.add(t.classSource());
        if (t.related() != null) sources.addAll(t.related().values());
        java.util.regex.Pattern p = java.util.regex.Pattern.compile("(?m)^\\s*import\\s+[\\w.]+\\s*;");
        for (String src : sources) {
            if (src == null) continue;
            java.util.regex.Matcher m = p.matcher(src);
            while (m.find()) if (!out.contains(m.group().strip())) out.add(m.group().strip());
        }
        return out;
    }

    /** v0.7.0: esito del recupero. ok = dopo aver tolto i test che non compilano la classe compila (outcome PASS o TEST_FAILURE). */
    record Rescue(boolean ok, Outcome outcome, int generated, List<String> removed) {}

    /**
     * v0.7.0: recupero dei test che compilano. Se nessun tentativo compila, dal codice dell'ultimo tentativo con
     * COMPILE_ERROR si tolgono i metodi @Test che contengono le righe segnalate da javac e si ricompila, fino a 3 giri
     * (alcuni errori, come le eccezioni non dichiarate, javac li segnala solo quando gli altri sono spariti).
     * Non si usa @Disabled perche' un metodo disattivato viene compilato lo stesso. Se un errore sta fuori dai test
     * (import, campi, @BeforeEach, metodi di appoggio) non si tocca nulla. I test tolti restano tracciati in
     * recupero_compilazione/test_tolti_non_compilano.txt, con il messaggio di javac.
     * Se il recupero non riesce, nel file di test resta il codice originale.
     */
    private Rescue rescueCompile(ObjectNode node, String code, String mavenOutput, int attempt, Path testFile, Path ws,
                                 Path runDir) throws IOException, InterruptedException {
        String testClass = testFile.getFileName().toString().replace(".java", "");
        int generated = Pruner.testMethodNames(code).size();
        Path rd = runDir.resolve("recupero_compilazione");
        Files.createDirectories(rd);
        node.put("fromAttempt", attempt);
        ArrayNode removedJson = node.putArray("removed");
        List<String> removed = new ArrayList<>();
        StringBuilder report = new StringBuilder("Test tolti perche' non compilano (v0.7.0), dal tentativo " + attempt + "\n"
                + "(con @Disabled la classe non compilerebbe lo stesso; il codice originale e' in attempt" + attempt + "_*.java.txt)\n\n");
        String current = code, output = mavenOutput, status = "STILL_NOT_COMPILING";
        Outcome result = Outcome.COMPILE_ERROR;
        int round = 0;
        System.out.println("      nessun tentativo compila: provo a togliere i test che non compilano (tentativo " + attempt + ")");
        while (round < 3) {
            round++;
            List<Pruner.CompileError> errors = Pruner.compileErrors(output, testClass);
            if (errors.isEmpty()) { status = "NO_ERROR_LINES"; break; }
            Pruner.TestsAtLines at = Pruner.testsAtLines(current, errors);
            if (!at.outside().isEmpty()) {
                status = "ERRORS_OUTSIDE_TESTS";
                ArrayNode o = node.putArray("linesOutsideTests");
                at.outside().forEach(o::add);
                break;
            }
            current = Pruner.prune(current, at.tests().keySet()).code();
            for (Map.Entry<String, String> e : at.tests().entrySet()) {
                removed.add(e.getKey());
                ObjectNode r = removedJson.addObject();
                r.put("test", e.getKey()); r.put("round", round); r.put("error", e.getValue());
                report.append("- ").append(e.getKey()).append(" (giro ").append(round).append("): ").append(e.getValue()).append('\n');
            }
            int left = Pruner.testMethodNames(current).size();
            if (left == 0) { status = "NOTHING_LEFT"; break; }
            Files.writeString(testFile, current);
            System.out.println("      recupero, giro " + round + ": tolti " + at.tests().size() + " test che non compilano, ne restano "
                    + left + "; rilancio Maven ...");
            MavenRunner.Run r = mvn.test(ws, testClass);
            Files.writeString(rd.resolve("giro" + round + "_maven.txt"), r.output());
            result = OutcomeClassifier.classify(r.output(), r.timedOut()).outcome();
            if (result == Outcome.PASS || result == Outcome.TEST_FAILURE) { status = "RESCUED"; break; }
            if (result != Outcome.COMPILE_ERROR) { status = "BUILD_" + result; break; }
            output = r.output();
        }
        boolean ok = status.equals("RESCUED");
        node.put("status", status);
        node.put("rounds", round);
        node.put("testsRemoved", removed.size());
        node.put("testsLeft", ok ? Pruner.testMethodNames(current).size() : 0);
        Files.writeString(rd.resolve("test_tolti_non_compilano.txt"), report.toString());
        Files.writeString(rd.resolve(testClass + "_recuperata.java.txt"), current);
        if (ok) System.out.println("      recupero riuscito: tolti " + removed.size() + " test, la classe compila (" + result + ")");
        else {
            Files.writeString(testFile, code);
            System.out.println("      recupero non riuscito: " + status);
        }
        return new Rescue(ok, ok ? result : Outcome.COMPILE_ERROR, generated, removed);
    }

    /** Intestazione di riepilogo.txt, uguale a quella degli script delle prove. */
    static final String SUMMARY_HEADER = "inizio  sessione  versione  modello  prompt  progetto  classe  metodo  esito  tentativi  durata  "
            + "test-generati  test-che-passano  potatura  test-tenuti  righe-metodo  branch-metodo  test-validi  sospetti  cartella";

    /**
     * v0.7.0, --rivaluta: applica il recupero dei test che compilano alle prove gia' fatte che non compilavano, senza
     * chiamare il modello. Cerca le prove in cfg.reevaluate() (struttura progetto/classe/prova), riprende il codice e
     * l'output di Maven dell'ultimo tentativo con COMPILE_ERROR e rifa' solo recupero e valutazione su una copia nuova
     * del progetto (cfg.inputs()/progetto). Il risultato e' quello che la v0.7.0 avrebbe dato con le stesse risposte
     * del modello, perche' il ciclo di generazione e riparazione non cambia. Le prove gia' rivalutate si saltano.
     */
    public void reevaluateAll() throws IOException, InterruptedException {
        List<Path> runs;
        try (var s = Files.walk(cfg.reevaluate(), 4)) {
            runs = s.filter(p -> p.getFileName().toString().equals("result.json")).map(Path::getParent)
                    .filter(p -> !p.getFileName().toString().contains("_dryrun_")).sorted().toList();
        }
        Files.createDirectories(cfg.outDir());
        Path riep = cfg.outDir().resolve("riepilogo.txt");
        if (!Files.exists(riep)) Files.writeString(riep, SUMMARY_HEADER + System.lineSeparator());
        System.out.println("Rivalutazione v" + Main.VERSION + " di " + cfg.reevaluate() + ": " + runs.size() + " prove trovate");
        int done = 0;
        for (Path old : runs) {
            String row = reevaluate(old);
            if (row == null) continue;
            Files.writeString(riep, row + System.lineSeparator(), StandardOpenOption.APPEND);
            done++;
        }
        System.out.println("Rivalutate " + done + " prove. Riepilogo in " + riep);
    }

    /** Rivaluta una prova; null se non serve (compilava gia', nessun COMPILE_ERROR) o se e' gia' stata rivalutata. */
    private String reevaluate(Path old) throws IOException, InterruptedException {
        com.fasterxml.jackson.databind.JsonNode res = json.readTree(old.resolve("result.json").toFile());
        String oldName = old.getFileName().toString();
        if (res.path("evaluation").path("compiles").asBoolean(false)) return null;
        int ce = -1;
        for (com.fasterxml.jackson.databind.JsonNode a : res.path("attempts"))
            if ("COMPILE_ERROR".equals(a.path("outcome").asText())) ce = a.path("attempt").asInt();
        if (ce < 0) return null;
        Path codeFile = null;
        try (var s = Files.list(old)) {
            String pre = "attempt" + ce + "_";
            for (Path p : s.toList()) {
                String f = p.getFileName().toString();
                if (f.startsWith(pre) && f.endsWith(".java.txt")) codeFile = p;
            }
        }
        Path mavenFile = old.resolve("attempt" + ce + "_maven.txt");
        if (codeFile == null || !Files.exists(mavenFile)) {
            System.out.println("[" + oldName + "] mancano i file del tentativo " + ce + ": salto");
            return null;
        }
        String cls = old.getParent().getFileName().toString();
        String proj = old.getParent().getParent().getFileName().toString();
        String newName = oldName.replaceFirst("_v\\d+_", "_" + versionTag() + "r_");
        Path dir = cfg.outDir().resolve(proj).resolve(cls).resolve(newName);
        if (Files.exists(dir.resolve("result.json"))) {
            System.out.println("[" + oldName + "] gia' rivalutata, salto: " + newName);
            return null;
        }
        String code = Files.readString(codeFile);
        java.util.regex.Matcher pm = java.util.regex.Pattern.compile("(?m)^\\s*package\\s+([\\w.]+)\\s*;").matcher(code);
        String pkg = pm.find() ? pm.group(1) : "";
        String source = "src/main/java/" + (pkg.isEmpty() ? "" : pkg.replace('.', '/') + "/") + cls + ".java";
        String method = res.path("method").asText();
        Path project = cfg.inputs().resolve(proj);
        String start = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        System.out.println();
        System.out.println("[" + start + "] rivaluto " + oldName + " (" + res.path("model").asText() + ", " + cls + "." + method
                + ", esito originale " + res.path("finalOutcome").asText() + ")");
        SourceReader.Target target = new SourceReader().read(project, source, method);
        Path ws = dir.resolve("workspace");
        Files.createDirectories(ws);
        WorkspaceCopier.copy(project, ws);
        String mockitoJupiter = WorkspaceCopier.addMockitoJunitJupiter(ws.resolve("pom.xml"));
        Path testDir = ws.resolve("src/test/java").resolve(target.packageName().replace('.', '/'));
        Files.createDirectories(testDir);
        Path testFile = testDir.resolve(CodeExtractor.className(code) + ".java");
        Files.writeString(testFile, code);

        ObjectNode summary = json.createObjectNode();
        summary.put("prototypeVersion", Main.VERSION);
        summary.put("reevaluatedFrom", old.toString());
        summary.put("originalVersion", res.path("prototypeVersion").asText());
        if (mockitoJupiter != null) summary.put("mockitoJunitJupiterAdded", mockitoJupiter);
        summary.put("model", res.path("model").asText());
        summary.put("class", cls);
        summary.put("method", method);
        summary.put("promptVersion", res.path("promptVersion").asText());
        summary.put("finalOutcome", res.path("finalOutcome").asText());
        summary.put("attemptsUsed", res.path("attemptsUsed").asInt());
        summary.put("totalSeconds", res.path("totalSeconds").asLong());
        long e0 = System.currentTimeMillis();
        Rescue rescue = rescueCompile(summary.putObject("compileRescue"), code, Files.readString(mavenFile), ce, testFile, ws, dir);
        String line = evaluate(summary.putObject("evaluation"), Outcome.COMPILE_ERROR, testFile, ws, dir, target, method, rescue);
        summary.put("evaluationSeconds", (System.currentTimeMillis() - e0) / 1000);
        if (!cfg.keepWorkspace()) summary.put("workspaceKept", !deleteTree(ws));
        else summary.put("workspaceKept", true);
        json.writeValue(dir.resolve("result.json").toFile(), summary);
        // stesse colonne di riepilogo.txt degli script: esito, tentativi e durata sono quelli della prova originale
        String[] parts = oldName.split("_");
        String shortModel = parts.length > 2 ? parts[2] : "?", prompt = parts.length > 3 ? parts[3] : "?";
        String row = String.join("  ", start, "rivalutazione", versionTag() + "r", shortModel, prompt, proj, cls, method,
                res.path("finalOutcome").asText(), String.valueOf(res.path("attemptsUsed").asInt()),
                res.path("totalSeconds").asLong() + " s", line.replace("|", "  "), newName);
        System.out.println("    " + row);
        return row;
    }

    /** "v040" per la versione 0.4.0: entra nel nome delle cartelle. */
    static String versionTag() {
        return "v" + Main.VERSION.replace(".", "");
    }

    private record Measure(boolean compiled, List<SurefireReport.TestCase> cases, JacocoReport.Coverage coverage) {}

    /** Esegue i test con JaCoCo e legge esiti (Surefire) e copertura; salva report e output di Maven. */
    private Measure measure(Path ws, String testClass, boolean pomHasJacoco, String classInternalName, String method,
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
        JacocoReport.Coverage cov = JacocoReport.read(xml, classInternalName, method);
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
