package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Funzioni che sistemano il codice del modello nel ciclo di generazione (RepairLoop). */
class RepairLoopTest {

    @Test
    void packageImpostoDallaClasseTestata() {
        assertEquals("package it.y;\nclass A {}", RepairLoop.forcePackage("package it.sbagliato;\nclass A {}", "it.y"));
        assertEquals("package it.y;\nclass A {}", RepairLoop.forcePackage("class A {}", "it.y"));
        assertEquals("class A {}", RepairLoop.forcePackage("package it.x;\nclass A {}", ""));
    }

    @Test
    void caratteriNonAsciiComeEscapeUnicode() {
        assertEquals("String s = \"caff\\u00e8\";", RepairLoop.escapeNonAscii("String s = \"caffè\";"));
    }

    @Test
    void importDellaClasseTestataSenzaDuplicati() {
        SourceReader.Target t = new SourceReader.Target("it.x", "Calc", "import java.util.List;\nimport static x.Y.z;\nclass Calc {}",
                "", "", java.util.Map.of("Repo", "import java.util.List;\nimport java.util.Map;\nclass Repo {}"));
        assertEquals(List.of("import java.util.List;", "import java.util.Map;"), RepairLoop.sourceImports(t));
    }
}
