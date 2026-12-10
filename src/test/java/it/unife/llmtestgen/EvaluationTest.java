package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Test sospetti segnalati dalla valutazione (Evaluation). */
class EvaluationTest {

    @Test
    void testSospetti() {
        String mockDellaClasse = "class ATest { @Mock Calc calc; }";
        assertEquals(List.of("MOCK_CLASSE_TESTATA"), Evaluation.suspicious(mockDellaClasse, "Calc", 1, null));
        assertEquals(List.of("MOCK_CLASSE_TESTATA"), Evaluation.suspicious("var c = mock(Calc.class);", "Calc", 1, null));
        assertEquals(List.of(), Evaluation.suspicious("class ATest { @Mock Repo repo; }", "Calc", 1, null));

        JacocoReport.Counter zero = new JacocoReport.Counter(0, 5), any = new JacocoReport.Counter(1, 5);
        JacocoReport.Coverage nonEseguito = new JacocoReport.Coverage(any, any, any, zero, zero, zero);
        assertEquals(List.of("METODO_NON_ESEGUITO"), Evaluation.suspicious("class ATest {}", "Calc", 2, nonEseguito));
    }
}
