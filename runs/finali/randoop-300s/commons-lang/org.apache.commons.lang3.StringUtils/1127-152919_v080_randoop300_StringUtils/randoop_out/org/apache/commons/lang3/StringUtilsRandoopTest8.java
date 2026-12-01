package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest8 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test04001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04001");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "-52");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04002");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "100\0011\0011");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04003");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04004");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("HI!", '\n');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("100 1 1");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("101-115211132", strArray4, strArray7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 3");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "100", "1", "1" });
    }

    @Test
    public void test04005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04005");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "-1a0a0a10a-1", "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04006");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", 14);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str3, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04007");
        int int2 = org.apache.commons.lang3.CharUtils.compare('A', '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 30 + "'", int2 == 30);
    }

    @Test
    public void test04008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04008");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("I!", "65533I100I1I65533I65533I065533H100H1H65533H65533H0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04009");
        float[] floatArray0 = new float[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(floatArray0, 'a', 72, (int) 'H');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 72");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test04010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04010");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("-1\001100\0011\001-1\001-1\0010", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\001100\0011\001-1\001-1\0010" + "'", str2, "-1\001100\0011\001-1\001-1\0010");
    }

    @Test
    public void test04011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04011");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance(charSequence0, (java.lang.CharSequence) "0");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04012");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "\ufffd\ufffd\000\\u00a4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04013");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("1.0a72.0a0.0a-13.0a101.0", (-13), (int) '0');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str3, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test04014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04014");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA444444444444444444HI!-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA444444444444444444HI!-141004100410HI!" + "'", str1, "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test04015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04015");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", (java.lang.CharSequence) "AAAAAAAAAA");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04016");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", "class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 143??class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;??                                                                                                                                               ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04017");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('\r');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04018");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("-1\n100\n1\n-1\n-1\n0", "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", 0, 92);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1\n100\n1\n-1\n-1\n0" + "'", str4, "-1\n100\n1\n-1\n-1\n0");
    }

    @Test
    public void test04019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04019");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04020");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("410-141004100410-141004100410HI!", "\\u005c", "1HI!\001hi!\001\001\001\001HI!1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "410-141004100410-141004100410HI!" + "'", str3, "410-141004100410-141004100410HI!");
    }

    @Test
    public void test04021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04021");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "141004100410                                                   u0034                                                    141004100410", (java.lang.CharSequence) "CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04022");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "1.0472.040.04-13.04101.0\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r1.0472.040.04-13.04101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04023");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-31) + "'", int2 == (-31));
    }

    @Test
    public void test04024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04024");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "\\u0068");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 6 + "'", int1 == 6);
    }

    @Test
    public void test04025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04025");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh", 302);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04026");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049", 59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000" + "'", str2, "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000");
    }

    @Test
    public void test04027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04027");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((-3));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04028");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("-1.0#10.0#0.0", 48);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0#10.0#0.0" + "'", str2, "-1.0#10.0#0.0");
    }

    @Test
    public void test04029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04029");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04030");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 42);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04031");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("          ", "\\!");
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissing("f", (java.lang.CharSequence) "-1-100-100-1", (java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("                                        A\000 \000#\0004\000A\000#                                         ", (java.lang.Object[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "          " });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "f-1-100-100-1" + "'", str9, "f-1-100-100-1");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "          " + "'", str10, "          ");
    }

    @Test
    public void test04032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04032");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray11);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", charArray11);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 2, charArray11);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
    }

    @Test
    public void test04033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04033");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("1.0#72.0#0.0#-13.0#101.0", 0, '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0#72.0#0.0#-13.0#101.0" + "'", str3, "1.0#72.0#0.0#-13.0#101.0");
    }

    @Test
    public void test04034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04034");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('I');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0049" + "'", str1, "\\u0049");
    }

    @Test
    public void test04035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04035");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('\n', 38);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str2, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test04036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04036");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;", '-', '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test04037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04037");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1A0A0A10A-1", "          141004100410           ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test04038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04038");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('H');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04039");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("-71.0\r60.0\r33.0\r31.0\r60.0", "6");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-71.0\r60.0\r33.0\r31.0\r60.0" + "'", str2, "-71.0\r60.0\r33.0\r31.0\r60.0");
    }

    @Test
    public void test04040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04040");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", '-');
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test04041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04041");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("100\n1\n1", "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100\n1\n1" + "'", str2, "100\n1\n1");
    }

    @Test
    public void test04042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04042");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad(" \000#", 59, '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#" + "'", str3, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
    }

    @Test
    public void test04043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04043");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class", "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str2, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test04044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04044");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\r');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'h');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0\r1.0\r100.0" + "'", str7, "32.0\r1.0\r100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0h1.0h100.0" + "'", str9, "32.0h1.0h100.0");
    }

    @Test
    public void test04045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04045");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04046");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04047");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\001', 10, (int) '\r');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 13");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "104-145241432" + "'", str11, "104-145241432");
    }

    @Test
    public void test04048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04048");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1", "               HI               ", "65533100165533655330");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1" + "'", str3, "00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1");
    }

    @Test
    public void test04049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04049");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", 35);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          49 48 49 48 48 48 48 49 5" + "'", str2, "          49 48 49 48 48 48 48 49 5");
    }

    @Test
    public void test04050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04050");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", 69);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04051");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'a');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '-');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H', (int) '\n', (-40));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, '9');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533a100a1a65533a65533a0" + "'", str3, "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533-100-1-65533-65533-0" + "'", str5, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6553391009196553396553390" + "'", str11, "6553391009196553396553390");
    }

    @Test
    public void test04052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04052");
        java.lang.CharSequence[] charSequenceArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", charSequenceArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04053");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1", 'f');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f" + "'", str2, "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f");
    }

    @Test
    public void test04054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04054");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("65533HaH100HaH1HaH65533HaH65533HaH0", "023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533HaH100HaH1HaH65533HaH65533HaH0" + "'", str2, "65533HaH100HaH1HaH65533HaH65533HaH0");
    }

    @Test
    public void test04055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04055");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str1, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test04056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04056");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('f');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04057");
        java.lang.String[] strArray0 = null;
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.stripAll(strArray0, "\\u002332.0\r1.0\r100.0");
        org.junit.Assert.assertNull(strArray2);
    }

    @Test
    public void test04058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04058");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04059");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04060");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "-52-110101101-1", (java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test04061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04061");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("-1.0#10.0#0.0", "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "HI!\\hi!\\\\\\\\HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0#10.0#0.0" + "'", str3, "-1.0#10.0#0.0");
    }

    @Test
    public void test04062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04062");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04063");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'I', (-5), (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test04064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04064");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", 82);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test04065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04065");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (java.lang.CharSequence) "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04066");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04067");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("-1!100!100!10", 'I');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1!100!100!10" + "'", str2, "-1!100!100!10");
    }

    @Test
    public void test04068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04068");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", 325);
        java.lang.CharSequence charSequence4 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "i" });
        org.junit.Assert.assertEquals("'" + charSequence4 + "' != '" + "i" + "'", charSequence4, "i");
    }

    @Test
    public void test04069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04069");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '-' + "'", char1 == '-');
    }

    @Test
    public void test04070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04070");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04071");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "                                                    4300u                                                   0000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04072");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (java.lang.CharSequence) "!ih\\U0034IH!I", 92);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04073");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\\u0000                                                   u0034", (java.lang.CharSequence) "\\u002332.0\r1.0\r100.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04074");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("100#10#100#0", "444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100#10#100#0" + "'", str2, "100#10#100#0");
    }

    @Test
    public void test04075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04075");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001", "-71.0\r60.0\r33.0\r31.0\r60.0", "aaaaaaaaaa");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04076");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '1');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '-');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '!');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'f', 0, 60);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 60");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test04077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04077");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray4, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray4, '!');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.toString(byteArray4, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: #u0034?d????\\u0034??????????HI\\u0034u0034?d????\\u0034??????????va.lang.String;!ihHI\\u0034!ih");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1!100!100!10" + "'", str8, "-1!100!100!10");
    }

    @Test
    public void test04078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04078");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("034\001", (-12), "                     \\u000d                     ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "034\001" + "'", str3, "034\001");
    }

    @Test
    public void test04079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04079");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("65533\r4\r4\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\r4\r4\r65533\r65533" + "'", str1, "65533\r4\r4\r65533\r65533");
    }

    @Test
    public void test04080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04080");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "- -");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04081");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04082");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA" + "'", str2, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA");
    }

    @Test
    public void test04083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04083");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a #4a#", "-1h0h0h10h-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04084");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034" + "'", str2, "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034");
    }

    @Test
    public void test04085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04085");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("-1!100!100!10", (int) '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04086");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\000', 51);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 51 + "'", int2 == 51);
    }

    @Test
    public void test04087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04087");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("32.0#1.0#100.0", "\\u0021");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0#1.0#100.0" + "'", str2, "32.0#1.0#100.0");
    }

    @Test
    public void test04088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04088");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('#');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '#' + "'", char1 == '#');
    }

    @Test
    public void test04089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04089");
        char[] charArray3 = new char[] { ' ' };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray3, 'a');
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray3);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003", charArray3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray3, '\000', 65, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + " " + "'", str5, " ");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test04090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04090");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IH!IH!IH!!", "- -", (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissing("", (java.lang.CharSequence) "va.lang.String;class [Ljava.lang.String;class [Ljava", (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "IH!IH!IH!!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str6, "va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test04091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04091");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a" + "'", str2, "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a");
    }

    @Test
    public void test04092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04092");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("9741044105433497");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9741044105433497" + "'", str1, "9741044105433497");
    }

    @Test
    public void test04093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04093");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("                                 D000U\\                                 ", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 D000U\\                                 " + "'", str2, "                                 D000U\\                                 ");
    }

    @Test
    public void test04094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04094");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ', 5, 5);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "-------------------------------140404104-1------------------------------");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: -------------------------------140404104-1------------------------------");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test04095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04095");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + ' ' + "'", char1 == ' ');
    }

    @Test
    public void test04096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04096");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("65533\r4\r4\r65533\r65533", "0", (-32));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "65533\r4\r4\r65533\r65533" });
    }

    @Test
    public void test04097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04097");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("100 10 100 0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100 10 100 0" + "'", str1, "100 10 100 0");
    }

    @Test
    public void test04098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04098");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("HI!hi!HI!                                                               ", "023002300230023002300234");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!                                                               " + "'", str2, "HI!hi!HI!                                                               ");
    }

    @Test
    public void test04099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04099");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "HI!", 32);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissing("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence) "-1.0\\10.0\\0.0", (java.lang.CharSequence[]) strArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray6);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "\\!", (int) '0');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.replaceEach("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", strArray6, strArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 11");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str7, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str8, "-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str9, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "" });
    }

    @Test
    public void test04100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04100");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("          141004100410           ", "0034", 35);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          141004100410           " + "'", str3, "          141004100410           ");
    }

    @Test
    public void test04101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04101");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "", 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04102");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih", "101-115211132");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04103");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("HI!-141...\\u0000", "68.0I-28.0I111.0I10.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141...\\u0000" + "'", str2, "HI!-141...\\u0000");
    }

    @Test
    public void test04104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04104");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("HI!\rhi!\r\r\r\rHI!", 99);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04105");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04106");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04107");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04108");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("10a0a-1a099", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (-31), 42);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str4, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04109");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04110");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '!' + "'", char1 == '!');
    }

    @Test
    public void test04111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04111");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("1.0 72.0 0.0 -13.0 101.0", 69, '6');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666" + "'", str3, "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666");
    }

    @Test
    public void test04112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04112");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("\\U0034", (int) '6');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034" + "'", str2, "\\U0034");
    }

    @Test
    public void test04113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04113");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "#a\000 \000#\0004\000a\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04114");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.substringsBetween("", "HI4", "a #4a#");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.split("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "aa a#a4aaa#", (int) (short) -1);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEach("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", strArray4, strArray8);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "\000", "\000\000HI\\u" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str10, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04115");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("hi", 150);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi" + "'", str2, "hi");
    }

    @Test
    public void test04116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04116");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("65533a100a1a65533a65533a0", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533a100a1a65533a65533a0" + "'", str2, "65533a100a1a65533a65533a0");
    }

    @Test
    public void test04117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04117");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("          ...", 'A');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A          ...A" + "'", str2, "A          ...A");
    }

    @Test
    public void test04118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04118");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (java.lang.CharSequence) "#a\000 \000#\0004\000a\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04119");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000', 87, (-25));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0', (-22), 79);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -22");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test04120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04120");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "3ava3", (java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04121");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04122");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase(charSequence0, (java.lang.CharSequence) "-1a0a0a10a-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04123");
        java.lang.Object[] objArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(objArray0, 'a', 61, 150);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test04124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04124");
        char[] charArray10 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (int) (byte) 100, charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "4----1.0#72.0#0.0#-13.0#101.0-----4", (-9), charArray10);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-1\0010\0010\00110\001-", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + " \000#\n" + "'", str12, " \000#\n");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + " \000#\n" + "'", str14, " \000#\n");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 8 + "'", int15 == 8);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test04125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04125");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0000                                                   u0034" + "'", str1, "\\u0000                                                   u0034");
    }

    @Test
    public void test04126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04126");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("-1A0A0A10A-1", "HI!\000h4hi!4hi!\000\000\000\000HI!", "\r\r                                                   U0034                                                    ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1A0A0A10A-1" + "'", str3, "-1A0A0A10A-1");
    }

    @Test
    public void test04127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04127");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04128");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "97-104-105-33-97", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test04129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04129");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\ufffdd\001\ufffd\ufffd\000\\u0034", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdD\001\ufffd\ufffd\000\\U0034" + "'", str2, "\ufffdD\001\ufffd\ufffd\000\\U0034");
    }

    @Test
    public void test04130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04130");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04131");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("41004", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "41004" + "'", str2, "41004");
    }

    @Test
    public void test04132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04132");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04133");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04134");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ", (-8));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04135");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("\\U0034", "65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553", (-39));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U00" });
    }

    @Test
    public void test04136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04136");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str1, "\\u0000                                                   u0034                                                    ");
    }

    @Test
    public void test04137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04137");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("                                 \\U000D                                 ", "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#", 55);
        org.junit.Assert.assertNotNull(strArray3);
    }

    @Test
    public void test04138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04138");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("\ufffd\ufffd\000\\u00a4", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u00a4" + "'", str2, "\ufffd\ufffd\000\\u00a4");
    }

    @Test
    public void test04139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04139");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "          49 48 49 48 48 48 48 49 5");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5" + "'", str2, "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5");
    }

    @Test
    public void test04140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04140");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((-578));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04141");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str2, "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test04142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04142");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI4!!!!!!!!!!" + "'", str1, "HI4!!!!!!!!!!");
    }

    @Test
    public void test04143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04143");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04144");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#", "", 63);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, 'a');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000", "\000#\0004\000A\000#" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#" + "'", str5, "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#");
    }

    @Test
    public void test04145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04145");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!" + "'", str2, "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!");
    }

    @Test
    public void test04146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04146");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, ' ', (int) (byte) 100, (-52));
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, '\r');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, '\r');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, 'A');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533\r100\r1\r65533\r65533\r0" + "'", str7, "65533\r100\r1\r65533\r65533\r0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "65533\r100\r1\r65533\r65533\r0" + "'", str9, "65533\r100\r1\r65533\r65533\r0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "65533A100A1A65533A65533A0" + "'", str11, "65533A100A1A65533A65533A0");
    }

    @Test
    public void test04147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04147");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("\\U000D");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D" + "'", str1, "\\U000D");
    }

    @Test
    public void test04148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04148");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h", "h", 69);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0", (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test04149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04149");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\000', (int) (short) 1, (int) '4');
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence[]) strArray11);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;", 11, (-5));
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!" + "'", str14, "HI!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!\000\000\000\000HI!" + "'", str18, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test04150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04150");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("-1.0010.000.0", 57);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0010.000.0" + "'", str2, "-1.0010.000.0");
    }

    @Test
    public void test04151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04151");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("HI4!!!!!!!!!!", "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04152");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "-71.0a60.0a33.0a31.0a60.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04153");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\001', 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-96) + "'", int2 == (-96));
    }

    @Test
    public void test04154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04154");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('4', (-32));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04155");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\\u000a");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 92, 117, 48, 48, 48, 97 });
    }

    @Test
    public void test04156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04156");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("010a0a-1a", "i!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "010a0a-1a" + "'", str2, "010a0a-1a");
    }

    @Test
    public void test04157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04157");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "34IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04158");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 71 + "'", int2 == 71);
    }

    @Test
    public void test04159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04159");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\r", "          ");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "-1\001100\0011\001-1\001-1\0010", (java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\r" });
        org.junit.Assert.assertNull(str5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test04160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04160");
        double[] doubleArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '9');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test04161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04161");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04162");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04163");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("                                                                                         aa a#a4aaa#", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                         AA A#A4AAA#" + "'", str2, "                                                                                         AA A#A4AAA#");
    }

    @Test
    public void test04164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04164");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "\\!", (int) '0');
        java.lang.String[] strArray12 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "");
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("65533100165533655330", strArray4, strArray12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 11 vs 6");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test04165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04165");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", '1');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;1" + "'", str2, "1class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;1");
    }

    @Test
    public void test04166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04166");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!", "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 0);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!                                 ", "U", "D                                 hi!                                 ", "U", "D                                                                  ", "U", "D                                                                  ", "U", "D                                                                  ", "U", "D                                 ", "!" });
    }

    @Test
    public void test04167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04167");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("a65533a65533a0100a165533a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a65533a65533a0100a165533a" + "'", str1, "a65533a65533a0100a165533a");
    }

    @Test
    public void test04168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04168");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "a\000 \000#\0004\000a\000#", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04169");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!", "100\n1\n1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!" + "'", str2, "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!");
    }

    @Test
    public void test04170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04170");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("HI!-141...", "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04171");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-91) + "'", int2 == (-91));
    }

    @Test
    public void test04172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04172");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("-1a100a1a-1a-1a0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '-' + "'", char1 == '-');
    }

    @Test
    public void test04173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04173");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("                     \\u000d                     ", "HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                     \\u000d                     " + "'", str2, "                     \\u000d                     ");
    }

    @Test
    public void test04174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04174");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("", "HI\001HIH\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04175");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("------", "#a\000 \000#\0004\000a\000", (int) '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "------" + "'", str3, "------");
    }

    @Test
    public void test04176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04176");
        char[] charArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray0, '9', 1, (-55));
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test04177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04177");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("-", "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04178");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, '6', 24, 0);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, '\001');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(intArray1, '#', (-59), 111);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -59");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str3, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149" + "'", str9, "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
    }

    @Test
    public void test04179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04179");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test04180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04180");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("32.041.04100.0", (-4));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.041.04100.0" + "'", str2, "32.041.04100.0");
    }

    @Test
    public void test04181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04181");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("6", "HI\\u0000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6" + "'", str2, "6");
    }

    @Test
    public void test04182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04182");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("\0010034\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\0010034\001" + "'", str1, "\0010034\001");
    }

    @Test
    public void test04183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04183");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", "                                 D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str3, "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
    }

    @Test
    public void test04184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04184");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0", "32.0I1.0I100.0");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.joinWith("\0010034", (java.lang.Object[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1 100 1 -1 -1 0" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1 100 1 -1 -1 0" + "'", str4, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test04185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04185");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("32.0\0011.0\001100.0", (-8), '3');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "32.0\0011.0\001100.0" + "'", str3, "32.0\0011.0\001100.0");
    }

    @Test
    public void test04186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04186");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("\\!", "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test04187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04187");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) " \n\000\n#\n\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04188");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", '6', '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D" + "'", str3, "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
    }

    @Test
    public void test04189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04189");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", (java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04190");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04191");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("0000", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0000" + "'", str2, "0000");
    }

    @Test
    public void test04192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04192");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", (java.lang.CharSequence) "023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", (int) 'H');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04193");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0h10.0h0.0" + "'", str1, "-1.0h10.0h0.0");
    }

    @Test
    public void test04194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04194");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", (int) (byte) 1, "65533\r4\r4\r65533\r65533");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!" + "'", str3, "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!");
    }

    @Test
    public void test04195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04195");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 150);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04196");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "101-115211132", (java.lang.CharSequence) "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097HI!9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 3 + "'", int2 == 3);
    }

    @Test
    public void test04197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04197");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101." + "'", str1, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.");
    }

    @Test
    public void test04198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04198");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "9701040105033097", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test04199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04199");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("a#4a#", 82, 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test04200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04200");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", charArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray9, '\r');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str14, "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
    }

    @Test
    public void test04201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04201");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "32.0h1.0h100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04202");
        byte[][] byteArray0 = null;
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.join(byteArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test04203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04203");
        char[] charArray4 = new char[] {};
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray4);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!", charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u0001", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] {});
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test04204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04204");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04205");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith(charSequence0, (java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04206");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '9', (-9), 33);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -9");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0h10.0h0.0" + "'", str11, "-1.0h10.0h0.0");
    }

    @Test
    public void test04207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04207");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", 38, 60);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04208");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("65533\r4\r4\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533446553365533" + "'", str1, "65533446553365533");
    }

    @Test
    public void test04209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04209");
        int int2 = org.apache.commons.lang3.StringUtils.compare("-1\n1\n0\n10", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 12 + "'", int2 == 12);
    }

    @Test
    public void test04210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04210");
        char[] charArray7 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(charArray7, '\n');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray7, '-');
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049", (-9), charArray7);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + " \n\000\n#\n\n" + "'", str10, " \n\000\n#\n\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + " -\000-#-\n" + "'", str12, " -\000-#-\n");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
    }

    @Test
    public void test04211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04211");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("I\\u0034!ih!ihH", 22);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I\\u0034!ih!ihH" + "'", str2, "I\\u0034!ih!ihH");
    }

    @Test
    public void test04212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04212");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", "aH H#H4HaH#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!" + "'", str2, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
    }

    @Test
    public void test04213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04213");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\n', '9');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-47) + "'", int2 == (-47));
    }

    @Test
    public void test04214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04214");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020", 52, "\n");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020" + "'", str3, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020");
    }

    @Test
    public void test04215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04215");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\001\001\001\001\001\001\001\001\001\001", 'A');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\001' + "'", char2 == '\001');
    }

    @Test
    public void test04216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04216");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("hhhhhhhh");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'h' + "'", char1 == 'h');
    }

    @Test
    public void test04217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04217");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hhhhhhhh", "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "", "", "", "", "", "", "", "" });
    }

    @Test
    public void test04218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04218");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\U002332.0\r1.0\r100.", (java.lang.CharSequence) "65533\r \000#\n\r \000#\n\r65533\r65533\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04219");
        byte[] byteArray6 = new byte[] { (byte) 1, (byte) 10, (byte) -1, (byte) 10, (byte) -1, (byte) 1 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '6');
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 1, (byte) 10, (byte) -1, (byte) 10, (byte) -1, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str8, "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str10, "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "1h10h-1h10h-1h1" + "'", str12, "1h10h-1h10h-1h1");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "16106-16106-161" + "'", str14, "16106-16106-161");
    }

    @Test
    public void test04220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04220");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", "\\u0021");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI" + "'", str2, "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
    }

    @Test
    public void test04221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04221");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04222");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI" + "'", str1, "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI");
    }

    @Test
    public void test04223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04223");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 579 + "'", int2 == 579);
    }

    @Test
    public void test04224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04224");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04225");
        java.lang.CharSequence charSequence2 = null;
        java.lang.CharSequence charSequence3 = null;
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray11, '\000');
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence3, charArray11);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsNone(charSequence2, charArray11);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "#", charArray11);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", charArray11);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.valueOf(charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str14, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "a #4a#" + "'", str19, "a #4a#");
    }

    @Test
    public void test04226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04226");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("9741044105433497", '\000');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "9741044105433497" });
    }

    @Test
    public void test04227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04227");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("", "A-1-100-100-1A", "65533446553365533");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04228");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H", (java.lang.CharSequence) "                 #a\000 \000#\0004\000a\000                 ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04229");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04230");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str3, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04231");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\0010034\001", (java.lang.CharSequence) "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 92);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04232");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 69);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04233");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "HI!hi!HI!");
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEach("100\n10\n100\n0", strArray5, strArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray8);
        java.lang.String[] strArray25 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray27 = org.apache.commons.lang3.StringUtils.stripAll(strArray25, "");
        java.lang.String str28 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray25);
        java.lang.String str29 = org.apache.commons.lang3.StringUtils.prependIfMissing("          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray25);
        java.lang.String str30 = org.apache.commons.lang3.StringUtils.appendIfMissing("I!", (java.lang.CharSequence) "32.0#1.0#100.0", (java.lang.CharSequence[]) strArray25);
        java.lang.String str31 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("-52", strArray8, strArray25);
        java.lang.String str32 = org.apache.commons.lang3.StringUtils.prependIfMissing("", (java.lang.CharSequence) "-1.0I10.0I0.0", (java.lang.CharSequence[]) strArray25);
        java.lang.Class<?> wildcardClass33 = strArray25.getClass();
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100\n10\n100\n0" + "'", str11, "100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(strArray25);
        org.junit.Assert.assertArrayEquals(strArray25, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray27);
        org.junit.Assert.assertArrayEquals(strArray27, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str28, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str29, "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "I!" + "'", str30, "I!");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "-52" + "'", str31, "-52");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test04234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04234");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('H');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04235");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("6", "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6" + "'", str2, "6");
    }

    @Test
    public void test04236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04236");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray3);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '\\');
        java.lang.Class<?> wildcardClass9 = strArray3.getClass();
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "I!" + "'", str4, "I!");
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "I!" + "'", str6, "I!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "I!" + "'", str8, "I!");
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test04237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04237");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "HI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04238");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) 'h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04239");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", (-32));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04240");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("0.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "0", ".", "0" });
    }

    @Test
    public void test04241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04241");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("                                 D000U\\                                 ", "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 D000U\\                                 " + "'", str2, "                                 D000U\\                                 ");
    }

    @Test
    public void test04242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04242");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("655", (int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04243");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("va.lang.String;class [Ljava.lang.String;class [Ljava", '\n');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str2, "va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test04244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04244");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\r');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', 91, 0);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\\');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '0');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) '0', 332);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 332");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\r10.0\r0.0" + "'", str7, "-1.0\r10.0\r0.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0\\10.0\\0.0" + "'", str13, "-1.0\\10.0\\0.0");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1.0010.000.0" + "'", str15, "-1.0010.000.0");
    }

    @Test
    public void test04245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04245");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("13.0A1.0", "                                        A\000 \000#\0004\000A\000#                                         ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13.0A1.0" + "'", str2, "13.0A1.0");
    }

    @Test
    public void test04246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04246");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '9', (-71), (int) '\r');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -71");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1 100 1 -1 -1 0" + "'", str10, "-1 100 1 -1 -1 0");
    }

    @Test
    public void test04247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04247");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("I!");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "        ...", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test04248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04248");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "a0 0#040a0#", (java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04249");
        java.lang.CharSequence[] charSequenceArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI\\u0000", charSequenceArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04250");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 101, 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa" + "'", str3, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa");
    }

    @Test
    public void test04251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04251");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "1class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04252");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue('A');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character A is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04253");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", "32.0I1.0I100.0", "-71.0a60.0a33.0a31.0a60.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097" + "'", str3, "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097");
    }

    @Test
    public void test04254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04254");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("", '\r');
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test04255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04255");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("HI\\u0034", "\\\ufffdd\001\ufffd\ufffd\000\\u0034", "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI------" + "'", str3, "HI------");
    }

    @Test
    public void test04256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04256");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("----1.0#72.0#0.0#-13.0#101.0-----", "...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "----1.0#72.0#0.0#-13.0#101.0-----" + "'", str2, "----1.0#72.0#0.0#-13.0#101.0-----");
    }

    @Test
    public void test04257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04257");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 55);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04258");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((-17));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04259");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '\\');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\" + "'", str1, "\\");
    }

    @Test
    public void test04260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04260");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04261");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "1", (java.lang.CharSequence) "HI!", 68);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04262");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\\U0034", "HI------", "32.0\0011.0\001100.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U0034" + "'", str3, "\\U0034");
    }

    @Test
    public void test04263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04263");
        int int2 = org.apache.commons.lang3.StringUtils.compare("65533h100h1h65533h65533h0", "10");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 5 + "'", int2 == 5);
    }

    @Test
    public void test04264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04264");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test04265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04265");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("10aaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10aaaaaaaaaa" + "'", str2, "10aaaaaaaaaa");
    }

    @Test
    public void test04266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04266");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '1');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0031" + "'", str1, "\\u0031");
    }

    @Test
    public void test04267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04267");
        int int3 = org.apache.commons.lang3.StringUtils.compare("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-27) + "'", int3 == (-27));
    }

    @Test
    public void test04268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04268");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('f');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04269");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("100\n1\n1", "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D", 32);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1", "", "\n1\n1" });
    }

    @Test
    public void test04270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04270");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "                                          HI\001HI!\001                                           ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04271");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", "\001", 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissing("-1 100 1 -1 -1 00034", (java.lang.CharSequence) "16106-16106-161", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1 100 1 -1 -1 0003416106-16106-161" + "'", str6, "-1 100 1 -1 -1 0003416106-16106-161");
    }

    @Test
    public void test04272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04272");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "        ...", (java.lang.CharSequence) "-71.0\r60.0\r33.0\r31.0\r60.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04273");
        short[] shortArray4 = new short[] { (short) 100, (byte) 10, (byte) 100, (byte) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '#');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray4, '9', 86, 65);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 65");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 100, (short) 10, (short) 100, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "100\n10\n100\n0" + "'", str6, "100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "100h10h100h0" + "'", str8, "100h10h100h0");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "100#10#100#0" + "'", str10, "100#10#100#0");
    }

    @Test
    public void test04274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04274");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\r');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '0');
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test04275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04275");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04276");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl", "-1\001100\0011\001-1\001-1\0010");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl" + "'", str2, "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl");
    }

    @Test
    public void test04277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04277");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("ffff\rfff\rfffff", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ffff\rfff\rfffff" + "'", str2, "ffff\rfff\rfffff");
    }

    @Test
    public void test04278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04278");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "D000U\\ 4300u\\\000\ufffd\ufffd\001 D000U\\" + "'", str1, "D000U\\ 4300u\\\000\ufffd\ufffd\001 D000U\\");
    }

    @Test
    public void test04279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04279");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "65533100165533655330", (java.lang.CharSequence) "          141004100410           ");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.4d + "'", double2 == 0.4d);
    }

    @Test
    public void test04280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04280");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\r');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'H', (-5), 47);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04281");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '4');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
    }

    @Test
    public void test04282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04282");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "6", (java.lang.CharSequence) "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", 104);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04283");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", '6');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa6" + "'", str2, "6a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa6");
    }

    @Test
    public void test04284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04284");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", 92);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04285");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04286");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'H');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character H is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04287");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "               HI                              HI                              HI 32.0#1.0#100.", 69);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" });
    }

    @Test
    public void test04288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04288");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens(" ", " ");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\u002332.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray3);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(charSequence5);
    }

    @Test
    public void test04289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04289");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("100310310030");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100310310030" + "'", str1, "100310310030");
    }

    @Test
    public void test04290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04290");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r" + "'", str1, "65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r");
    }

    @Test
    public void test04291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04291");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a', '0');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test04292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04292");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray3);
        int int5 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0-1.9741044105433497", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test04293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04293");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("\r", (-32));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04294");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str2, "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test04295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04295");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str1, "CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test04296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04296");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh", "1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04297");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI", "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test04298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04298");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("-1\000100\0001\000-1\000-1\0000", 402);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str2, "-1\000100\0001\000-1\000-1\0000");
    }

    @Test
    public void test04299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04299");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("\r\r", "ah h#h4hah#\\u0020", 5);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r" + "'", str3, "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r");
    }

    @Test
    public void test04300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04300");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '9', (int) (short) 10, (-32));
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '3', 85, 5);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test04301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04301");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533" + "'", str1, "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
    }

    @Test
    public void test04302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04302");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("false\001false\001false", "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false\001false\001false" + "'", str2, "false\001false\001false");
    }

    @Test
    public void test04303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04303");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!", "9701040105033097");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!" + "'", str2, "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!");
    }

    @Test
    public void test04304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04304");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04305");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test04306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04306");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('f');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04307");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("-1.0\00010.0\0000.");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000." + "'", str1, "-1.0\00010.0\0000.");
    }

    @Test
    public void test04308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04308");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("!IH!IH!IH!", "                 #a\000 \000#\0004\000a\000                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!" + "'", str2, "!IH!IH!IH!");
    }

    @Test
    public void test04309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04309");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("HI HI HI 32.0#1.0#100.0", "100310310030", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-2));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HI HI HI 32.0#1.0#100.0" + "'", str4, "HI HI HI 32.0#1.0#100.0");
    }

    @Test
    public void test04310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04310");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl", "                                                    4300u                                                   0000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl" + "'", str2, "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl");
    }

    @Test
    public void test04311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04311");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\\", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\" + "'", str2, "\\");
    }

    @Test
    public void test04312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04312");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase(charSequence0, (java.lang.CharSequence) "1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04313");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("i", "32.0H1.0H100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "i" + "'", str2, "i");
    }

    @Test
    public void test04314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04314");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 295 + "'", int2 == 295);
    }

    @Test
    public void test04315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04315");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '9', 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '9' + "'", char2 == '9');
    }

    @Test
    public void test04316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04316");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test04317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04317");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "a\n \n#\n4\na\n#", (java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04318");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04319");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "-140404104-1                     \\u000d                     -140404104-1", (java.lang.CharSequence) "00h0100h10h1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04320");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("-1f1f0f10", "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1f1f0f10" + "'", str2, "-1f1f0f10");
    }

    @Test
    public void test04321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04321");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("\ufffd\ufffd\000\\u0034", "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5");
