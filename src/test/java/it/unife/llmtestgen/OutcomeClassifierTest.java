package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Esito di un tentativo letto dall'output di Maven (OutcomeClassifier). */
class OutcomeClassifierTest {

    @Test
    void erroreDiCompilazione() {
        assertEquals(Outcome.COMPILE_ERROR, OutcomeClassifier.classify("[ERROR] COMPILATION ERROR :\n", false).outcome());
    }

    @Test
    void tuttiITestPassano() {
        String out = "[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.1 s -- in it.x.ATest\n"
                + "[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0\n[INFO] BUILD SUCCESS\n";
        OutcomeClassifier.Result r = OutcomeClassifier.classify(out, false);
        assertEquals(Outcome.PASS, r.outcome());
        assertEquals(3, r.testsRun());
    }

    @Test
    void qualcheTestFallisce() {
        OutcomeClassifier.Result r = OutcomeClassifier.classify("[ERROR] Tests run: 4, Failures: 1, Errors: 1, Skipped: 0\n[INFO] BUILD FAILURE\n", false);
        assertEquals(new OutcomeClassifier.Result(Outcome.TEST_FAILURE, 4, 1, 1), r);
    }

    @Test
    void timeoutONessunTest() {
        assertEquals(Outcome.BUILD_ERROR, OutcomeClassifier.classify("", true).outcome());
        assertEquals(Outcome.BUILD_ERROR, OutcomeClassifier.classify("[INFO] BUILD SUCCESS\n", false).outcome());
    }
}
