package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest13 {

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
    public void test06501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06501");
        java.lang.CharSequence[] charSequenceArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "1111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111", charSequenceArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06502");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "3A-1-100-100-1A3");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06503");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "1#.#0#\000#10#.#0#\000#0#.#0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06504");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, ' ', (int) (byte) 100, (-52));
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, '\n', 144, (int) '0');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 48");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533I100I1I65533I65533I0" + "'", str7, "65533I100I1I65533I65533I0");
    }

    @Test
    public void test06505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06505");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("00h0100h10h1", 'A');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A00h0100h10h1A" + "'", str2, "A00h0100h10h1A");
    }

    @Test
    public void test06506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06506");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", 132);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str2, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test06507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06507");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("97!104!105!33!97", 64);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97!104!105!33!97" + "'", str2, "97!104!105!33!97");
    }

    @Test
    public void test06508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06508");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0034ih!i" + "'", str1, "\\u0034ih!i");
    }

    @Test
    public void test06509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06509");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('3');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0033" + "'", str1, "\\u0033");
    }

    @Test
    public void test06510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06510");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("68.0!-28.0!111.0!10.0", "HI\\u0000", (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "68HI\\u0000" + "'", str3, "68HI\\u0000");
    }

    @Test
    public void test06511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06511");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("HI\001HIH\001\\u0020", "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06512");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray23 = org.apache.commons.lang3.StringUtils.stripAll(strArray22);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray13, strArray22);
        int int25 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray22);
        int int26 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", (java.lang.CharSequence[]) strArray22);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!" + "'", str16, "HI!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!\000\000\000\000HI!" + "'", str20, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str24, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
    }

    @Test
    public void test06513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06513");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5", (java.lang.CharSequence) "9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475", 150);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06514");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", 'A');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI" });
    }

    @Test
    public void test06515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06515");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\U005C", "false1fals", 56);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U005C" });
    }

    @Test
    public void test06516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06516");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\0010034", (java.lang.CharSequence) "#HI!-141...#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06517");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("10909-190");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10909-190" + "'", str1, "10909-190");
    }

    @Test
    public void test06518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06518");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "5");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06519");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D" + "'", str1, "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D");
    }

    @Test
    public void test06520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06520");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("1.0#72.0#0.", "3100\n10\n100\n03");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3100\n10\n100\n031.0#72.0#0.3100\n10\n100\n03" + "'", str2, "3100\n10\n100\n031.0#72.0#0.3100\n10\n100\n03");
    }

    @Test
    public void test06521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06521");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("32.0a1.0a100.0", "\000\000\000\000\000\000\000\000\000\000", 111);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "32.0a1.0a100.0" + "'", str3, "32.0a1.0a100.0");
    }

    @Test
    public void test06522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06522");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06523");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("4----11010000", 98);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4----11010000" + "'", str2, "4----11010000");
    }

    @Test
    public void test06524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06524");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "d000u\\                                 iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii65533\r100\r1\r65533\r65533\r0iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii" + "'", str1, "d000u\\                                 iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii65533\r100\r1\r65533\r65533\r0iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii");
    }

    @Test
    public void test06525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06525");
        java.lang.CharSequence charSequence4 = null;
        java.lang.CharSequence charSequence5 = null;
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsAny(charSequence5, (java.lang.CharSequence[]) strArray9);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("-140404104-1                     \\u000d                     -140404104-1", charSequence4, (java.lang.CharSequence[]) strArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "100\n1\n1", (java.lang.CharSequence[]) strArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissing("", (java.lang.CharSequence) "-1.0 10.0 0.0", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str11, "-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0 10.0 0.0" + "'", str13, "-1.0 10.0 0.0");
    }

    @Test
    public void test06526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06526");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("999999999999999999999999999999914040410491999999999999999999999999999999034999999999999999999999999999999914040410491999999999999999999999999999999", "aI I#I4IaI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06527");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("", 56);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06528");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06529");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("HI!5hi!5555HI!", '#', 'c');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!5hi!5555HI!" + "'", str3, "HI!5hi!5555HI!");
    }

    @Test
    public void test06530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06530");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\\u0000                                                   u0034                                                    ", "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan", "101-115211132");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str3, "\\u0000                                                   u0034                                                    ");
    }

    @Test
    public void test06531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06531");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '\\', '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\\' + "'", char2 == '\\');
    }

    @Test
    public void test06532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06532");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("-1\n1\n0\n10", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava", "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1\n1\n0\n10" + "'", str3, "-1\n1\n0\n10");
    }

    @Test
    public void test06533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06533");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475" + "'", str1, "9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475");
    }

    @Test
    public void test06534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06534");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410", (-55));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410" + "'", str2, "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410");
    }

    @Test
    public void test06535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06535");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("...", "-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "..." + "'", str2, "...");
    }

    @Test
    public void test06536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06536");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("", "-1!100!100!10", 25);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
    }

    @Test
    public void test06537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06537");
        int int2 = org.apache.commons.lang3.CharUtils.compare('I', 'h');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-31) + "'", int2 == (-31));
    }

    @Test
    public void test06538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06538");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', (-49), (int) '\\');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -49");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test06539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06539");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", "HI\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI" + "'", str2, "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
    }

    @Test
    public void test06540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06540");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", (java.lang.CharSequence) "false1false1false");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06541");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("aaaaaaaaaaaaaaaaaaaaaaa1.0 72.0 0.0 -13.0 101.0aaaaaaaaaaaaaaaaaaaaaaa", "-1 100 1 -1 -1 0                                   ", "!HI4300U\\hi!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test06542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06542");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", "\\u0039");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06543");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str2, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test06544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06544");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001", (java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06545");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "AH H#H4HAH#\\U0020");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test06546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06546");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("HI!\000hi!\000\000\000\000HI!", "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", 25);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\000hi!\000\000\000\000HI!" + "'", str3, "HI!\000hi!\000\000\000\000HI!");
    }

    @Test
    public void test06547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06547");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\000', 301);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 301 + "'", int2 == 301);
    }

    @Test
    public void test06548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06548");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str2, "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test06549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06549");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06550");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "aI I#I4IaI", "AAAAAAAAAA");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06551");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" });
    }

    @Test
    public void test06552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06552");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("\\u0000fu0034", "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452", "HI!-141...#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0000fu0034" + "'", str3, "\\u0000fu0034");
    }

    @Test
    public void test06553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06553");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('c');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06554");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410", 389);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00..." + "'", str2, "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00...");
    }

    @Test
    public void test06555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06555");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0" + "'", str1, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0");
    }

    @Test
    public void test06556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06556");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "32.0H1.0H100.0", (java.lang.CharSequence) "a", 64);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06557");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "\\u0061");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str2, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test06558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06558");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue('\001');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character ? is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06559");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06560");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test06561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06561");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test06562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06562");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06563");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("a!300U\\hi!", (-45));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a!300U\\hi!" + "'", str2, "a!300U\\hi!");
    }

    @Test
    public void test06564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06564");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("\\u002332.0 1.0 100.0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u002332.0 1.0 100.0" + "'", str2, "\\u002332.0 1.0 100.0");
    }

    @Test
    public void test06565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06565");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("-71.0a60.0a33.0a31.0a60.0", 132);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                           -71.0a60.0a33.0a31.0a60.0" + "'", str2, "                                                                                                           -71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test06566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06566");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray10 = new char[] { ' ' };
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray10);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray10);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) (byte) 10, charArray10);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih", charArray10);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", charArray10);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "a #4a#", charArray10);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "                                                                                         AA A#A4AAA#", charArray10);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsNone(charSequence0, charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + " " + "'", str12, " ");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test06567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06567");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("AHI!AAHI!AAHI!AAHI!AAH...");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!aahi!aahi!aahi!aah..." + "'", str1, "ahi!aahi!aahi!aahi!aah...");
    }

    @Test
    public void test06568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06568");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("-1#100#1#-1#-1#0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1#100#1#-1#-1#0" + "'", str1, "-1#100#1#-1#-1#0");
    }

    @Test
    public void test06569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06569");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray9);
        int int11 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray9);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence[]) strArray9);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "65533\r4\r4\r65533\r65533", (java.lang.CharSequence[]) strArray9);
        java.lang.CharSequence charSequence14 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray9);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-141004100410" + "'", str10, "-141004100410");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + charSequence14 + "' != '" + "!" + "'", charSequence14, "!");