// flaky "1) test04321(org.apache.commons.lang3.StringUtilsRandoopTest8)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "..." + "'", str2, "...");
    }

    @Test
    public void test04322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04322");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097" + "'", str2, "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097");
    }

    @Test
    public void test04323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04323");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("!ih\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih\\U0034IH!I" + "'", str1, "!ih\\U0034IH!I");
    }

    @Test
    public void test04324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04324");
        java.lang.CharSequence[] charSequenceArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "0", charSequenceArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04325");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue('H');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character H is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04326");
        int int2 = org.apache.commons.lang3.StringUtils.compare("CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;", "\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 54 + "'", int2 == 54);
    }

    @Test
    public void test04327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04327");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", (-28));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04328");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('9');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04329");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("  \r                                                                                                     ", 92);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                            " + "'", str2, "                                                                                            ");
    }

    @Test
    public void test04330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04330");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("-1\r100\r1\r-1\r-1\r0", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\r100\r1\r-1\r-1\r0" + "'", str2, "-1\r100\r1\r-1\r-1\r0");
    }

    @Test
    public void test04331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04331");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("65533H100H1H65533H65533H0", "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533H100H1H65533H65533H0" + "'", str2, "65533H100H1H65533H65533H0");
    }

    @Test
    public void test04332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04332");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("aa a#a4aaa#", "\000\000\000\000\000\000\000\000\000\000", (int) '\000');
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\r", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test04333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04333");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;", (int) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;" + "'", str2, "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
    }

    @Test
    public void test04334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04334");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10 0 -1 0" + "'", str1, "10 0 -1 0");
    }

    @Test
    public void test04335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04335");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" + "'", str1, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
    }

    @Test
    public void test04336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04336");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '9', (int) (short) 10, (-32));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, ' ', 96, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 32");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test04337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04337");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "034                                                    ", (java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04338");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", '9');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04339");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", ' ');
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test04340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04340");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100." + "'", str3, "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
    }

    @Test
    public void test04341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04341");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;", (java.lang.CharSequence) "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04342");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("a#4a#", "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a#4a#" + "'", str3, "a#4a#");
    }

    @Test
    public void test04343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04343");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("32.0H1.0H100.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "32.0H1.0H100.0" + "'", str1, "32.0H1.0H100.0");
    }

    @Test
    public void test04344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04344");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "65533\000#\000#6553365533");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04345");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("        ...", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "        ..." + "'", str2, "        ...");
    }

    @Test
    public void test04346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04346");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("\\u0031", "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0031" + "'", str2, "\\u0031");
    }

    @Test
    public void test04347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04347");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("", "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04348");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "I!-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (java.lang.CharSequence) "65533H100H1H65533H655", (-59));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04349");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "68.0I-28.0I111.0I10.0", 32, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04350");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str2, "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test04351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04351");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", '\000');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissing("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence) "-1I100I1I-1I-1I0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "                                 \\U000D                                 \001\ufffd\ufffd", "\\u0034                                 \\U000D                                 " });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 " + "'", str5, "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u" + "'", str6, "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
    }

    @Test
    public void test04352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04352");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "-1.0I10.0I0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04353");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("1.0a72.0a0.0a-13.0a101.0", "!ih!ih!ih!");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "-1a100a1a-1a-1a0", (java.lang.CharSequence[]) strArray3);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0a72.0a0.0a-13.0a101.0" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + charSequence5 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", charSequence5, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test04354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04354");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", "HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!" + "'", str2, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
    }

    @Test
    public void test04355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04355");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("ahi!a", "!", "0000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ahi0000a" + "'", str3, "ahi0000a");
    }

    @Test
    public void test04356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04356");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, "\\u0034");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray5);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI\\u0034" + "'", str7, "HI\\u0034");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str8, "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test04357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04357");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-1.0610.060.0", 48);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 12 + "'", int2 == 12);
    }

    @Test
    public void test04358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04358");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", "0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
