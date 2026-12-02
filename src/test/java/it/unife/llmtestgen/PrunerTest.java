package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Potatura, disattivazione con @Disabled e lettura degli errori di compilazione (Pruner). */
class PrunerTest {

    private static final String CODE = """
            package it.x;

            import org.junit.jupiter.api.Test;

            class CalcTest {
                // @Test in un commento non conta
                private final String s = "@Test anche in una stringa";

                @Test
                void somma() {
                    assertEquals(2, 1 + 1);
                }

                @Test
                void divisione() {
                    if (true) { assertEquals(1, 1); }
                }

                void appoggio() {}
            }
            """;

    @Test
    void trovaSoloIMetodiDiTestVeri() {
        assertEquals(List.of("somma", "divisione"), Pruner.testMethodNames(CODE));
    }

    @Test
    void disattivaUnTestConMotivoEImport() {
        Pruner.DisableResult r = Pruner.disable(CODE, List.of("divisione", "inesistente"), Map.of("divisione", "AssertionError: 1 != 2"));
        assertEquals(List.of("divisione"), r.disabled());
        assertEquals(List.of("inesistente"), r.notFound());
        assertTrue(r.code().contains("import org.junit.jupiter.api.Disabled;"));
        assertTrue(r.code().contains("    @Disabled(\"Fallisce sul codice attuale: AssertionError: 1 != 2\")\n    @Test\n    void divisione()"));
        assertEquals(List.of("somma"), Pruner.activeTestMethodNames(r.code()));
        assertEquals(List.of("somma", "divisione"), Pruner.testMethodNames(r.code()), "il test disattivato resta nel file");
    }

    @Test
    void ilMotivoNonRompeLaStringaJava() {
        String r = Pruner.reasonLiteral("expected \"a\"\n but was C:\\x " + "z".repeat(300));
        assertTrue(r.startsWith("Fallisce sul codice attuale: expected \\\"a\\\" but was C:\\\\x"));
        assertFalse(r.contains("\n"));
        assertTrue(r.endsWith("..."));
    }

    @Test
    void togliUnTestLasciaGliAltri() {
        Pruner.Result r = Pruner.prune(CODE, List.of("somma"));
        assertEquals(List.of("somma"), r.removed());
        assertEquals(List.of("divisione"), Pruner.testMethodNames(r.code()));
        assertTrue(r.code().contains("void appoggio() {}"));
    }

    @Test
    void erroriDiCompilazioneLettiUnaVoltaSola() {
        String out = """
                [ERROR] COMPILATION ERROR :
                [ERROR] /C:/w/src/test/java/it/x/CalcTest.java:[11,9] cannot find symbol
                [ERROR] /C:/w/src/test/java/it/x/CalcTest.java:[3,1] package does not exist
                [ERROR] /C:/w/src/test/java/it/x/Altro.java:[5,1] non conta
                [ERROR] /C:/w/src/test/java/it/x/CalcTest.java:[11,9] cannot find symbol
                """;
        List<Pruner.CompileError> e = Pruner.compileErrors(out, "CalcTest");
        assertEquals(List.of(new Pruner.CompileError(11, "cannot find symbol"), new Pruner.CompileError(3, "package does not exist")), e);
    }

    @Test
    void erroreDentroUnTestOFuori() {
        Pruner.TestsAtLines at = Pruner.testsAtLines(CODE, List.of(
                new Pruner.CompileError(11, "cannot find symbol"),   // dentro somma
                new Pruner.CompileError(3, "import sbagliato")));     // riga dell'import
        assertEquals(Map.of("somma", "cannot find symbol"), at.tests());
        assertEquals(List.of(3), at.outside());
    }
}