// flaky "1) test06569(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000\ufffdd\001\ufffd\ufffd\000" + "'", str15, "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test06570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06570");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1\001100\0011\001-1\001-1\0010", (int) '\\', charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test06571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06571");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", (-44));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06572");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("HI", (int) '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06573");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "65533HaH100HaH1HaH65533HaH65533HaH0");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test06574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06574");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\U0023", (java.lang.CharSequence) "class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06575");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-1-100-100-1", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06576");
        int int2 = org.apache.commons.lang3.StringUtils.compare("-1a0a0a10a-1", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 12 + "'", int2 == 12);
    }

    @Test
    public void test06577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06577");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("65533I100I1I65533I65533I0", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06578");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!aahi!aahi!aahi!aah...                                                   u0034                       hi" + "'", str2, "ahi!aahi!aahi!aahi!aah...                                                   u0034                       hi");
    }

    @Test
    public void test06579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06579");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("97!104!105!33!97", "---...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97!104!105!33!97" + "'", str2, "97!104!105!33!97");
    }

    @Test
    public void test06580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06580");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", (java.lang.CharSequence) "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06581");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", "                                       \001\ufffd\ufffd\000\\u003");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06582");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("          ...", "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r", "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          ..." + "'", str3, "          ...");
    }

    @Test
    public void test06583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06583");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray8);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray8);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "ffff\rfff\rfffff", (java.lang.CharSequence[]) strArray8);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissing("", (java.lang.CharSequence) "!ah h#h4hah#", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-141004100410" + "'", str9, "-141004100410");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "!" + "'", str10, "!");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!ah h#h4hah#" + "'", str13, "!ah h#h4hah#");
    }

    @Test
    public void test06584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06584");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("   \0010034\001    ", '\n');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "   \0010034\001    " });
    }

    @Test
    public void test06585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06585");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "A-1-100-100-1A", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06586");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) " \000#", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06587");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("aa a#a4aaa#", "\000\000\000\000\000\000\000\000\000\000", (int) '\000');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "aa a#a4aaa#" });
    }

    @Test
    public void test06588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06588");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("HI\\u0034", "-140404104-1", (-44));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "13.0I101.0-1.0I72.0I0.0I", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI\\u", "3" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test06589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06589");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('i');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06590");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('-', 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06591");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\000...", "HI\001HIH\001\\u0020");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-51) + "'", int2 == (-51));
    }

    @Test
    public void test06592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06592");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020" + "'", str1, "a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020");
    }

    @Test
    public void test06593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06593");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("-1 100 1 -1 -1 0", "1 100 1 -1 -1 0003416106-16106-161-");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1 100 1 -1 -1 0" + "'", str2, "-1 100 1 -1 -1 0");
    }

    @Test
    public void test06594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06594");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031", '0');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31");
    }

    @Test
    public void test06595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06595");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("65533\r \000#\n\r \000#\n\r65533\r65533\r", '0', '5');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r \000#\n\r \000#\n\r65533\r65533\r" + "'", str3, "65533\r \000#\n\r \000#\n\r65533\r65533\r");
    }

    @Test
    public void test06596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06596");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("32.0h1.0h100.0", "1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + ".0h100.0" + "'", str2, ".0h100.0");
    }

    @Test
    public void test06597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06597");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("          49 48 49 48 48 48 48 49 5", "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          49 48 49 48 48 48 48 49 5" + "'", str3, "          49 48 49 48 48 48 48 49 5");
    }

    @Test
    public void test06598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06598");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "0 1.0 100.00132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06599");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("\ufffd\ufffd\000\\u0034", "          ...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u0034" + "'", str2, "\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test06600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06600");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("65533\r100\r1\r65533\r65533\r0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence[]) strArray6);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence1, (java.lang.CharSequence[]) strArray6);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray6);
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\!", "aa a#a4aaa#");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("0034", strArray9, strArray12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 3 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "65533\r", "\r", "\r65533\r65533\r" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str7, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "65533", "", "65533\r65533" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "\\!" });
    }

    @Test
    public void test06601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06601");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0", (java.lang.CharSequence) "                     \\u000d                     ", (-25));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06602");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\\u0000fu0034", "a #4a#HIa #4a#", "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0000fu0034" + "'", str3, "\\u0000fu0034");
    }

    @Test
    public void test06603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06603");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", (java.lang.CharSequence) "65533#100#1#65533#65533#0", (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06604");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray5);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a#4a#", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.split("\001\001\001\001\001\001\001\001\001\001", "HI!");
        java.lang.CharSequence charSequence13 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray12);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray12);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "4", (java.lang.CharSequence[]) strArray12);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("1.0h72.0h0.0h-13.0h101.0", strArray5, strArray12);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str6, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI!" + "'", str7, "HI!");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001" });
        org.junit.Assert.assertEquals("'" + charSequence13 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", charSequence13, "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "1.0h72.0h0.0h-13.0h101.0" + "'", str16, "1.0h72.0h0.0h-13.0h101.0");
    }

    @Test
    public void test06605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06605");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("532.0a1.0a100.05");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "532.0a1.0a100.05" + "'", str1, "532.0a1.0a100.05");
    }

    @Test
    public void test06606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06606");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("H45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48H");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "H84a23a94a54a23a94a54a23a94a23a84a84a94a23a94a54H" + "'", str1, "H84a23a94a54a23a94a54a23a94a23a84a84a94a23a94a54H");
    }

    @Test
    public void test06607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06607");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa", "f");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa" + "'", str2, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa");
    }

    @Test
    public void test06608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06608");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023", "                       \001\ufffd\ufffd\000\\u0034                        ", 111);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023" });
    }

    @Test
    public void test06609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06609");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("\\U0034", "4-----0.101#0.31-#0.0#0.27#0.1----4", (-49), (-17));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "4-----0.101#0.31-#0.0#0.27#0.1----4\\U0034" + "'", str4, "4-----0.101#0.31-#0.0#0.27#0.1----4\\U0034");
    }

    @Test
    public void test06610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06610");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", "I");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test06611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06611");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06612");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r", "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", "\\U003");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r" + "'", str3, "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r");
    }

    @Test
    public void test06613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06613");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("a!300U\\hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a!300U\\hi!" + "'", str1, "a!300U\\hi!");
    }

    @Test
    public void test06614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06614");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.sTRING;CLASS [lJAVA.LANG.sTRING;CLASS [lJAVA#", (-49), (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06615");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "1003131", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test06616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06616");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("a#4a#a#4a#a#4a#", "U002332.0\r1.0\r100.", 92, 91);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "a#4a#a#4a#a#4a#" + "'", str4, "a#4a#a#4a#a#4a#");
    }

    @Test
    public void test06617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06617");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06618");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06619");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "65533\r65533\r4\r4\r65533\r", 101);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06620");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06621");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray8, '\000');
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\\U003", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str11, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test06622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06622");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("ihaaaaaaa...");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ihaaaaaaa..." + "'", str1, "ihaaaaaaa...");
    }

    @Test
    public void test06623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06623");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, '4');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0410.040.0" + "'", str11, "-1.0410.040.0");
    }

    @Test
    public void test06624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06624");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("AAAAAAAAAA", (-4));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06625");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("a3 3#343a3#", "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", "65533\000#\000#6553365533");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal Unicode escape sequence near index 11??\\u0023?\\u00?4?d????\\u00?4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00?4?d????\\u00?4?!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH?\\u00?4?d????\\u00?4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00?4?d????\\u00?4?HI\\u0034??           ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06626");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4", "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4" + "'", str2, "\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4");
    }

    @Test
    public void test06627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06627");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("1.0 72.0 0.0 -13.0 101.0", (int) '9', "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0 72.0 0.0 -13.0 101.0                                 " + "'", str3, "1.0 72.0 0.0 -13.0 101.0                                 ");
    }

    @Test
    public void test06628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06628");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("aaaaaaaaaa", (-11), 51);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaa" + "'", str3, "aaaaaaaaaa");
    }

    @Test
    public void test06629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06629");
        java.lang.CharSequence charSequence2 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAny(charSequence2, (java.lang.CharSequence[]) strArray6);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6, '0', 61, (-18));
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissing("141004100410                                                   u0034                                                    141004100410", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray6);
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!");
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "141004100410                                                   u0034                                                    141004100410" + "'", str12, "141004100410                                                   u0034                                                    141004100410");
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
    }

    @Test
    public void test06630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06630");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06631");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'H');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "10H-1H52H1H32" + "'", str15, "10H-1H52H1H32");
    }

    @Test
    public void test06632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06632");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("hhhhhhhh", 39, '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hhhhhhhh\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "hhhhhhhh\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06633");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str1, "CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test06634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06634");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00314" + "'", str1, "4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00314");
    }

    @Test
    public void test06635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06635");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "a#4a#a#4a#a#4a#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06636");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI!ahi!aaaaHI!", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06637");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06638");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("                                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                   " + "'", str1, "                                                   ");
    }

    @Test
    public void test06639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06639");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\A-1-100-100-1A", (java.lang.CharSequence) "h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06640");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(32);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06641");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("HI!\\hi!\\\\\\\\HI!");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI!\\hi!\\\\\\\\HI!" });
    }

    @Test
    public void test06642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06642");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA", "                                          hi\001hi!\001                                           ");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message:                                           hi?hi!?                                           ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06643");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", '#');
        java.lang.Class<?> wildcardClass3 = strArray2.getClass();
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" });
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test06644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06644");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'a', (int) '0', (-9));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '1', (int) '3', (-12));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'h', (int) '\r', 238);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 238");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test06645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06645");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "\\u0001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06646");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("\\U0023", "65533\r100\r1\r65533\r65533\r0\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r100\r1\r65533\r65533\r0\\u0034" + "'", str2, "65533\r100\r1\r65533\r65533\r0\\u0034");
    }

    @Test
    public void test06647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06647");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "#4979741044105433#", (java.lang.CharSequence) "A");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06648");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!\nhi!\n\n\n\nhi!" + "'", str1, "hi!\nhi!\n\n\n\nhi!");
    }

    @Test
    public void test06649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06649");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", "4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str2, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test06650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06650");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48", '3');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48" + "'", str2, "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48");
    }

    @Test
    public void test06651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06651");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("a \000#\na");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a \000# a" + "'", str1, "a \000# a");
    }

    @Test
    public void test06652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06652");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI", "65533H100H1H65533H655", "");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test06653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06653");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("3ava3                                                                                                          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3ava3" + "'", str1, "3ava3");
    }

    @Test
    public void test06654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06654");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", 48, "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    " + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ");
    }

    @Test
    public void test06655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06655");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase(charSequence0, (java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\000...");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06656");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("                                                   U0034                                                    ", "", "1", (-13));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "                                                   U0034                                                    " + "'", str4, "                                                   U0034                                                    ");
    }

    @Test
    public void test06657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06657");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\A-1-100-100-1A", (java.lang.CharSequence) "1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06658");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("111111111111111111111111111111111111111111111", "1111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-55) + "'", int2 == (-55));
    }

    @Test
    public void test06659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06659");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533", "\\u0048", "65533H100H1H65533H65533H0");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test06660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06660");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("00000340000000034000000003400000000340000000034000", "11aI I#I4IaI1", "655", 266);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "00000340000000034000000003400000000340000000034000" + "'", str4, "00000340000000034000000003400000000340000000034000");
    }

    @Test
    public void test06661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06661");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f", 59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f" + "'", str2, "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f");
    }

    @Test
    public void test06662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06662");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("LANG.STRING;CLASS [LJAVA.LANG.STRING;", 16);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str2, "LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test06663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06663");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f", false);
