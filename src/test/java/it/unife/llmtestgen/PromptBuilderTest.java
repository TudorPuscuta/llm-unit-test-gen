package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Regole del prompt v4 decise dal programma e accorciamento dell'errore (PromptBuilder). */
class PromptBuilderTest {

    @Test
    void regolaMockitoSecondoLaClasse() {
        assertTrue(PromptBuilder.mockitoRule("Util", "strip", true, true).startsWith("strip is static: call it directly as Util.strip(...)"));
        assertTrue(PromptBuilder.mockitoRule("Service", "run", false, true).startsWith("Use Mockito to isolate the dependencies of Service"));
        assertTrue(PromptBuilder.mockitoRule("Calc", "add", false, false).startsWith("Calc has no dependencies: do not use Mockito"));
    }

    @Test
    void metodoStatico() {
        assertTrue(PromptBuilder.isStaticMethod("public static String strip(String s) {}", "strip"));
        assertFalse(PromptBuilder.isStaticMethod("/** non static */ public String strip(String s) {}", "strip"));
        assertFalse(PromptBuilder.isStaticMethod(null, "strip"));
    }

    @Test
    void erroreAccorciatoNelBudget() {
        String fb = "riga uno\n" + "x".repeat(400) + "\nriga tre";
        String t = PromptBuilder.trimFeedback(fb, 20);
        assertEquals("riga uno\nriga tre\n... (truncated)", t);
        assertTrue(ContextBuilder.estimate(t) <= 20);
    }

    @Test
    void ilPromptV4SiCaricaDalleRisorse() throws Exception {
        assertTrue(PromptBuilder.template("generate_v4.txt").contains("{{MOCKITO_RULE}}"));
    }
}
