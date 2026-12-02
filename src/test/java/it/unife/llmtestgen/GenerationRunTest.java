package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Funzioni di supporto del ciclo di generazione (GenerationRun). */
class GenerationRunTest {

    @Test
    void packageImpostoDallaClasseTestata() {
        assertEquals("package it.y;\nclass A {}", GenerationRun.forcePackage("package it.sbagliato;\nclass A {}", "it.y"));
        assertEquals("package it.y;\nclass A {}", GenerationRun.forcePackage("class A {}", "it.y"));
        assertEquals("class A {}", GenerationRun.forcePackage("package it.x;\nclass A {}", ""));
    }

    @Test
    void caratteriNonAsciiComeEscapeUnicode() {
        assertEquals("String s = \"caff\\u00e8\";", GenerationRun.escapeNonAscii("String s = \"caffè\";"));
    }

    @Test
    void nomeBreveDelModello() {
        assertEquals("q25c-7b", GenerationRun.shortModel("qwen2.5-coder:7b"));
        assertEquals("q35-9b", GenerationRun.shortModel("qwen3.5:9b"));
    }

    @Test
    void testSospetti() {
        String mockDellaClasse = "class ATest { @Mock Calc calc; }";
        assertEquals(List.of("MOCK_CLASSE_TESTATA"), GenerationRun.suspicious(mockDellaClasse, "Calc", 1, null));
        assertEquals(List.of("MOCK_CLASSE_TESTATA"), GenerationRun.suspicious("var c = mock(Calc.class);", "Calc", 1, null));
        assertEquals(List.of(), GenerationRun.suspicious("class ATest { @Mock Repo repo; }", "Calc", 1, null));

        JacocoReport.Counter zero = new JacocoReport.Counter(0, 5), any = new JacocoReport.Counter(1, 5);
        JacocoReport.Coverage nonEseguito = new JacocoReport.Coverage(any, any, any, zero, zero, zero);
        assertEquals(List.of("METODO_NON_ESEGUITO"), GenerationRun.suspicious("class ATest {}", "Calc", 2, nonEseguito));
    }

    @Test
    void importDellaClasseTestataSenzaDuplicati() {
        SourceReader.Target t = new SourceReader.Target("it.x", "Calc", "import java.util.List;\nimport static x.Y.z;\nclass Calc {}",
                "", "", java.util.Map.of("Repo", "import java.util.List;\nimport java.util.Map;\nclass Repo {}"));
        assertEquals(List.of("import java.util.List;", "import java.util.Map;"), GenerationRun.sourceImports(t));
    }
}
