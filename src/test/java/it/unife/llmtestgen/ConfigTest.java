package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/** Lettura delle opzioni a riga di comando (Config). */
class ConfigTest {

    @Test
    void comandoValido() {
        Config c = Config.parse(new String[]{"--project", "p", "--source", "src/main/java/A.java", "--method", "m",
                "--num-ctx", "7168", "--prompt", "v4", "--think", "false", "--dry-run"});
        assertEquals(Path.of("p").toAbsolutePath().normalize(), c.project());
        assertEquals("m", c.method());
        assertEquals(7168, c.numCtx());
        assertEquals(2048, c.numPredict());
        assertEquals("v4", c.promptVersion());
        assertEquals(Boolean.FALSE, c.think());
        assertTrue(c.dryRun());
        assertFalse(c.noPrune());
    }

    @Test
    void opzioneSconosciutaRifiutata() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> Config.parse(new String[]{
                "--project", "p", "--source", "A.java", "--method", "m", "--num-cxt", "7168"}));
        assertEquals("Opzione sconosciuta: --num-cxt", e.getMessage());
    }

    @Test
    void nomiVecchiAccettati() {
        String[] args = Config.newNames(new String[]{"--rivaluta", "r", "--progetti", "i", "--out", "o"});
        assertArrayEquals(new String[]{"--reevaluate", "r", "--inputs", "i", "--out", "o"}, args);
        Config c = Config.parse(args);
        assertEquals(Path.of("r").toAbsolutePath().normalize(), c.reevaluate());
        assertEquals(Path.of("i").toAbsolutePath().normalize(), c.inputs());
    }
}