// flaky "2) test04358(org.apache.commons.lang3.StringUtilsRandoopTest8)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-------------------------------------------------------------------------------------------------" + "'", str3, "-------------------------------------------------------------------------------------------------");
    }

    @Test
    public void test04359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04359");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("false4false4false", "IH!IH!IH!!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false4false4false" + "'", str2, "false4false4false");
    }

    @Test
    public void test04360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04360");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" });
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" + "'", charSequence3, "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test04361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04361");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("1.0#72.0#0.0#-13.0#101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0#72.0#0.0#-13.0#101.0" + "'", str1, "1.0#72.0#0.0#-13.0#101.0");
    }

    @Test
    public void test04362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04362");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!" + "'", str1, "HI!");
    }

    @Test
    public void test04363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04363");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("97\n104\n105\n33\n97", "\\u0034", 91);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "97\n104\n105\n33\n97" });
    }

    @Test
    public void test04364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04364");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("1 100 1 -1 -1 0                                   ", "\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ???\\u3???????????????????????????????????????????????????HI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1?0?0?10?-????\\u3???????????????????????????????????????????????????HI");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04365");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", (java.lang.CharSequence) "\\u0021");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test04366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04366");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\r", (java.lang.CharSequence) "00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04367");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence) "          ...");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04368");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("\r-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0" + "'", str1, "-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0");
    }

    @Test
    public void test04369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04369");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "32.0 1.0 100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04370");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str1, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test04371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04371");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("-1.0910.090.0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0910.090.0" + "'", str2, "-1.0910.090.0");
    }

    @Test
    public void test04372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04372");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("HI!-141...#", "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000", "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!-141...#" + "'", str3, "HI!-141...#");
    }

    @Test
    public void test04373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04373");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", 5);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04374");
        char[] charArray4 = new char[] { ' ' };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray4);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", charArray4);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a', 39, 150);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 150");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + " " + "'", str6, " ");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + " " + "'", str11, " ");
    }

    @Test
    public void test04375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04375");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("", "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04376");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence) "i!", 96);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04377");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("10 0 -1 0", (int) (byte) 0, 55);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10 0 -1 0" + "'", str3, "10 0 -1 0");
    }

    @Test
    public void test04378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04378");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.sTRING;CLASS [lJAVA.LANG.sTRING;CLASS [lJAVA#" + "'", str1, "\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.sTRING;CLASS [lJAVA.LANG.sTRING;CLASS [lJAVA#");
    }

    @Test
    public void test04379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04379");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\nAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\n" + "'", str1, "\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\nAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\n");
    }

    @Test
    public void test04380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04380");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("100\n1\n1", (-17), 41);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "100\n1\n1" + "'", str3, "100\n1\n1");
    }

    @Test
    public void test04381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04381");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih" + "'", str1, "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih");
    }

    @Test
    public void test04382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04382");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "IH!IH!IH!!", (java.lang.CharSequence[]) strArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray9);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray9);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
    }

    @Test
    public void test04383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04383");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (-25), 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -25");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0h10.0h0.0" + "'", str7, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1.0 10.0 0.0" + "'", str9, "-1.0 10.0 0.0");
    }

    @Test
    public void test04384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04384");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", '4');
