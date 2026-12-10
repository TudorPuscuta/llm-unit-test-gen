package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Nomi delle cartelle delle prove (RunNames). */
class RunNamesTest {

    @Test
    void nomeBreveDelModello() {
        assertEquals("q25c-7b", RunNames.shortModel("qwen2.5-coder:7b"));
        assertEquals("q35-9b", RunNames.shortModel("qwen3.5:9b"));
    }
}
