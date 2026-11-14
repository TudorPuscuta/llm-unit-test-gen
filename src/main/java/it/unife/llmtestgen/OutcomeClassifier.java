package it.unife.llmtestgen;

import java.util.regex.*;

/** Capisce dall'output di Maven se il tentativo e' compilato, fallito o passato. */
public class OutcomeClassifier {

    private static final Pattern TESTS_RUN = Pattern.compile("Tests run: (\\d+), Failures: (\\d+), Errors: (\\d+), Skipped: (\\d+)\\s*$", Pattern.MULTILINE);

    public record Result(Outcome outcome, int testsRun, int failures, int errors) {}

    public static Result classify(String mavenOutput, boolean timedOut) {
        if (timedOut) return new Result(Outcome.BUILD_ERROR, 0, 0, 0);
        if (mavenOutput.contains("COMPILATION ERROR")) return new Result(Outcome.COMPILE_ERROR, 0, 0, 0);
        // l'ultima riga "Tests run:" senza nome di classe e' il totale
        int run = 0, fail = 0, err = 0;
        Matcher m = TESTS_RUN.matcher(mavenOutput);
        while (m.find()) { run = Integer.parseInt(m.group(1)); fail = Integer.parseInt(m.group(2)); err = Integer.parseInt(m.group(3)); }
        if (run > 0 && (fail > 0 || err > 0)) return new Result(Outcome.TEST_FAILURE, run, fail, err);
        if (mavenOutput.contains("BUILD SUCCESS") && run > 0) return new Result(Outcome.PASS, run, 0, 0);
        return new Result(Outcome.BUILD_ERROR, run, fail, err);
    }
}
