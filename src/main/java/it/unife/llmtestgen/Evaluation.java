package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/** Valutazione dei test di una prova: copertura con tutti i test, potatura dei test che falliscono, copertura dopo, test sospetti. */
class Evaluation {

    private final Config cfg;
    private final MavenRunner mvn;

    Evaluation(Config cfg, MavenRunner mvn) {
        this.cfg = cfg;
        this.mvn = mvn;
    }

    /**
     * v0.3.0: misure "prima" (metriche del professore, con tutti i test) e potatura con misure "dopo".
     * v0.6.0: la potatura non toglie piu' i test che falliscono, li disattiva con @Disabled e il motivo
     * (indicazione del professore: i test falliti restano tracciati). La copertura "dopo" non cambia: i test
     * disattivati non vengono eseguiti.
     * @return la parte della riga RIEPILOGO dopo i secondi
     */
    String evaluate(ObjectNode eval, Outcome outcome, Path testFile, Path ws, Path runDir,
                    SourceReader.Target target, String method, CompileRescue.Rescue rescue) throws IOException, InterruptedException {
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
            String c = JavaText.maskCommentsAndLiterals(code);
            String q = Pattern.quote(cls);
            boolean annotated = Pattern.compile("@(Mock|Spy)\\b[^;{]*?\\b" + q + "\\s+\\w+\\s*[;=]").matcher(c).find();
            boolean call = Pattern.compile("\\b(mock|spy)\\s*\\(\\s*" + q + "\\.class").matcher(c).find();
            if (annotated || call) out.add("MOCK_CLASSE_TESTATA");
        }
        if (kept > 0 && after != null && after.methodLine().total() > 0 && after.methodLine().covered() == 0)
            out.add("METODO_NON_ESEGUITO");
        return out;
    }

    private record Measure(boolean compiled, List<SurefireReport.TestCase> cases, JacocoReport.Coverage coverage) {}

    /** Esegue i test con JaCoCo e legge esiti (Surefire) e copertura; salva report e output di Maven. */
    private Measure measure(Path ws, String testClass, boolean pomHasJacoco, String classInternalName, String method,
                            Path jacocoCopy, Path mavenLog) throws IOException, InterruptedException {
        Path target = ws.resolve("target");
        FileUtils.cleanReports(target);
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
}