// flaky "2) test06663(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertTrue("'" + int3 + "' != '" + 15 + "'", int3 == 15);
    }

    @Test
    public void test06664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06664");
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, "\\u0034");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.prependIfMissing("\n", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray7);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "ah h#h4hah#");
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("4----1.0#72.0#0.0#-13.0#101.0-----4", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence[]) strArray13);
        java.lang.CharSequence charSequence15 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HI\\u0034" + "'", str9, "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "\n" + "'", str11, "\n");
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "4----1.0#72.0#0.0#-13.0#101.0-----4" + "'", str14, "4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertEquals("'" + charSequence15 + "' != '" + "HI" + "'", charSequence15, "HI");
    }

    @Test
    public void test06665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06665");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("0000000000000000000000000000000000000000000000000000000000000000000000000000000", 'a');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "0000000000000000000000000000000000000000000000000000000000000000000000000000000" });
    }

    @Test
    public void test06666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06666");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'f', '-');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'f' + "'", char2 == 'f');
    }

    @Test
    public void test06667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06667");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("HI!-141...\\u0000", "-141004100410");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06668");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "-1a100a1a-1a-1a0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06669");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000', 87, (-25));
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test06670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06670");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", 10, (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06671");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("hi!\000\000\000\000HI!", "65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553", "\\U005C");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 103??65533?4?4?65533?65533?65533?4?4?655class [Ljava.lang.String;class [I65533?4?4?65533?65533?65533?4?4?6553??                                                                                                       ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06672");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("HI4", (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06673");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("a\000 \000#\0004\000a\000#", "1004141");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 48 + "'", int2 == 48);
    }

    @Test
    public void test06674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06674");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("97-104-105-33-97", (-8), 24);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "97-104-105-33-97" + "'", str3, "97-104-105-33-97");
    }

    @Test
    public void test06675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06675");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!" + "'", str1, "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!");
    }

    @Test
    public void test06676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06676");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 111);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004           " + "'", str2, "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004           ");
    }

    @Test
    public void test06677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06677");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("", 306, 132);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06678");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'c', 33);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 33 + "'", int2 == 33);
    }

    @Test
    public void test06679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06679");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\\u0048", (java.lang.CharSequence) "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06680");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test06681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06681");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("A00h0100h10h1A", "0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A00h0100h10h1A" + "'", str2, "A00h0100h10h1A");
    }

    @Test
    public void test06682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06682");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("-52-110101101-1", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06683");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-70));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06684");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06685");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("65533#100#1#65533#65533#0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533#100#1#65533#65533#0" + "'", str1, "65533#100#1#65533#65533#0");
    }

    @Test
    public void test06686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06686");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("-1H100H1H-1H-1H0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1H100H1H-1H-1H0" + "'", str1, "-1H100H1H-1H-1H0");
    }

    @Test
    public void test06687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06687");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "f.001#0.1#0.23 IH IH IH 0.001#0.1#0.23 IH IH IHf" + "'", str1, "f.001#0.1#0.23 IH IH IH 0.001#0.1#0.23 IH IH IHf");
    }

    @Test
    public void test06688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06688");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("4979741044105433", 50);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4979741044105433" + "'", str2, "4979741044105433");
    }

    @Test
    public void test06689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06689");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r", 280);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa" + "'", str2, "aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa");
    }

    @Test
    public void test06690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06690");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "55u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u" + "'", str2, "55u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u");
    }

    @Test
    public void test06691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06691");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("1 100 1 -1 -1 0003416106-16106-161-");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1 100 1 -1 -1 0003416106-16106-161" + "'", str1, "1 100 1 -1 -1 0003416106-16106-161");
    }

    @Test
    public void test06692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06692");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "a\n \n#\n4\na\n#", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test06693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06693");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "-71.0\r60.0\r33.0\r31.0\r60.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06694");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "-15100515-15-150", (java.lang.CharSequence) "HI!#hi!####HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06695");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '9');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\000', 7, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test06696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06696");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "HI\001HIH\001\\u0020", 2, (int) '-');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "117I48I48I51I52I65533I100I1I6553HI\001HIH\001\\u0020" + "'", str4, "117I48I48I51I52I65533I100I1I6553HI\001HIH\001\\u0020");
    }

    @Test
    public void test06697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06697");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;", " \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str2, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test06698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06698");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "a1 100 1 -1 -1 0                                   a", (java.lang.CharSequence) "65533\000#\000#6553365533");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06699");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissing("\\U002332.0\r1.0\r100.0", (java.lang.CharSequence) "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.split("65533H100H1H65533H65533H0", "                                                   \r                                                    -140404104-1", 325);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("                                       \\u0034", strArray4, strArray10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 103 vs 3");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\\U002332.0\r1.0\r100.0" + "'", str6, "\\U002332.0\r1.0\r100.0");
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "65533H", "H", "H65533H65533H" });
    }

    @Test
    public void test06700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06700");
        char[] charArray8 = new char[] { ' ' };
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(charArray8, 'a');
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray8);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray8);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) (byte) 10, charArray8);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih", charArray8);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", charArray8);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", charArray8);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(charArray8, ' ');
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + " " + "'", str10, " ");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 9 + "'", int16 == 9);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + " " + "'", str18, " ");
    }

    @Test
    public void test06701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06701");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\\U002332.0\r1.0\r100.01.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u002332.0\r1.0\r100.01.0\00010.0\0000.0" + "'", str1, "\\u002332.0\r1.0\r100.01.0\00010.0\0000.0");
    }

    @Test
    public void test06702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06702");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\\u0031", 'I');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0031" + "'", str2, "\\u0031");
    }

    @Test
    public void test06703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06703");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("      ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test06704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06704");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "97\\ \\104\\ \\105\\ \\33\\ \\97", (java.lang.CharSequence) "41004");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 21 + "'", int2 == 21);
    }

    @Test
    public void test06705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06705");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence) "                                                   U0034                                                    ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06706");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "                 #a\000 \000#\0004\000a\000                 ", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-32) + "'", int3 == (-32));
    }

    @Test
    public void test06707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06707");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06708");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("", "-1\001100\0011\001-1\001-1\0010");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06709");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("97\000104\000105\00033\00097", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97\000104\000105\00033\00097" + "'", str2, "97\000104\000105\00033\00097");
    }

    @Test
    public void test06710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06710");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\001');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\r', 64, 43);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 43");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1\001100\0011\001-1\001-1\0010" + "'", str14, "-1\001100\0011\001-1\001-1\0010");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "-1a100a1a-1a-1a0" + "'", str16, "-1a100a1a-1a-1a0");
    }

    @Test
    public void test06711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06711");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06712");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("\\U002332.0\r1.0\r100.01.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U002332.0\r1.0\r100.01.0\00010.0\0000.0" + "'", str1, "\\U002332.0\r1.0\r100.01.0\00010.0\0000.0");
    }

    @Test
    public void test06713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06713");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("false1fals", "false1fals");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
    }

    @Test
    public void test06714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06714");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!" + "'", str2, "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!");
    }

    @Test
    public void test06715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06715");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#", "", "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#" + "'", str3, "#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#");
    }

    @Test
    public void test06716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06716");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", "h92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068h", 42);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" });
    }

    @Test
    public void test06717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06717");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", "\ufffd\ufffd\000\\u0034", 295);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test06718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06718");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", "ihaaaaaaa...", "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test06719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06719");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("A\\ \\#\\4\\A\\#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "A\\ \\#\\4\\A\\#" + "'", str1, "A\\ \\#\\4\\A\\#");
    }

    @Test
    public void test06720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06720");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test06721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06721");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06722");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r..." + "'", str1, "...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...");
    }

    @Test
    public void test06723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06723");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("hI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!", 61);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06724");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;", (int) 'i', '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
    }

    @Test
    public void test06725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06725");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("h4hi!4h");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "h4hi!4h" + "'", str1, "h4hi!4h");
    }

    @Test
    public void test06726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06726");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan", 60);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06727");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("100\0011\0011", "aa a#a4aaa#", 72);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "h", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "100\0011\0011" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test06728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06728");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("141004100410                                                   u0034                                                    141004100410");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "141004100410", "                                                   ", "u", "0034", "                                                    ", "141004100410" });
    }

    @Test
    public void test06729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06729");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (int) ' ', 204);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 216 + "'", int3 == 216);
    }

    @Test
    public void test06730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06730");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449", 2);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449" + "'", str2, "45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449");
    }

    @Test
    public void test06731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06731");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("\r-1\001100\0011\001-1\001-1\0010\r", "\\U0031");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r-1\001100\0011\001-1\001-1\0010\r" + "'", str2, "\r-1\001100\0011\001-1\001-1\0010\r");
    }

    @Test
    public void test06732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06732");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IH!IH!IH!!i!");
        java.lang.String[] strArray3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!", strArray2, strArray3);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "IH!IH!IH!!i!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!" + "'", str4, "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!");
    }

    @Test
    public void test06733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06733");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0000                                                   u0034", (java.lang.CharSequence) "\r\r                                                   U0034                                                    ", 6);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06734");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("\\u005c", "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", "HI!!ih!ih!ih!hi!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!HI!", (-21));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\u005c" + "'", str4, "\\u005c");
    }

    @Test
    public void test06735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06735");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue(' ', 204);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 204 + "'", int2 == 204);
    }

    @Test
    public void test06736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06736");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", 24);