// flaky "3) test04384(org.apache.commons.lang3.StringUtilsRandoopTest8)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test04385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04385");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", 'I');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068" + "'", str2, "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068");
    }

    @Test
    public void test04386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04386");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("1.0\00010.0\0000.0", "1aI I#I4IaI1", (int) (byte) 1, 64);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "11aI I#I4IaI1" + "'", str4, "11aI I#I4IaI1");
    }

    @Test
    public void test04387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04387");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "f", (java.lang.CharSequence) "!HI4300U\\hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04388");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "h", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (-28));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04389");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5" + "'", str1, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5");
    }

    @Test
    public void test04390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04390");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('I');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04391");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("", (-21));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04392");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("\\u002332.0 1.0 100.0", "-52-110101101-1", 27);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0" + "'", str3, "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
    }

    @Test
    public void test04393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04393");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str1, "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test04394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04394");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("HI\\u0023", 5);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\\u0023" + "'", str2, "HI\\u0023");
    }

    @Test
    public void test04395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04395");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test04396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04396");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "a   # 4 a #", "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04397");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", "\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149" });
    }

    @Test
    public void test04398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04398");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", 27);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0" + "'", str2, "101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
    }

    @Test
    public void test04399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04399");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("32.0I1.0I100.0", "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000", (-9), (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 302");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04400");
        java.lang.CharSequence[] charSequenceArray2 = new java.lang.CharSequence[] { "\\U005C" };
        boolean boolean3 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r", charSequenceArray2);
        org.junit.Assert.assertNotNull(charSequenceArray2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test04401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04401");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 280 + "'", int2 == 280);
    }

    @Test
    public void test04402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04402");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55" + "'", str1, "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
    }

    @Test
    public void test04403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04403");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("I!-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", "44");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str2, "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test04404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04404");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih" + "'", str1, "!ih");
    }

    @Test
    public void test04405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04405");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", (java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", 25);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04406");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("-1.0910.090.0", (-44), 'H');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0910.090.0" + "'", str3, "-1.0910.090.0");
    }

    @Test
    public void test04407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04407");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("          49 48 49 48 48 48 48 49 5", "", "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132classa7i.ha6h.ha33.ha3i.ha6h.h");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          49 48 49 48 48 48 48 49 5" + "'", str3, "          49 48 49 48 48 48 48 49 5");
    }

    @Test
    public void test04408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04408");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", "  \r                                                                                                     ");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal octal escape sequence near index 11??-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0??           ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04409");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;", "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;" + "'", str2, "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
    }

    @Test
    public void test04410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04410");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'a' + "'", char1 == 'a');
    }

    @Test
    public void test04411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04411");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("a\r \r#\r4\ra\r#", 9);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " \r#\r4\ra\r#" + "'", str2, " \r#\r4\ra\r#");
    }

    @Test
    public void test04412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04412");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "44444444444444444444444444444444444444444444444444444444444444444", "ahi", "!", "a", "!", "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi", "!", "a", "                                                   ", "u", "0034", "                       ", "HI", "               " });
    }

    @Test
    public void test04413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04413");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', 25, (-72));
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test04414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04414");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI", (java.lang.CharSequence) "65533");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04415");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("!HI4300U\\hi!", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!hi4300u\\hi!" + "'", str2, "!hi4300u\\hi!");
    }

    @Test
    public void test04416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04416");
        java.lang.String[] strArray0 = null;
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.stripAll(strArray0);
        org.junit.Assert.assertNull(strArray1);
    }

    @Test
    public void test04417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04417");
        java.lang.CharSequence[] charSequenceArray0 = null;
        java.lang.CharSequence charSequence1 = org.apache.commons.lang3.StringUtils.firstNonBlank(charSequenceArray0);
        org.junit.Assert.assertNull(charSequence1);
    }

    @Test
    public void test04418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04418");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("\\u002332.0\r1.0\r100.0", 25);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u002332.0\r1.0\r100.0     " + "'", str2, "\\u002332.0\r1.0\r100.0     ");
    }

    @Test
    public void test04419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04419");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test04420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04420");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("-1\0010\0010\00110\001-1");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '-' + "'", char1 == '-');
    }

    @Test
    public void test04421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04421");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test04422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04422");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "HI4", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04423");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '0', 'f');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '0' + "'", char2 == '0');
    }

    @Test
    public void test04424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04424");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((int) '\n');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04425");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("65533I100I1I65533I65533I065533H100H1H65533H65533H0", "-------------------------------------------------------------------------------------------------", 86);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533I100I1I65533I65533I065533H100H1H65533H65533H0" + "'", str3, "65533I100I1I65533I65533I065533H100H1H65533H65533H0");
    }

    @Test
    public void test04426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04426");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "0001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04427");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str1, "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
    }

    @Test
    public void test04428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04428");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04429");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "-1h0h0h10h-1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a" + "'", str3, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a");
    }

    @Test
    public void test04430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04430");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'H');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'h');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test04431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04431");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("6553331003136553336553330", "HI!\000hi!\000\000\000\000HI!", 30);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "1class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;1", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "6553331003136553336553330" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test04432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04432");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", "hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", "10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111" + "'", str3, "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111");
    }

    @Test
    public void test04433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04433");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "HI!\000hi!\000\000\000\000HI!", (java.lang.CharSequence) "\ufffd\ufffd\000\\u0034");
