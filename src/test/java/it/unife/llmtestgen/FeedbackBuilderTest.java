package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Messaggio d'errore breve restituito al modello (FeedbackBuilder). */
class FeedbackBuilderTest {

    private static final String TEST_CODE = "package it.x;\nclass ATest {\n  void t() { foo(); }\n}\n";

    @Test
    void erroriDiCompilazioneConIlTestoDellaRiga() {
        String out = """
                [ERROR] COMPILATION ERROR :
                [INFO] -------------------------------------------------------------
                [ERROR] /C:/w/src/test/java/it/x/ATest.java:[3,14] cannot find symbol
                  symbol:   method foo()
                [INFO] 1 error
                [ERROR] /C:/w/src/test/java/it/x/ATest.java:[3,14] cannot find symbol
                """;
        String fb = FeedbackBuilder.build(Outcome.COMPILE_ERROR, out, TEST_CODE);
        assertEquals("ATest.java:[3,14] cannot find symbol\n    line 3: void t() { foo(); }\nsymbol:   method foo()", fb);
    }

    @Test
    void dettaglioDiUnTestFallito() {
        String out = """
                [ERROR] it.x.ATest.t -- Time elapsed: 0.01 s <<< FAILURE!
                org.opentest4j.AssertionFailedError: expected: <1> but was: <2>
                \tat it.x.ATest.t(ATest.java:3)
                [INFO] Results:
                """;
        String fb = FeedbackBuilder.build(Outcome.TEST_FAILURE, out, TEST_CODE);
        assertEquals("t: AssertionFailedError: expected: <1> but was: <2>  (at ATest.java:3)\n    line 3: void t() { foo(); }", fb);
    }

    @Test
    void nomeSempliceDellEccezione() {
        assertEquals("UnnecessaryStubbingException: x",
                FeedbackBuilder.simpleException("org.mockito.exceptions.misusing.UnnecessaryStubbingException: x"));
    }
}
