package it.unife.llmtestgen;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Recupero dei test che compilano, quando nessun tentativo compila (v0.7.0). */
class CompileRescue {

    private final MavenRunner mvn;

    CompileRescue(MavenRunner mvn) {
        this.mvn = mvn;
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
    Rescue run(ObjectNode node, String code, String mavenOutput, int attempt, Path testFile, Path ws,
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
}