// flaky "3) test06736(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd" + "'", str2, "\ufffdd\001\ufffd");
    }

    @Test
    public void test06737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06737");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "-          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06738");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray10, 'h');
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI\001HI!", 9, charArray10);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aa a#a4aaa#" + "'", str14, "aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "ah h#h4hah#" + "'", str16, "ah h#h4hah#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "a #4a#" + "'", str18, "a #4a#");
    }

    @Test
    public void test06739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06739");
        int int2 = org.apache.commons.lang3.StringUtils.compare("HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001", "-1.0I10.0I0.0AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 27 + "'", int2 == 27);
    }

    @Test
    public void test06740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06740");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020", (java.lang.CharSequence) "105033097  9701040", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06741");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "1.0a72.0a0.0a-13.0a101.0", (java.lang.CharSequence) "I!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06742");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "A\n \n#\n4\nA\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06743");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("1", (-84));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06744");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("11aI I#I4IaI1", "a#4a#a#4a#a#4a#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "11aI I#I4IaI1" + "'", str2, "11aI I#I4IaI1");
    }

    @Test
    public void test06745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06745");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("-1A0A0A10A-1", "", "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1A0A0A10A-1" + "'", str3, "-1A0A0A10A-1");
    }

    @Test
    public void test06746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06746");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray20 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.stripAll(strArray20);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray11, strArray20);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray20, '6');
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!" + "'", str14, "HI!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi!\000\000\000\000HI!" + "'", str18, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str22, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
    }

    @Test
    public void test06747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06747");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06748");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666", (java.lang.CharSequence) "5705505204904805205204904805305205105105205705504504905204805204805204904805204504903203203203203203203203203203203203203203203203203203203203203209201170480480480100032032032032032032032032032032032032032032032032032032032032032045049052048052048052049048052045049045049052048052048052049048052045049");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06749");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 104, (-62));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06750");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray10);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str13, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str14, "\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test06751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06751");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "\\u002332.0 1.0 100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06752");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "32.0a1.0a100.0", (java.lang.CharSequence) "aa a#a4aaa#", 402);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06753");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", ' ');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
    }

    @Test
    public void test06754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06754");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("11aI I#I4IaI1", "HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444", 402, 100);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "11aI I#I4IaI1HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444" + "'", str4, "11aI I#I4IaI1HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test06755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06755");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("\ufffdd\001\ufffd");
        org.junit.Assert.assertNotNull(strArray1);