// flaky "4) test04433(org.apache.commons.lang3.StringUtilsRandoopTest8)":         org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test04434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04434");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h4hi!4h", "#HI!-141...#", (int) '\\');
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "10\\-1\\52\\1\\32");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "h", "hi", "", "h" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "h", "hi", "", "h" });
    }

    @Test
    public void test04435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04435");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", "-52-110101101-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04436");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("65533h100h1h65533h65533h0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '6' + "'", char1 == '6');
    }

    @Test
    public void test04437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04437");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "U002332.0\r1.0\r100.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04438");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04439");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("100#10#100#0", "hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", (-39));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04440");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.", 'f');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f" + "'", str2, "fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f");
    }

    @Test
    public void test04441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04441");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", '3');
        org.junit.Assert.assertNotNull(strArray2);
    }

    @Test
    public void test04442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04442");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "1.0a72.0a0.0a-13.0a101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04443");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "1010000", (java.lang.CharSequence) " -\000-#-\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04444");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("3", (-47));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04445");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'I');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character I is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04446");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04447");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\nAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\n", "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 149??class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;??                                                                                                                                                     ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04448");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray8, '\000');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray8, 'a');
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "A", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str11, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "aa a#a4aaa#" + "'", str13, "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test04449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04449");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex(25);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04450");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('6');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04451");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("----------------------HIHIHIHIHIHIHIHIHIHI", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "----------------------HIHIHIHIHIHIHIHIHIHI" + "'", str2, "----------------------HIHIHIHIHIHIHIHIHIHI");
    }

    @Test
    public void test04452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04452");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0h10.0h0.0" + "'", str7, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1.0\n10.0\n0.0" + "'", str9, "-1.0\n10.0\n0.0");
    }

    @Test
    public void test04453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04453");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", '1');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str2, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test04454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04454");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'f', '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'f' + "'", char2 == 'f');
    }

    @Test
    public void test04455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04455");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-1.0h10.0h0.0", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04456");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("-1f100f1f-1f-1f0", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1f100f1f-1f-1f0" + "'", str2, "-1f100f1f-1f-1f0");
    }

    @Test
    public void test04457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04457");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('!');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0021" + "'", str1, "\\u0021");
    }

    @Test
    public void test04458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04458");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", "-1.0\00010.0\0000.0", "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str3, "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test04459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04459");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", "ah4hi!4ha", "-1#100#1#-1#-1#0");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04460");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497", "100-105201032");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str3, "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test04461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04461");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "aaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04462");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("-1!100!100!10");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, "\\u0023", 100, 0);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04463");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "1h10h-1h10h-1h1", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04464");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\n\n\n\n\n\n\n\n\n\n", '!');
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\n\n\n\n\n\n\n\n\n\n" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test04465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04465");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '!');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!" + "'", str1, "!");
    }

    @Test
    public void test04466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04466");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("-140404104-1                     \\u000d                     -140...", (-1));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-140404104-1                     \\u000d                     -140..." + "'", str2, "-140404104-1                     \\u000d                     -140...");
    }

    @Test
    public void test04467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04467");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, '6', 24, 0);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, '\r');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str3, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149" + "'", str9, "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49" + "'", str11, "57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49");
    }

    @Test
    public void test04468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04468");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "0000000000000000000000000000000000000000000000000000000000000000000000000000000", (java.lang.CharSequence) "\\u0023", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04469");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("141004100410", "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "141004100410" + "'", str2, "141004100410");
    }

    @Test
    public void test04470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04470");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "1", (java.lang.CharSequence) "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04471");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000', 87, (-25));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '#', (int) (short) 0, 99);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 99");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test04472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04472");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("i!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "i!" + "'", str1, "i!");
    }

    @Test
    public void test04473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04473");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\\u0061AAAAAAAAAA\\u0061", "1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 43 + "'", int2 == 43);
    }

    @Test
    public void test04474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04474");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (int) '!');
