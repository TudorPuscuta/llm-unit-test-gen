package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Correzione deterministica degli import (ImportFixer). */
class ImportFixerTest {

    @Test
    void aggiungeGliImportMancantiDopoIlPackage() {
        String code = """
                package it.x;

                class ATest {
                    @Test
                    void t() {
                        List<String> l = new ArrayList<>();
                        assertEquals(0, l.size());
                        when(m.get()).thenReturn(1);
                    }
                }
                """;
        List<String> added = new ArrayList<>();
        String out = ImportFixer.fix(code, added, List.of());
        assertTrue(out.startsWith("package it.x;\n\nimport org.junit.jupiter.api.Test;\n"));
        assertTrue(added.containsAll(List.of("org.junit.jupiter.api.Test", "java.util.List", "java.util.ArrayList",
                "static org.junit.jupiter.api.Assertions.assertEquals", "static org.mockito.Mockito.when")));
    }

    @Test
    void correggeUnImportNelPackageSbagliatoSenzaDuplicarlo() {
        String code = """
                import org.mockito.MockitoExtension;
                import org.mockito.junit.jupiter.MockitoExtension;
                @ExtendWith(MockitoExtension.class)
                class ATest {}
                """;
        List<String> added = new ArrayList<>();
        String out = ImportFixer.fix(code, added, List.of());
        assertEquals(1, out.split("import org.mockito.junit.jupiter.MockitoExtension;", -1).length - 1);
        assertFalse(out.contains("import org.mockito.MockitoExtension;"));
        assertTrue(added.contains("org.mockito.MockitoExtension -> org.mockito.junit.jupiter.MockitoExtension"));
    }

    @Test
    void usaGliImportDellaClasseTestata() {
        String code = "package it.x;\nclass ATest { void t(Model model, BindingResult r) {} }\n";
        List<String> added = new ArrayList<>();
        String out = ImportFixer.fix(code, added, List.of("import org.springframework.ui.Model;",
                "import org.springframework.validation.BindingResult;", "import org.springframework.stereotype.Controller;"));
        assertTrue(out.contains("import org.springframework.ui.Model;"));
        assertTrue(out.contains("import org.springframework.validation.BindingResult;"));
        assertFalse(out.contains("Controller;"), "Controller non e' usato nel test");
    }

    @Test
    void unUrlInUnaStringaNonNascondeIlRestoDellaRiga() {
        // fino alla v0.8.3 i commenti si toglievano con una regex: "//" dentro la stringa cancellava List dalla riga
        String code = "class ATest { void t() { String u = \"http://x\"; List<String> l = null; } }\n";
        List<String> added = new ArrayList<>();
        ImportFixer.fix(code, added, List.of());
        assertTrue(added.contains("java.util.List"));
    }

    @Test
    void nonToccaUnCodiceGiaCompleto() {
        String code = "import org.junit.jupiter.api.Test;\nclass ATest { @Test void t() {} }\n";
        List<String> added = new ArrayList<>();
        assertEquals(code, ImportFixer.fix(code, added, List.of()));
        assertTrue(added.isEmpty());
    }
}