// flaky "4) test06755(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "-1", "100", "1", "-1", "-1", "\ufffdd\001\ufffd" });
    }

    @Test
    public void test06756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06756");
        char[] charArray12 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray12);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray12);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", charArray12);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(charArray12, '5');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = org.apache.commons.lang3.StringUtils.join(charArray12, 'f', (-18), (-31));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -18");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "a5 5#545a5#" + "'", str20, "a5 5#545a5#");
    }

    @Test
    public void test06757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06757");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06758");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("!hi4300u\\hi!", "", 68, 579);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!hi4300u\\hi!" + "'", str4, "!hi4300u\\hi!");
    }

    @Test
    public void test06759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06759");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence) "10a0a-1a0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06760");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "-1\0010\0010\00110\001-");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06761");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("HI------", "100\n1\n1100\n1\n1", "\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI------" + "'", str3, "HI------");
    }

    @Test
    public void test06762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06762");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("1\n1\n11\n1\n1", "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-6) + "'", int2 == (-6));
    }

    @Test
    public void test06763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06763");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "100-105201032", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNull(charSequence5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test06764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06764");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('\r');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\r' + "'", char1 == '\r');
    }

    @Test
    public void test06765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06765");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!32.0#1.0#100.01" + "'", str2, "1!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!32.0#1.0#100.01");
    }

    @Test
    public void test06766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06766");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("32.0\0011.0\001100.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "32.0\0011.0\001100.0" + "'", str1, "32.0\0011.0\001100.0");
    }

    @Test
    public void test06767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06767");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("\ufffdd\001\ufffd", "10H-1H52H1H32");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test06768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06768");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('9');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06769");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("10\n0\n-1\n0", 332);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10\n0\n-1\n0" + "'", str2, "10\n0\n-1\n0");
    }

    @Test
    public void test06770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06770");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\n', 61);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 61 + "'", int2 == 61);
    }

    @Test
    public void test06771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06771");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n          ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a" });
    }

    @Test
    public void test06772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06772");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "1.0072.000.00-13.00101.0", (java.lang.CharSequence) "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06773");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "034                                                    ", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06774");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("101-115211132");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "101-115211132" + "'", str1, "101-115211132");
    }

    @Test
    public void test06775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06775");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'I', (int) 'I', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 32");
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
    public void test06776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06776");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\000" + "'", str1, "\000");
    }

    @Test
    public void test06777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06777");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "0034");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H', 0, 82);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 82");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 48, 48, 51, 52 });
    }

    @Test
    public void test06778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06778");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "", 204);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, 'h');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str5, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str7, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test06779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06779");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("A\000 \000#\0004\000A\000#");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'A' + "'", char1 == 'A');
    }

    @Test
    public void test06780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06780");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i" + "'", str1, "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i");
    }

    @Test
    public void test06781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06781");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-141004100410", '\\');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", (java.lang.CharSequence) "-1.0\\10.0\\0.0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-141004100410" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D-1.0\\10.0\\0.0" + "'", str5, "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D-1.0\\10.0\\0.0");
    }

    @Test
    public void test06782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06782");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("HI4", 'a');
        boolean boolean4 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI4" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test06783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06783");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", "\001\n\ufffd\n\ufffd\001", 0);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissing("HI\001HI!", (java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0HI\001HI!" + "'", str8, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0HI\001HI!");
    }

    @Test
    public void test06784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06784");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("ffff\rfff\rfffff", "          49 48 49 48 48 48 48 49 5\000\\\ufffdD\001\ufffd\ufffd\000\\U0034AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\\ufffdD\001\ufffd\ufffd\000\\U0034          49 48 49 48 48 48 48 49 5");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 37??          49 48 49 48 48 48 48 49 5?\\U0034?D????\\U0034AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U0034?D????\\U0034          49 48 49 48 48 48 48 49 5??                                     ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06785");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", '6');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06786");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", 295);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034" + "'", str2, "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034");
    }

    @Test
    public void test06787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06787");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("                                                    ", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06788");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i", 'H');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihI\\u0034!i" + "'", str2, "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihI\\u0034!i");
    }

    @Test
    public void test06789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06789");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'H', (int) '5', (-55));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray0, '1', (int) (short) 100, 15);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 15");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test06790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06790");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "97\n104\n105\n33\n97");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06791");
        java.lang.CharSequence charSequence2 = null;
        java.lang.CharSequence charSequence4 = null;
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.split("65533\r100\r1\r65533\r65533\r0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charSequence4, (java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.prependIfMissing("HI!\001hi!\001\001\001\001HI!", charSequence2, (java.lang.CharSequence[]) strArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", (java.lang.Object[]) strArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "65533\r", "\r", "\r65533\r65533\r" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str8, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HI!\001hi!\001\001\001\001HI!" + "'", str9, "HI!\001hi!\001\001\001\001HI!");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r" + "'", str10, "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "65533\r" + "'", str11, "65533\r");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test06792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06792");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06793");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06794");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'a', (int) '0', (-9));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\\');
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "false\\false\\false" + "'", str11, "false\\false\\false");
    }

    @Test
    public void test06795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06795");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n", (java.lang.CharSequence) "-1.0410.040.0", 50);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06796");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06797");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("111111111111111111111111111111111D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "111111111111111111111111111111111D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000" + "'", str1, "111111111111111111111111111111111D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
    }

    @Test
    public void test06798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06798");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("          ", (-14), "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          " + "'", str3, "          ");
    }

    @Test
    public void test06799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06799");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("1 100 1 -1 -1 0                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1 100 1 -1 -1 0" + "'", str1, "1 100 1 -1 -1 0");
    }

    @Test
    public void test06800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06800");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!" + "'", str2, "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
    }

    @Test
    public void test06801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06801");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull(" -\000-#-\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-\000-#-" + "'", str1, "-\000-#-");
    }

    @Test
    public void test06802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06802");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("", "                                                                                                           -71.0a60.0a33.0a31.0a60.0", "\r");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06803");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI", "1.0#72.0#0.0#-13.0#101.0", "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test06804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06804");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D" + "'", str1, "\\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D");
    }

    @Test
    public void test06805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06805");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "HI!5hi!5555HI!", (java.lang.CharSequence) "10H-1H52H1H32", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06806");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("023002300230023002300234", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray2, '\r', (-55), 306);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -55");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 48, (byte) 50, (byte) 51, (byte) 48, (byte) 48, (byte) 50, (byte) 51, (byte) 48, (byte) 48, (byte) 50, (byte) 51, (byte) 48, (byte) 48, (byte) 50, (byte) 51, (byte) 48, (byte) 48, (byte) 50, (byte) 51, (byte) 48, (byte) 48, (byte) 50, (byte) 51, (byte) 52 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023002300230023002300234" + "'", str4, "023002300230023002300234");
    }

    @Test
    public void test06807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06807");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("10\n0\n-1\n0", (int) '1', "3ava3");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3" + "'", str3, "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
    }

    @Test
    public void test06808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06808");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("aaaaaaaaaaaaaaaaaaaaaaa1.0 72.0 0.0 -13.0 101.0aaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaa1.0 72.0 0.0 -13.0 101.0aaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaa1.0 72.0 0.0 -13.0 101.0aaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06809");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("!ih\\U0034IH!I");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.joinWith("HI4!!!!!!!!!!", (java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!ih\\U0034IH!I" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ih\\U0034IH!I" + "'", str3, "!ih\\U0034IH!I");
    }

    @Test
    public void test06810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06810");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 23, 369);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06811");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("class-71.0a60.0a33.0a31.0a60.0", "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "class-71.0a60.0a33.0a31.0a60.0" });
    }

    @Test
    public void test06812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06812");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0", (java.lang.CharSequence) "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06813");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "\000#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06814");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\\\ufffdd\001\ufffd\ufffd\000\\u0034", '\n');
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        java.lang.Class<?> wildcardClass4 = strArray2.getClass();
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\\ufffdd\001\ufffd\ufffd\000\\u0034" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test06815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06815");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06816");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str1, "HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test06817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06817");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart(".0h100.0", "1 100 1 -1 -1 0003416106-16106-161");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + ".0h100.0" + "'", str2, ".0h100.0");
    }

    @Test
    public void test06818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06818");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("AA A#A4AAA#", "#HI!-141...#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AA A#A4AAA#" + "'", str2, "AA A#A4AAA#");
    }

    @Test
    public void test06819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06819");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf(charSequence0, (java.lang.CharSequence) "65533A100A1A65533A65533A013.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I65533A100A1A65533A65533A0", (int) '6');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06820");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("A00h0100h10h1A", "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A00h0100h10h1A" + "'", str2, "A00h0100h10h1A");
    }

    @Test
    public void test06821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06821");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", 111);
