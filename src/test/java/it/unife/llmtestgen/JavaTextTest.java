package it.unife.llmtestgen;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Lettura del codice Java come testo: commenti, stringhe e graffe (JavaText). */
class JavaTextTest {

    private static final String CODE = "int a = 1; // commento {\nString s = \"// non e' un commento { \\\" }\"; /* blocco } */ char c = '}';\n";

    @Test
    void togliICommentiMaNonLeStringhe() {
        assertEquals("int a = 1; \nString s = \"// non e' un commento { \\\" }\";   char c = '}';\n", JavaText.stripComments(CODE));
    }

    @Test
    void mascheraTenendoLePosizioni() {
        String m = JavaText.maskCommentsAndLiterals(CODE);
        assertEquals(CODE.length(), m.length());
        assertEquals(CODE.indexOf("char c"), m.indexOf("char c"));
        assertFalse(m.contains("{") || m.contains("}"), "le graffe in commenti, stringhe e caratteri non contano");
    }

    @Test
    void graffaDiChiusura() {
        String m = JavaText.maskCommentsAndLiterals("class A { void f() { String s = \"}\"; } }");
        assertEquals(m.length() - 1, JavaText.matching(m, m.indexOf('{')));
        assertEquals(-1, JavaText.matching("{ {", 0));
    }
}
