package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Estrazione del codice dalla risposta del modello e recupero delle risposte troncate (CodeExtractor). */
class CodeExtractorTest {

    @Test
    void prendeIlBloccoPiuLungoConUnaClasseEIgnoraIlRagionamento() {
        String r = "<think>class Finta {}</think>Ecco:\n```java\nint x;\n```\n```java\nclass ATest {\n  @Test void t() {}\n}\n```";
        assertEquals("class ATest {\n  @Test void t() {}\n}\n", CodeExtractor.extract(r));
    }

    @Test
    void senzaCodiceRestituisceNull() {
        assertNull(CodeExtractor.extract("Non so scrivere il test."));
    }

    @Test
    void recuperaIMetodiCompletiDiUnaRispostaTroncata() {
        String r = """
                ```java
                class ATest {
                    @Test
                    void uno() { String s = "}"; }

                    @Test
                    void due() {
                        assertEquals(
                """;
        CodeExtractor.Recovered rec = CodeExtractor.recoverTruncated(r);
        assertNotNull(rec);
        assertEquals(1, rec.tests());
        assertTrue(rec.code().contains("void uno()"));
        assertFalse(rec.code().contains("void due()"));
        assertTrue(rec.code().endsWith("}\n}\n"));
    }

    @Test
    void unaClasseGiaChiusaNonEUnTroncamento() {
        assertNull(CodeExtractor.recoverTruncated("```java\nclass ATest {\n  @Test void t() {}\n}\n```"));
    }

    @Test
    void nomeDellaClasse() {
        assertEquals("ATest", CodeExtractor.className("import x;\npublic class ATest {}"));
        assertNull(CodeExtractor.className("int x;"));
    }
}