// flaky "5) test06821(org.apache.commons.lang3.StringUtilsRandoopTest13)":             org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 115");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06822");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "100\n1\n1100\n1\n1", 32, (-114));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06823");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("-1.0h10.0h0.0", 301);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                                                -1.0h10.0h0.0                                                                                                                                                " + "'", str2, "                                                                                                                                                -1.0h10.0h0.0                                                                                                                                                ");
    }

    @Test
    public void test06824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06824");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-1.0h10.0h0.0", "aH H#H4HaH#", (-7));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1.0h10.0h0.0" });
    }

    @Test
    public void test06825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06825");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("00HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-100HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-10I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "00HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-100HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-10I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str2, "00HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-100HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-10I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test06826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06826");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("6                                                   \r                                                    -140404104-16", "                                                                     ", (-51));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "6                                                   \r                                                    -140404104-16" });
    }

    @Test
    public void test06827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06827");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\ufffd\ufffd\000\\u0034", "a#4a#", (int) '6');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\ufffd\ufffd\000\\u0034" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test06828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06828");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "hi!\nhi!\n\n\n\nhi!", (java.lang.CharSequence) "00000340000000034000000003400000000340000000034000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06829");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48" + "'", str2, "52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48");
    }

    @Test
    public void test06830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06830");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("class [Ljava.lang.String;class [I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [ljava.lang.string;class [i" + "'", str1, "class [ljava.lang.string;class [i");
    }

    @Test
    public void test06831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06831");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", (-6), 9);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!!!!!!!!!" + "'", str3, "!!!!!!!!!");
    }

    @Test
    public void test06832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06832");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06833");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("ihaaaaaaa...", "\001\n\ufffd\n\ufffd\001", (-43), 150);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str4, "\001\n\ufffd\n\ufffd\001");
    }

    @Test
    public void test06834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06834");
        char[] charArray6 = new char[] {};
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih\\U0034IH!I", charArray6);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "9701040105033097", charArray6);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "10h0h-1h0", (int) (short) 1, charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test06835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06835");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\\U0034", '9');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!", (java.lang.CharSequence) "a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "!a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111" + "'", str5, "!a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
    }

    @Test
    public void test06836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06836");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "-------------------------------140404104-1----------", (java.lang.CharSequence) "105033097  9701040");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06837");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", "...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 59 + "'", int2 == 59);
    }

    @Test
    public void test06838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06838");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '9');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\001');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0h10.0h0.0" + "'", str7, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1.0910.090.0" + "'", str9, "-1.0910.090.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0\00110.0\0010.0" + "'", str11, "-1.0\00110.0\0010.0");
    }

    @Test
    public void test06839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06839");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00314");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06840");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\r-1.0\\10.0\\0.0", "1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-36) + "'", int2 == (-36));
    }

    @Test
    public void test06841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06841");
        byte[] byteArray1 = new byte[] { (byte) 10 };
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(byteArray1, '-');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(byteArray1, '\\', 150, 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = org.apache.commons.lang3.StringUtils.toString(byteArray1, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ????\\U003???????????????????????????????????????????????????HI...???\\u0034");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 10 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10" + "'", str3, "10");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test06842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06842");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("65533\r100\r1\r65533\r65533\r0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence[]) strArray5);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence0, (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray5);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "65533\r", "\r", "\r65533\r65533\r" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str6, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "65533", "", "65533\r65533" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test06843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06843");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence[]) strArray2);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test06844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06844");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", (java.lang.CharSequence) "A\n \n#\n4\nA\n#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06845");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", (int) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a" + "'", str2, "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a");
    }

    @Test
    public void test06846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06846");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("65533", (-9), 'c');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533" + "'", str3, "65533");
    }

    @Test
    public void test06847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06847");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-52", "\r", 0);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "-140404104-1", (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-52" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test06848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06848");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 6, '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06849");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("141004100410--------------------", "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("0.0", strArray3, strArray5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 2");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "--------------------" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "-1.0\\10.0\\0.0" });
    }

    @Test
    public void test06850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06850");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\\U000D", "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "D" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str5, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06851");
        int int3 = org.apache.commons.lang3.StringUtils.compare("1 1- 1 -1 -1 -                                   ", "117\\48\\48\\51\\52\\65533\\100\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\52", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-17) + "'", int3 == (-17));
    }

    @Test
    public void test06852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06852");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, 'h');
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "a0 0#040a0#", (java.lang.CharSequence[]) strArray4);
        int int8 = org.apache.commons.lang3.StringUtils.lastIndexOfAny(charSequence1, (java.lang.CharSequence[]) strArray4);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI!" + "'", str6, "HI!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test06853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06853");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'a' + "'", char1 == 'a');
    }

    @Test
    public void test06854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06854");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("", "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06855");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "I");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06856");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "a   # 4 a #");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06857");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "6");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06858");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\000', 82, (-12));
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'f');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test06859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06859");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\\U000D", 45, "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U000D\rHI\\u0000                              " + "'", str3, "\\U000D\rHI\\u0000                              ");
    }

    @Test
    public void test06860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06860");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "5705505204904805205204904805305205105105205705504504905204805204805204904805204504903203203203203203203203203203203203203203203203203203203203203209201170480480480100032032032032032032032032032032032032032032032032032032032032032045049052048052048052049048052045049045049052048052048052049048052045049", (java.lang.CharSequence) "-15100515-15-150");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06861");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06862");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray8, '\000');
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence0, charArray8);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray8, '\r');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray8);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray8, '3');
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str11, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str14, "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a3 3#343a3#" + "'", str17, "a3 3#343a3#");
    }

    @Test
    public void test06863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06863");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 104);
        java.lang.String[] strArray5 = null;
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.replaceEach("                                                                                            ", strArray4, strArray5);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "                                                                                            " + "'", str6, "                                                                                            ");
    }

    @Test
    public void test06864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06864");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n" + "'", str2, "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
    }

    @Test
    public void test06865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06865");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a', '6');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test06866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06866");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" });
    }

    @Test
    public void test06867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06867");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray10, 'h');
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004           ", 13, charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aa a#a4aaa#" + "'", str14, "aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "ah h#h4hah#" + "'", str16, "ah h#h4hah#");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a #4a#" + "'", str17, "a #4a#");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 13 + "'", int18 == 13);
    }

    @Test
    public void test06868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06868");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "ava", (java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...", (int) '\000');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06869");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("65533H100H1H65533H65533H0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533H100H1H65533H65533H0" + "'", str1, "65533H100H1H65533H65533H0");
    }

    @Test
    public void test06870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06870");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", "97\\ \\104\\ \\105\\ \\33\\ \\97");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001" + "'", str2, "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
    }

    @Test
    public void test06871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06871");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "0 1.0 100.00132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.", (java.lang.CharSequence) "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06872");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!" + "'", str2, "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!");
    }

    @Test
    public void test06873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06873");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\\U003", 12);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06874");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\r');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', 91, 0);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\\');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(floatArray3, '3', 238, 31);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 31");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\r10.0\r0.0" + "'", str7, "-1.0\r10.0\r0.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0\\10.0\\0.0" + "'", str13, "-1.0\\10.0\\0.0");
    }

    @Test
    public void test06875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06875");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("100 1 1");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "i!", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "100", "1", "1" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06876");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '3');
        java.nio.charset.Charset charset15 = null;
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset15);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-13100313-13-130" + "'", str14, "-13100313-13-130");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str16, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test06877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06877");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("0\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\52", "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava30\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\523ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3" + "'", str2, "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava30\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\523ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
    }

    @Test
    public void test06878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06878");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("                                                   U0034                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                   U0034                                                    " + "'", str1, "                                                   U0034                                                    ");
    }

    @Test
    public void test06879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06879");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "\\U000D\rHI\\u0000                              ", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06880");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "f-1-100-100-1", (int) '\\', 30);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06881");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test06882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06882");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\U003", (-14));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06883");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('\n');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06884");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "10!-1!52!1!32", (java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06885");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
    }

    @Test
    public void test06886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06886");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06887");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('5');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06888");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\U000D", (int) ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06889");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\u000a", '#');
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u000a" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test06890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06890");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "f-1-100-100-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06891");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("-52", "1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-52" + "'", str2, "-52");
    }

    @Test
    public void test06892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06892");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'a');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '-');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H', (int) '\n', (-40));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, '5');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(intArray1, '\n');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533a100a1a65533a65533a0" + "'", str3, "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533-100-1-65533-65533-0" + "'", str5, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6553351005156553356553350" + "'", str11, "6553351005156553356553350");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "65533\n100\n1\n65533\n65533\n0" + "'", str13, "65533\n100\n1\n65533\n65533\n0");
    }

    @Test
    public void test06893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06893");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("6553391009196553396553390-1410041004106553391009196553396553390", "6a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa6");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 6a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa6");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06894");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test06895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06895");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("false1fals", "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false1fals" + "'", str2, "false1fals");
    }

    @Test
    public void test06896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06896");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '5', (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 5 + "'", int2 == 5);
    }

    @Test
    public void test06897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06897");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("\\U0034IH!I", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034IH!I" + "'", str2, "\\U0034IH!I");
    }

    @Test
    public void test06898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06898");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", "f-1A0A0A10A-1f");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06899");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 0, 23);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test06900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06900");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("- \000#-", (int) (byte) 1, (-52));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06901");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH", 102);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH" + "'", str2, "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
    }

    @Test
    public void test06902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06902");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
    }

    @Test
    public void test06903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06903");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "classa7i.ha6h.ha33.ha3i.ha6h.h");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06904");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("34\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "3100\n10\n100\n03", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test06905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06905");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", "!ihHI\\u0034!ih", "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str3, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test06906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06906");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "\\u0030");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06907");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("aaaaaaaaaaaaaaaaaaaaaaaa", '\n');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06908");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("HI!hi!HI!");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI", "!", "hi", "!", "HI", "!" });
    }

    @Test
    public void test06909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06909");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", (java.lang.CharSequence) "9I!hi!9I!                                                               ", 50);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06910");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray23 = org.apache.commons.lang3.StringUtils.stripAll(strArray22);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray13, strArray22);
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("00340034003400340034", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence[]) strArray13);
        int int26 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!" + "'", str16, "HI!");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "hi!\000\000\000\000HI!" + "'", str20, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str24, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "00340034003400340034" + "'", str25, "00340034003400340034");
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test06911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06911");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a", (-52), (int) 'i');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a" + "'", str4, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a");
    }

    @Test
    public void test06912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06912");
        char[] charArray1 = new char[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.valueOf(charArray1);
        boolean boolean3 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray1);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray1, '0');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(charArray1, 'a', 92, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 11");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test06913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06913");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray10, 'h');
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI\001HI!", 9, charArray10);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aa a#a4aaa#" + "'", str14, "aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "ah h#h4hah#" + "'", str16, "ah h#h4hah#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "aa a#a4aaa#" + "'", str19, "aa a#a4aaa#");
    }

    @Test
    public void test06914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06914");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str2, "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test06915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06915");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('1', (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1" + "'", str2, "1");
    }

    @Test
    public void test06916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06916");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-140404104-1                     \\u000d                     -140...", "65533I100I1I65533I65533I0HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06917");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "4-----0.101#0.31-#0.0#0.27#0.1----4\\U0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06918");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) ' ', 'f');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + ' ' + "'", char2 == ' ');
    }

    @Test
    public void test06919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06919");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str2, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test06920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06920");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOf(charSequence0, (java.lang.CharSequence) "92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668", 325);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06921");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", 33);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4" + "'", str2, "0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
    }

    @Test
    public void test06922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06922");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("                                                   u0034                                                    ", "65533");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("", "\001\001\001\001\001\001\001\001\001\001");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.replaceEach("32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", strArray3, strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "                                                   u0034                                                    " });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str7, "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "                                                   u0034                                                    " + "'", str8, "                                                   u0034                                                    ");
    }

    @Test
    public void test06923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06923");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\\", "-190909109-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\" + "'", str2, "\\");
    }

    @Test
    public void test06924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06924");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("#a\000 \000#\0004\000a\000", "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ", 216);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "#a\000 \000#\0004\000a\000" });
    }

    @Test
    public void test06925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06925");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06926");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001", charArray11);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "#", charArray11);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1I100I1I-1I-1I0", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test06927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06927");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "                                                   U0034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06928");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             ", 68);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06929");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1aI I#I4IaI1", "0.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06930");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray10);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "   \0010034\001    ", charArray10);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
    }

    @Test
    public void test06931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06931");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("0034", "HI\\u0034");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "0034" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0034" + "'", str3, "0034");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test06932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06932");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...", (java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test06933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06933");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06934");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("HI\001HIH\001\\u0020", 69);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\001HIH\001\\u0020                                                        " + "'", str2, "HI\001HIH\001\\u0020                                                        ");
    }

    @Test
    public void test06935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06935");
        char[] charArray7 = new char[] { 'I', '0', 'I', '!' };
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-32), charArray7);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u000a", charArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray7, 'a');
        java.lang.Class<?> wildcardClass12 = charArray7.getClass();
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'I', '0', 'I', '!' });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 101 + "'", int8 == 101);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Ia0aIa!" + "'", str11, "Ia0aIa!");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test06936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06936");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "\r\r                                                   U0034                                                    ");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ??                                                   U0034                                                    ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
    }

    @Test
    public void test06937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06937");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("                                 D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (-49));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06938");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "h4hi!4h");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06939");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("\r\r                                                   U0034                                                    a0 0#040a0#\r\r                                                   U0034                                                    ", "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH", 5, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 34");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06940");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI! \\U000D hi! \\U000D \\U000D \\U000D \\U000D HI!" + "'", str1, "HI! \\U000D hi! \\U000D \\U000D \\U000D \\U000D HI!");
    }

    @Test
    public void test06941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06941");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("                                          hi\001hi!\001                                           ", (-62), (-31));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test06942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06942");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06943");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'A' + "'", char1 == 'A');
    }

    @Test
    public void test06944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06944");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;", "1!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!32.0#1.0#100.01", "100310310030");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
    }

    @Test
    public void test06945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06945");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd(" 4\0004#4\n", "-52-110101101-1i6                                                   \r                                                    -140404104-16i");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 4\0004#4\n" + "'", str2, " 4\0004#4\n");
    }

    @Test
    public void test06946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06946");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", 69);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06947");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("4979741044105433");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4979741044105433" + "'", str1, "4979741044105433");
    }

    @Test
    public void test06948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06948");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance(charSequence0, charSequence1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06949");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('9');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06950");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06951");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'H');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '-', (-55), (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -55");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test06952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06952");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", 'a');