// flaky "5) test04474(org.apache.commons.lang3.StringUtilsRandoopTest8)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 85 + "'", int2 == 85);
    }

    @Test
    public void test04475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04475");
        java.lang.CharSequence[] charSequenceArray8 = new java.lang.CharSequence[] { "\\u0023", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "HI\\u0034" };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", charSequenceArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "                                                   u0034                       HI               ", charSequenceArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) charSequenceArray8, '6');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\\u0023", (java.lang.CharSequence) "-1h0h0h10h-1", charSequenceArray8);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.joinWith("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", (java.lang.Object[]) charSequenceArray8);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034" + "'", str12, "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\\u0023" + "'", str13, "\\u0023");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034" + "'", str14, "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034");
    }

    @Test
    public void test04476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04476");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("100h10h100h0", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100h10h100h0" + "'", str2, "100h10h100h0");
    }

    @Test
    public void test04477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04477");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", (java.lang.CharSequence) "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04478");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "101000019741044105433497");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04479");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("\\u0048", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0048" + "'", str2, "\\u0048");
    }

    @Test
    public void test04480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04480");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020" + "'", str2, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020");
    }

    @Test
    public void test04481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04481");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("\r-1.0\\10.0\\0.0\r", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r-1.0\\10.0\\0.0\r" + "'", str2, "\r-1.0\\10.0\\0.0\r");
    }

    @Test
    public void test04482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04482");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("65533\r65533\r4\r4\r65533\r", "");
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533\r65533\r4\r4\r65533\r" });
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "65533\r65533\r4\r4\r65533\r" + "'", charSequence3, "65533\r65533\r4\r4\r65533\r");
    }

    @Test
    public void test04483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04483");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("01001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "01001" + "'", str1, "01001");
    }

    @Test
    public void test04484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04484");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("100\n1\n1", 2);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100\n1\n1100\n1\n1" + "'", str2, "100\n1\n1100\n1\n1");
    }

    @Test
    public void test04485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04485");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!" + "'", str1, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
    }

    @Test
    public void test04486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04486");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray10);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray10, "", (int) '\001', 42);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str13, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str14, "\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!HI!" + "'", str18, "hi!HI!");
    }

    @Test
    public void test04487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04487");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '0' + "'", char1 == '0');
    }

    @Test
    public void test04488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04488");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "65533h100h1h65533h65533h0", (java.lang.CharSequence) "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04489");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "#-1\001100\0011\001-1\001-1\0010#", (java.lang.CharSequence) "333333333333333333333-1\0010\0010\00110\001-");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04490");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("i!", "6553331003136553336553330", (-22));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "i!" });
    }

    @Test
    public void test04491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04491");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("9701040105033097");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9701040105033097" + "'", str1, "9701040105033097");
    }

    @Test
    public void test04492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04492");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(295);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04493");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("105033097  9701040", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 105033097  9701040 " + "'", str2, " 105033097  9701040 ");
    }

    @Test
    public void test04494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04494");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '!', 101, 104);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 104");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test04495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04495");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "               HI               ", (java.lang.CharSequence) "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04496");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "IH!IH!IH!!", (java.lang.CharSequence[]) strArray12);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, "-141004100410");
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", (java.lang.CharSequence[]) strArray12);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.appendIfMissing("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence) "CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str16, "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str18, "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test04497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04497");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", '0');
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.stripAll(strArray5);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, "                                 D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (int) '4', 111);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissing("          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", "23" });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", "23" });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           " + "'", str12, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ");
    }

    @Test
    public void test04498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04498");
        java.lang.CharSequence[] charSequenceArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllBlank(charSequenceArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04499");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str1, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest8.test04500");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("\\u0000                                                   u0034                                                    ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str2, "\\u0000                                                   u0034                                                    ");
    }
}