// flaky "6) test06952(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertTrue("'" + char2 + "' != '" + '.' + "'", char2 == '.');
    }

    @Test
    public void test06953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06953");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("a #4a#HIa #4a#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "44" + "'", str1, "44");
    }

    @Test
    public void test06954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06954");
        char[] charArray12 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray12);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray12);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001", charArray12);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "#", charArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\n", charArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(charArray12, '4');
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4-----0.101#0.31-#0.0#0.27#0.1----4", charArray12);
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "a4 4#444a4#" + "'", str19, "a4 4#444a4#");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 1 + "'", int20 == 1);
    }

    @Test
    public void test06955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06955");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#", "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test06956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06956");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("!!!!!!!!!", "3100\n10\n100\n03");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!!!!!!!!!" + "'", str2, "!!!!!!!!!");
    }

    @Test
    public void test06957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06957");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("1aI I#I4IaI1", "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-56) + "'", int3 == (-56));
    }

    @Test
    public void test06958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06958");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("16106-16106-161", "10HI!410041004HI!-14!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "16106-16106-161" + "'", str2, "16106-16106-161");
    }

    @Test
    public void test06959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06959");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray8, '\000');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray8, 'a');
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str11, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "aa a#a4aaa#" + "'", str13, "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test06960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06960");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "4----11010000", (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII4300u\\IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 98 + "'", int2 == 98);
    }

    @Test
    public void test06961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06961");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#" + "'", str1, "a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
    }

    @Test
    public void test06962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06962");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "lang.String;class [Ljava.lang.String;", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06963");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "\000#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06964");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("-1h0h0h10h-1", (-51), 13);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1h0h0h10h-1" + "'", str3, "-1h0h0h10h-1");
    }

    @Test
    public void test06965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06965");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\r", "-140404104-1                     \\u000d                     -140404104-1", (int) '\n');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "97\000104\000105\00033\00097", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\r" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test06966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06966");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "-1.0h10.0h0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06967");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "034\001");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI\001" + "'", str6, "HI\001");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HI034\001" + "'", str8, "HI034\001");
    }

    @Test
    public void test06968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06968");
        char[] charArray4 = new char[] { ' ' };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray4);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", charArray4);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray4, 'I', 5, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 54");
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
    public void test06969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06969");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01" + "'", str3, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01");
    }

    @Test
    public void test06970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06970");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "3A-1-100-100-1A3", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test06971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06971");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("10\n0\n-1\n0", "!300U\\hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!300U\\hi!10\n0\n-1\n0!300U\\hi!" + "'", str2, "!300U\\hi!10\n0\n-1\n0!300U\\hi!");
    }

    @Test
    public void test06972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06972");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", (java.lang.CharSequence) "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIhi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIHI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test06973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06973");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31", 52, 'H');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31");
    }

    @Test
    public void test06974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06974");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f" + "'", str2, "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f");
    }

    @Test
    public void test06975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06975");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str1, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test06976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06976");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;" + "'", str1, "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
    }

    @Test
    public void test06977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06977");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "#4979741044105433#", (java.lang.CharSequence) "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test06978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06978");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\\', 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-5) + "'", int2 == (-5));
    }

    @Test
    public void test06979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06979");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "\\", (java.lang.CharSequence) "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132classa7i.ha6h.ha33.ha3i.ha6h.h");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "\\" + "'", charSequence2, "\\");
    }

    @Test
    public void test06980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06980");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test06981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06981");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", (int) '\000');
// flaky "7) test06981(org.apache.commons.lang3.StringUtilsRandoopTest13)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 286 + "'", int2 == 286);
    }

    @Test
    public void test06982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06982");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", "65533\n100\n1\n65533\n65533\n0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI" + "'", str2, "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
    }

    @Test
    public void test06983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06983");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f", "100310310030");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test06984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06984");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0004300000" + "'", str1, "0004300000");
    }

    @Test
    public void test06985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06985");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\r');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test06986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06986");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "2h117h48h48h51h529117h48h48h51h52h65533h100h1h65533h65533h0h");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06987");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\HI\001HI!\\false\001false\001false", charSequence1, 402);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test06988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06988");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ", "-1#100#1#-1#-1#0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 " + "'", str2, "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ");
    }

    @Test
    public void test06989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06989");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, 'c', 69, 280);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 280");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "104-145241432" + "'", str15, "104-145241432");
    }

    @Test
    public void test06990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06990");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("65533I100I1I65533I65533I0HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", "10\n0\n-1\n0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533I100I1I65533I65533I0HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "65533I100I1I65533I65533I0HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test06991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06991");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test06992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06992");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test06993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06993");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("101000019741044105433497", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test06994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06994");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (int) 'f', 302);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "               HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034      " + "'", str3, "               HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034      ");
    }

    @Test
    public void test06995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06995");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "#a\000 \000#\0004\000a\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test06996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06996");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("97! !1065533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533", "-15100515-15-150", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 12 + "'", int3 == 12);
    }

    @Test
    public void test06997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06997");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl(" \n\000\n#\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " \n\000\n#" + "'", str1, " \n\000\n#");
    }

    @Test
    public void test06998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06998");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", 47, 82);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test06999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test06999");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("65533H100H1H65533H65533H0", '.');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '6' + "'", char2 == '6');
    }

    @Test
    public void test07000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest13.test07000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween(" 105033097  9701040 ", "aaaaaaaaaaaaa", "HI! hi!    HI!");
        org.junit.Assert.assertNull(str3);
    }
}
