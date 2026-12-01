package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest9 {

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
    public void test04501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04501");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("65533I100I1I65533I65533I0", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533I100I1I65533I65533I0" + "'", str2, "65533I100I1I65533I65533I0");
    }

    @Test
    public void test04502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04502");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04503");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("10a0a-1a0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10a0a-1a0" + "'", str2, "10a0a-1a0");
    }

    @Test
    public void test04504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04504");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;\rclass [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;\rclass [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;" + "'", str1, "class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;\rclass [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;\rclass [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;class [ljava.lang.string;class [fclass [ljava.lang.string;class [ljava.lang.string;");
    }

    @Test
    public void test04505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04505");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "65533H100H1H65533H65533H0", (java.lang.CharSequence) "10h0h-1h0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04506");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '6', '1');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '6' + "'", char2 == '6');
    }

    @Test
    public void test04507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04507");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\000\000\000\000\000\000\000\000\000\000", "65533A100A1A65533A65533A0", "-1#100#1#-1#-1#0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04508");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (-2));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test04509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04509");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04510");
        char[] charArray7 = new char[] { 'I', '0', 'I', '!' };
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-32), charArray7);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u000a", charArray7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray7, '-', (-31), (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -31");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'I', '0', 'I', '!' });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 101 + "'", int8 == 101);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test04511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04511");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '3', '9');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '3' + "'", char2 == '3');
    }

    @Test
    public void test04512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04512");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("3", "HI\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3" + "'", str2, "3");
    }

    @Test
    public void test04513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04513");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "-71.0\r60.0\r33.0\r31.0\r60.0", (java.lang.CharSequence) "10", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04514");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("100 1 1", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04515");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!", "999999999999999999999999999999914040410491999999999999999999999999999999034999999999999999999999999999999914040410491999999999999999999999999999999");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test04516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04516");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "          ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04517");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 48);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str3, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test04518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04518");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("                                        A\000 \000#\0004\000A\000#                                         ", "00h0100h10h1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                        A\000 \000#\0004\000A\000#                                         " + "'", str2, "                                        A\000 \000#\0004\000A\000#                                         ");
    }

    @Test
    public void test04519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04519");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04520");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "HI4", "16106-16106-161");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test04521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04521");
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "HI!hi!HI!");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissing("\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray9);
        java.lang.CharSequence charSequence11 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("!", (java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray9);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0034", "!ih!ih!ih!");
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray15);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray15);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.replaceEach("I\\u0034!ih!ihH", strArray9, strArray15);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray15);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str10, "\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertNull(charSequence11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "!" + "'", str12, "!");
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "I\\u0034!ih!ihH" + "'", str18, "I\\u0034!ih!ihH");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test04522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04522");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u002332.0\r1.0\r100.0", "HI!\nhi!\n\n\n\nHI!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.joinWith("\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#", (java.lang.Object[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u002332.0\r1.0\r100.0" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\u002332.0\r1.0\r100.0" + "'", str4, "\\u002332.0\r1.0\r100.0");
    }

    @Test
    public void test04523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04523");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("5533\000#\000#55335533", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "5533\000#\000#55335533" + "'", str2, "5533\000#\000#55335533");
    }

    @Test
    public void test04524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04524");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("-1a0a0a10a-1", "class [Ljava.lang.String;class [Ljava.lang.String;", "1.0\n72.0\n0.0\n-13.0\n101.0");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test04525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04525");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "65533#100#1#65533#65533#0", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test04526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04526");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100\n10\n100\n0" + "'", str1, "100\n10\n100\n0");
    }

    @Test
    public void test04527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04527");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("100#10#100#0", "#a\000 \000#\0004\000a\000", "a   # 4 a #");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "100#10#100#0" + "'", str3, "100#10#100#0");
    }

    @Test
    public void test04528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04528");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("65533100165533655330", "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533100165533655330" + "'", str2, "65533100165533655330");
    }

    @Test
    public void test04529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04529");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04530");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("  \r                                                                                                     ", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", 91, (int) 'f');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             " + "'", str4, "  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             ");
    }

    @Test
    public void test04531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04531");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\r\r                                                   U0034                                                    ", "HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\r\r                                                   U0034                                                    " });
    }

    @Test
    public void test04532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04532");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("034                                                    ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "034                                                    " + "'", str2, "034                                                    ");
    }

    @Test
    public void test04533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04533");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("-52-110101101-1", 60, "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1" + "'", str3, "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1");
    }

    @Test
    public void test04534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04534");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04535");
        double[] doubleArray5 = new double[] { 1.0d, 72, 0, (-13), 101 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '0');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '\r', 111, (-31));
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 1.0d, 72.0d, 0.0d, (-13.0d), 101.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str7, "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "1.0072.000.00-13.00101.0" + "'", str9, "1.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test04536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04536");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("9", 31);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9" + "'", str2, "9");
    }

    @Test
    public void test04537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04537");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!" + "'", str2, "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!");
    }

    @Test
    public void test04538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04538");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", (java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", (-12));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04539");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "!", "ih", "!", "ih", "!", "ih", "!" });
    }

    @Test
    public void test04540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04540");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04541");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("100\n1\n1", "\\U002332.0\r1.0\r100.01.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100\n1\n1" + "'", str2, "100\n1\n1");
    }

    @Test
    public void test04542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04542");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("#a4#a", "HI!-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#a4#a" + "'", str2, "#a4#a");
    }

    @Test
    public void test04543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04543");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#", "HI!\001hi!\001\001\001\001HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#" + "'", str2, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
    }

    @Test
    public void test04544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04544");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\001\ufffd\ufffd\000\\u003", "HI!-141...");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\001\ufffd\ufffd\000\\u003" });
    }

    @Test
    public void test04545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04545");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-1-100-100-10", 8);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04546");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("141004100410", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "141004100410" + "'", str2, "141004100410");
    }

    @Test
    public void test04547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04547");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("-1.0\r10.0\r0.0", "10\\-1\\52\\1\\32", (int) 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0\r10.0\r0.0" + "'", str3, "-1.0\r10.0\r0.0");
    }

    @Test
    public void test04548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04548");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!" + "'", str1, "HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!");
    }

    @Test
    public void test04549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04549");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-39));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04550");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("HI!\nhi!\n\n\n\nHI!", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'H' + "'", char2 == 'H');
    }

    @Test
    public void test04551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04551");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", 69);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test04552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04552");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int9 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray6, strArray8);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("                                                   u0034                       HI               ", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.CharSequence[]) strArray8);
        java.lang.Class<?> wildcardClass13 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               " + "'", str12, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test04553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04553");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String[] strArray13 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray13, "");
        boolean boolean16 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray15);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray15);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray15);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray15);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray15);
        int int21 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray15);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.replaceEach("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", strArray4, strArray15);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.prependIfMissing("I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497", charSequence1, (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "I!" + "'", str17, "I!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "HI!" + "'", str18, "HI!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str22, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str23, "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test04554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04554");
        int[] intArray2 = new int[] { (short) 10, (short) -1 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(intArray2, '4', (int) ' ', (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(intArray2, '\n', (-22), (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -22");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 10, (-1) });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test04555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04555");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "----------------------HIHIHIHIHIHIHIHIHIHI", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a #4a#" + "'", str12, "a #4a#");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test04556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04556");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('f', 389);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 389 + "'", int2 == 389);
    }

    @Test
    public void test04557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04557");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "32.0\r1.0\r100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04558");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("aHI!hi!HI!\\u0034", "13.0I101.0-1.0I72.0I0.0I");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I" + "'", str2, "13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I");
    }

    @Test
    public void test04559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04559");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '!', 57);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 57 + "'", int2 == 57);
    }

    @Test
    public void test04560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04560");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04561");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '6', (int) (byte) 0, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 11");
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
    public void test04562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04562");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I", "10HI!410041004HI!-14!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I" + "'", str2, "13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I");
    }

    @Test
    public void test04563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04563");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str1, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test04564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04564");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04565");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!65533100165533655330!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str4, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04566");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ", "\ufffdd\001\ufffd\ufffd\000", "-1\n1\n0\n10");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               " + "'", str3, "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ");
    }

    @Test
    public void test04567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04567");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("10HI!410041004HI!-14!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-21));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04568");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("-------------------------------140404104-1------------------------------", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-------------------------------140404104-1------------------------------" + "'", str2, "-------------------------------140404104-1------------------------------");
    }

    @Test
    public void test04569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04569");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("", "\\U0034IH!I", "\\u0021");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 1??\\U0034IH!I?? ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04570");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04571");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0", "10a-1a52a1a32", (int) '3');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test04572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04572");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04573");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "141004100410");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u" + "'", str2, "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
    }

    @Test
    public void test04574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04574");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48" + "'", str1, "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
    }

    @Test
    public void test04575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04575");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-1.0#10.0#0.0", (java.lang.CharSequence) "                                                                                         aa a#a4aaa#", (-69));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04576");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('\n');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04577");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('A');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04578");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04579");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 57 + "'", int3 == 57);
    }

    @Test
    public void test04580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04580");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04581");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("-1 100 1 -1 -1 0003416106-16106-161", 104);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1 100 1 -1 -1 0003416106-16106-161-" + "'", str2, "1 100 1 -1 -1 0003416106-16106-161-");
    }

    @Test
    public void test04582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04582");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\');
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '\n', (int) '!', (-45));
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.join(longArray5, '4', 325, (-5));
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "10\\-1\\52\\1\\32" + "'", str15, "10\\-1\\52\\1\\32");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test04583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04583");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("32.0 1.0 100.0", "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0 1.0 100.0" + "'", str2, "32.0 1.0 100.0");
    }

    @Test
    public void test04584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04584");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('\\', (-22));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04585");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex('9');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04586");
        char[] charArray13 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray13);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray13);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray13);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray13);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", charArray13);
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!-141...", charArray13);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 5 + "'", int20 == 5);
    }

    @Test
    public void test04587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04587");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("-1f1f0f10", 0, "1010000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1f1f0f10" + "'", str3, "-1f1f0f10");
    }

    @Test
    public void test04588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04588");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "!IH!IH!IH!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04589");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('9', (-49));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 9 + "'", int2 == 9);
    }

    @Test
    public void test04590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04590");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "-1\n1\n0\n10");
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test04591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04591");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "410-141004100410-141004100410HI!", (java.lang.CharSequence) "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04592");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001" + "'", str2, "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001");
    }

    @Test
    public void test04593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04593");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f", "HI!                                 \\U000D                                 hi!              ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04594");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\\');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(shortArray5, '3');
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1a0a0a10a-1" + "'", str11, "-1a0a0a10a-1");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1\\0\\0\\10\\-1" + "'", str13, "-1\\0\\0\\10\\-1");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-130303103-1" + "'", str15, "-130303103-1");
    }

    @Test
    public void test04595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04595");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left(" \n\000\n#\n\n100", (-9));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04596");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue('0');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test04597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04597");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, "65533\r65533\r4\r4\r65533\r", (int) 'I', 22);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test04598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04598");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", (java.lang.CharSequence) "13.0A1.0");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.41d + "'", double2 == 0.41d);
    }

    @Test
    public void test04599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04599");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;", "           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", 70);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 531");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04600");
        java.lang.CharSequence charSequence2 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("aI I#I4IaI#", charSequence2, (java.lang.CharSequence[]) strArray6);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6, 'H', (int) ' ', (int) (byte) 0);
        int int14 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str7, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HI!" + "'", str8, "HI!");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "aI I#I4IaI#" + "'", str9, "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
    }

    @Test
    public void test04601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04601");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", 6, (int) '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04602");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("!HI4300U\\hi!", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!HI4300U\\hi!" + "'", str2, "!HI4300U\\hi!");
    }

    @Test
    public void test04603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04603");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\ufffdD\001\ufffd\ufffd\000\\U0034", (java.lang.CharSequence) "i");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04604");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0" + "'", str1, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0");
    }

    @Test
    public void test04605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04605");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("65533H100H1H65533H655", 51, '!');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + "'", str3, "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Test
    public void test04606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04606");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray9, 'a');
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "...", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "aa a#a4aaa#" + "'", str13, "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test04607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04607");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("             \0010034\001              ", "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [L...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04608");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", "AHI!AAHI!AAHI!AAHI!AAH...", "\\u0020");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04609");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", '\\');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04610");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 57, 55, 52, 49, 48, 52, 52, 49, 48, 53, 52, 51, 51, 52, 57, 55 });
    }

    @Test
    public void test04611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04611");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", 18, (-96));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04612");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) " \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04613");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test04614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04614");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("-1 100 1 -1 -1 0003416106-16106-161");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1 100 1 -1 -1 0003416106-16106-161" + "'", str1, "-1 100 1 -1 -1 0003416106-16106-161");
    }

    @Test
    public void test04615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04615");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "100 1 1", (java.lang.CharSequence) "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04616");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("-", (-13));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04617");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "\\u0000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04618");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04619");
        char[] charArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "0000000000000000000000000000000000000000000000000000000000000000000000000000000", charArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04620");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('I');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04621");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "141004100410", "\\u0061AAAAAAAAAA\\u0061");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u" + "'", str3, "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
    }

    @Test
    public void test04622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04622");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "1", ".", "0", " ", "72", ".", "0", " ", "0", ".", "0", " ", "-", "13", ".", "0", " ", "101", ".", "0" });
    }

    @Test
    public void test04623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04623");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("                                                   \r                                                    -140404104-1", '6');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6                                                   \r                                                    -140404104-16" + "'", str2, "6                                                   \r                                                    -140404104-16");
    }

    @Test
    public void test04624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04624");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "410-141004100410-141004100410HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04625");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0#72.0#0.0#-13.0#101.0");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "32.0\\1.0\\100.0", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1.0#72.0#0.0#-13.0#101.0" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04626");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("!IH!IH!IH!", (-69));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04627");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("10HI!410041004HI!-14!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 39);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04628");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!-141...#", (java.lang.CharSequence) "HI\\u0023", (-8));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04629");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04630");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("                                 D000U\\                                 ", "HI!\001hi!\001\001\001\001HI!", "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                 D000U\\                                 " + "'", str3, "                                 D000U\\                                 ");
    }

    @Test
    public void test04631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04631");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'I');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '!');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0I1.0I100.0" + "'", str7, "32.0I1.0I100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0!1.0!100.0" + "'", str9, "32.0!1.0!100.0");
    }

    @Test
    public void test04632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04632");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 31);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04633");
        // The following exception was thrown during execution in test generation
        try {
            char char1 = org.apache.commons.lang3.CharUtils.toChar("");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The String must not be empty");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04634");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04635");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452", 306);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452" + "'", str2, "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
    }

    @Test
    public void test04636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04636");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("                                          HI\001HI!\001                                           ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                          hi\001hi!\001                                           " + "'", str1, "                                          hi\001hi!\001                                           ");
    }

    @Test
    public void test04637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04637");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", (-578));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str2, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test04638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04638");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'h');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(shortArray5, '1', 71, (-28));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'A', (int) '4', (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 54");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1h0h0h10h-1" + "'", str9, "-1h0h0h10h-1");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test04639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04639");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('H', (-9));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-9) + "'", int2 == (-9));
    }

    @Test
    public void test04640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04640");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "IH!IH!IH!!i!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 12 + "'", int1 == 12);
    }

    @Test
    public void test04641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04641");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-71) + "'", int2 == (-71));
    }

    @Test
    public void test04642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04642");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "65533\r65533\r4\r4\r65533\r", (-50));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04643");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa", 12);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04644");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4');
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray2, '0');
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!a" + "'", str4, "ahi!a");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "9741044105433497" + "'", str6, "9741044105433497");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ahi!a" + "'", str8, "ahi!a");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "97 104 105 33 97" + "'", str10, "97 104 105 33 97");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "9701040105033097" + "'", str12, "9701040105033097");
    }

    @Test
    public void test04645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04645");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("-1#100#1#-1#-1#0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1#100#1#-1#-1#0" + "'", str1, "-1#100#1#-1#-1#0");
    }

    @Test
    public void test04646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04646");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "-1.0\\10.0\\0.0", (java.lang.CharSequence) "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r", (-8));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04647");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 101);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str2, "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test04648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04648");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("-141004100410", "6553391009196553396553390");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6553391009196553396553390-1410041004106553391009196553396553390" + "'", str2, "6553391009196553396553390-1410041004106553391009196553396553390");
    }

    @Test
    public void test04649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04649");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("10h0h-1h0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10h0h-1h" + "'", str1, "10h0h-1h");
    }

    @Test
    public void test04650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04650");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("                                                                                         aa a#a4aaa#", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aa a#a4aaa#" + "'", str2, "aa a#a4aaa#");
    }

    @Test
    public void test04651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04651");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("\\u0049", "a", 0);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0049" });
    }

    @Test
    public void test04652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04652");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "h", (java.lang.CharSequence) "HI!                                 \\U000D                                 hi!              ", 4);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04653");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("3ava3", 111);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3ava3                                                                                                          " + "'", str2, "3ava3                                                                                                          ");
    }

    @Test
    public void test04654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04654");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'a', (int) '0', (-9));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\\', 25, 71);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 71");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test04655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04655");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D" + "'", str2, "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D");
    }

    @Test
    public void test04656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04656");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\n\n\n\n\n\n\n\n\n\n" + "'", str1, "\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test04657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04657");
        int int3 = org.apache.commons.lang3.StringUtils.compare("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020", "\\u0001", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-47) + "'", int3 == (-47));
    }

    @Test
    public void test04658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04658");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("", "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04659");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('H', 71);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH" + "'", str2, "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
    }

    @Test
    public void test04660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04660");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" });
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04661");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.", (java.lang.CharSequence) "!ihHI\\u0034!ih");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04662");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "hi", (java.lang.CharSequence) "HI", (int) '\r');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test04663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04663");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('\\');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04664");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049", "HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str2, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
    }

    @Test
    public void test04665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04665");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("h-1.0\00010.0\0000.0", "-1 100 1 -1 -1 0003416106-16106-161");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1 100 1 -1 -1 0003416106-16106-161" + "'", str2, "-1 100 1 -1 -1 0003416106-16106-161");
    }

    @Test
    public void test04666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04666");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H", "\\HI\001HI!\\");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H" });
    }

    @Test
    public void test04667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04667");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'f', (int) (short) 100, (int) (byte) -1);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray5, '1');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(longArray5, '\000', (int) '0', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 35");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "101-115211132" + "'", str17, "101-115211132");
    }

    @Test
    public void test04668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04668");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test04669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04669");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "65533h100h1h65533h65533h0", (java.lang.CharSequence) "0001", 91);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 22 + "'", int3 == 22);
    }

    @Test
    public void test04670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04670");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str1, "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test04671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04671");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IH!IH!IH!!", "\\u0048", (int) '1');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "IH!IH!IH!!" });
    }

    @Test
    public void test04672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04672");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("100\n10\n100\n0", '3');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3100\n10\n100\n03" + "'", str2, "3100\n10\n100\n03");
    }

    @Test
    public void test04673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04673");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("", 24);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04674");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("", 'a');
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04675");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", 755);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str2, "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test04676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04676");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A" + "'", str1, "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A");
    }

    @Test
    public void test04677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04677");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000.0" + "'", str1, "-1.0\00010.0\0000.0");
    }

    @Test
    public void test04678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04678");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '!', (int) (short) 10, (-69));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(floatArray3, '1', 27, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 10");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test04679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04679");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", 'H');
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "!" });
    }

    @Test
    public void test04680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04680");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\ufffdD\001\ufffd\ufffd\000\\U0034", (java.lang.CharSequence) "65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04681");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("", (int) 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04682");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", (java.lang.CharSequence) "\0010034\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04683");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "!ih\\U0034IH!I", (java.lang.CharSequence) "100\n1\n1100\n1\n1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04684");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'f', (int) (short) 100, (int) (byte) -1);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray5, '1');
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(longArray5, '1', 0, (-40));
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "101-115211132" + "'", str17, "101-115211132");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test04685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04685");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("va.lang.String;class [Ljava.lang.String;class [Ljava", "1.0I72.0I0.0I-13.0I101.0");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "va", "lang", "String;class [Ljava", "lang", "String;class [Ljava" });
    }

    @Test
    public void test04686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04686");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("-1a0a0a10a-1", (-96));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1a0a0a10a-1" + "'", str2, "-1a0a0a10a-1");
    }

    @Test
    public void test04687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04687");
        int int2 = org.apache.commons.lang3.StringUtils.compare("HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 39 + "'", int2 == 39);
    }

    @Test
    public void test04688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04688");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!" + "'", str1, "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!");
    }

    @Test
    public void test04689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04689");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", (-59));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04690");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 579);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04691");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6, "\\u0034");
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.CharSequence) "aHI!hi!HI!\\u0034", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HI\\u0034" + "'", str8, "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a" + "'", str10, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
    }

    @Test
    public void test04692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04692");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("9I!hi!9I!                                                               ", 63);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04693");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("-140404104-1", 'A');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-140404104-1" });
    }

    @Test
    public void test04694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04694");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "h", (java.lang.CharSequence) "-1f1f0f10", (-32));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04695");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "\\u005c");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04696");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "1.0I72.0I0.0I-13.0I101.0", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04697");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("-1\001100\0011\001-1\001-1\0010", 11);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0\0011\001-1\001-1\0010-1\00110" + "'", str2, "0\0011\001-1\001-1\0010-1\00110");
    }

    @Test
    public void test04698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04698");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals(charSequence0, (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04699");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4-----0.101#0.31-#0.0#0.27#0.1----4" + "'", str1, "4-----0.101#0.31-#0.0#0.27#0.1----4");
    }

    @Test
    public void test04700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04700");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", 72, 85);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan" + "'", str3, "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan");
    }

    @Test
    public void test04701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04701");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI! hi!    HI!", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04702");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("\\u0066");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U0066" + "'", str1, "\\U0066");
    }

    @Test
    public void test04703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04703");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("a\n \n#\n4\na\n#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "A\n \n#\n4\nA\n#" + "'", str1, "A\n \n#\n4\nA\n#");
    }

    @Test
    public void test04704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04704");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a" + "'", str1, "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
    }

    @Test
    public void test04705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04705");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat(' ', 52);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test04706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04706");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04707");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "4-----0.101#0.31-#0.0#0.27#0.1----4", (java.lang.CharSequence) "ava");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04708");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("                     \\u000d                     ", 369, '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     " + "'", str3, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ");
    }

    @Test
    public void test04709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04709");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (-47));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04710");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("------", 'I');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "------" + "'", str2, "------");
    }

    @Test
    public void test04711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04711");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "6553391009196553396553390-1410041004106553391009196553396553390");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04712");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI", (-43));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "             u0034                       HI" + "'", str2, "             u0034                       HI");
    }

    @Test
    public void test04713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04713");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", "!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-" + "'", str2, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-");
    }

    @Test
    public void test04714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04714");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", 111, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    " + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ");
    }

    @Test
    public void test04715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04715");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "-1A0A0A10A-1", (java.lang.CharSequence) "101000019741044105433497");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04716");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04717");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence) "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04718");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0000fu0034", (java.lang.CharSequence) "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04719");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04720");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0", 48);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04721");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04722");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ", "1.0#72.0#0.0#-13.0#101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                " + "'", str2, "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ");
    }

    @Test
    public void test04723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04723");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI", charArray10);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "aa a#a4aaa#" + "'", str15, "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test04724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04724");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04725");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("\\U0068", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0068" + "'", str2, "\\U0068");
    }

    @Test
    public void test04726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04726");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!" + "'", str1, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
    }

    @Test
    public void test04727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04727");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'H' + "'", char1 == 'H');
    }

    @Test
    public void test04728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04728");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!", (java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04729");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!" + "'", str2, "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!");
    }

    @Test
    public void test04730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04730");
        char[] charArray1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\u0039", charArray1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04731");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04732");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4');
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray2, '0', 65, (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 49");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!a" + "'", str4, "ahi!a");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "9741044105433497" + "'", str6, "9741044105433497");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ahi!a" + "'", str8, "ahi!a");
    }

    @Test
    public void test04733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04733");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("             \0010034\001              ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "             \0010034\001              " + "'", str1, "             \0010034\001              ");
    }

    @Test
    public void test04734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04734");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553", "0000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553" + "'", str2, "65533\r4\r4\r65533\r65533\r65533\r4\r4\r655class [Ljava.lang.String;class [I65533\r4\r4\r65533\r65533\r65533\r4\r4\r6553");
    }

    @Test
    public void test04735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04735");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str1, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test04736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04736");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("\r", "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", (int) 'f', 5);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI" + "'", str4, "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
    }

    @Test
    public void test04737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04737");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.stripAll(strArray4, "                     \\u000d                     ");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str5, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HI!" + "'", str8, "HI!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test04738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04738");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("                                                   u0034                                                    ", '6');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6                                                   u0034                                                    6" + "'", str2, "6                                                   u0034                                                    6");
    }

    @Test
    public void test04739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04739");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("", "65533100165533655330", "                                                   \r                                                    -140404104-1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04740");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("F");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "F" + "'", str1, "F");
    }

    @Test
    public void test04741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04741");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('H');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04742");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "\\u0000                                                   u0034", (java.lang.CharSequence) "aa a#a4aaa#", (-18));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04743");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("!ih", "          ", 5);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "\\u0048", (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "!ih" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04744");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI! hi! HI!" + "'", str1, "HI! hi! HI!");
    }

    @Test
    public void test04745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04745");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class", '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04746");
        double[] doubleArray2 = new double[] { '\r', (-72) };
        double[] doubleArray5 = new double[] { '\r', (-72) };
        double[] doubleArray8 = new double[] { '\r', (-72) };
        double[] doubleArray11 = new double[] { '\r', (-72) };
        double[][] doubleArray12 = new double[][] { doubleArray2, doubleArray5, doubleArray8, doubleArray11 };
        double[] doubleArray15 = new double[] { '\r', (-72) };
        double[] doubleArray18 = new double[] { '\r', (-72) };
        double[] doubleArray21 = new double[] { '\r', (-72) };
        double[] doubleArray24 = new double[] { '\r', (-72) };
        double[][] doubleArray25 = new double[][] { doubleArray15, doubleArray18, doubleArray21, doubleArray24 };
        double[] doubleArray28 = new double[] { '\r', (-72) };
        double[] doubleArray31 = new double[] { '\r', (-72) };
        double[] doubleArray34 = new double[] { '\r', (-72) };
        double[] doubleArray37 = new double[] { '\r', (-72) };
        double[][] doubleArray38 = new double[][] { doubleArray28, doubleArray31, doubleArray34, doubleArray37 };
        double[] doubleArray41 = new double[] { '\r', (-72) };
        double[] doubleArray44 = new double[] { '\r', (-72) };
        double[] doubleArray47 = new double[] { '\r', (-72) };
        double[] doubleArray50 = new double[] { '\r', (-72) };
        double[][] doubleArray51 = new double[][] { doubleArray41, doubleArray44, doubleArray47, doubleArray50 };
        double[] doubleArray54 = new double[] { '\r', (-72) };
        double[] doubleArray57 = new double[] { '\r', (-72) };
        double[] doubleArray60 = new double[] { '\r', (-72) };
        double[] doubleArray63 = new double[] { '\r', (-72) };
        double[][] doubleArray64 = new double[][] { doubleArray54, doubleArray57, doubleArray60, doubleArray63 };
        double[][][] doubleArray65 = new double[][][] { doubleArray12, doubleArray25, doubleArray38, doubleArray51, doubleArray64 };
        java.lang.String str66 = org.apache.commons.lang3.StringUtils.join(doubleArray65);
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray21);
        org.junit.Assert.assertArrayEquals(doubleArray21, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray24);
        org.junit.Assert.assertArrayEquals(doubleArray24, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray25);
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray31);
        org.junit.Assert.assertArrayEquals(doubleArray31, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertArrayEquals(doubleArray37, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertNotNull(doubleArray41);
        org.junit.Assert.assertArrayEquals(doubleArray41, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray44);
        org.junit.Assert.assertArrayEquals(doubleArray44, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray47);
        org.junit.Assert.assertArrayEquals(doubleArray47, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray50);
        org.junit.Assert.assertArrayEquals(doubleArray50, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray51);
        org.junit.Assert.assertNotNull(doubleArray54);
        org.junit.Assert.assertArrayEquals(doubleArray54, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray57);
        org.junit.Assert.assertArrayEquals(doubleArray57, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray60);
        org.junit.Assert.assertArrayEquals(doubleArray60, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray63);
        org.junit.Assert.assertArrayEquals(doubleArray63, new double[] { 13.0d, (-72.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray64);
        org.junit.Assert.assertNotNull(doubleArray65);
    }

    @Test
    public void test04747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04747");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test04748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04748");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("-1h0h0h10h-1", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4', (-31), (-50));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -31");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 45, (byte) 49, (byte) 104, (byte) 48, (byte) 104, (byte) 48, (byte) 104, (byte) 49, (byte) 48, (byte) 104, (byte) 45, (byte) 49 });
    }

    @Test
    public void test04749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04749");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("", "HI!hi!HI!                                                               ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04750");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\\u0061AAAAAAAAAA\\u0061", (java.lang.CharSequence) "!ih", 332);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04751");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap(" \000#\n", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a \000#\na" + "'", str2, "a \000#\na");
    }

    @Test
    public void test04752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04752");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("-1.0\00010.0\0000.");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000." + "'", str1, "-1.0\00010.0\0000.");
    }

    @Test
    public void test04753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04753");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'f');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0066" + "'", str1, "\\u0066");
    }

    @Test
    public void test04754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04754");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("", 9, (-49));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04755");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10a0a-1a0" + "'", str1, "10a0a-1a0");
    }

    @Test
    public void test04756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04756");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04757");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("             u0034                       HI", 8);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "             u0034                       HI" + "'", str2, "             u0034                       HI");
    }

    @Test
    public void test04758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04758");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("3ava3", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3ava3" + "'", str2, "3ava3");
    }

    @Test
    public void test04759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04759");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray4, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray4, '-');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray4, 'H', 86, 41);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 41");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1-100-100-10" + "'", str8, "-1-100-100-10");
    }

    @Test
    public void test04760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04760");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1", (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04761");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, 'a', (int) (byte) 100, (-1));
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray2, '!');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray2, '-');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "100 10 100 0");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: 100 10 100 0");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "97!104!105!33!97" + "'", str8, "97!104!105!33!97");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "97-104-105-33-97" + "'", str10, "97-104-105-33-97");
    }

    @Test
    public void test04762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04762");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 47 + "'", int2 == 47);
    }

    @Test
    public void test04763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04763");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'I', (-12), (-72));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -12");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test04764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04764");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "va.lang.String;class [Ljava.lang.String;class [Ljava");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 51??va.lang.String;class [Ljava.lang.String;class [Ljava??                                                   ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04765");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "141004100410", (java.lang.CharSequence) "141004100410");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04766");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, 'h');
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "a0 0#040a0#", (java.lang.CharSequence[]) strArray4);
        int int8 = org.apache.commons.lang3.StringUtils.lastIndexOfAny(charSequence1, (java.lang.CharSequence[]) strArray4);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "a", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI!" + "'", str6, "HI!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test04767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04767");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "65533#100#1#65533#65533#0", "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04768");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test04769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04769");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", (java.lang.CharSequence) "65533\r \000#\n\r \000#\n\r65533\r65533\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04770");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("aI I#I4IaI", '1');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "aI I#I4IaI" });
    }

    @Test
    public void test04771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04771");
        java.lang.String[] strArray6 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "");
        int int9 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test04772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04772");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04773");
        char[] charArray3 = new char[] { ' ' };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray3, 'a');
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray3);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) " \000#\n", charArray3);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(charArray3, 'H');
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + " " + "'", str5, " ");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + " " + "'", str9, " ");
    }

    @Test
    public void test04774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04774");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '\001', (-17), 41);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -17");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "10\\-1\\52\\1\\32" + "'", str15, "10\\-1\\52\\1\\32");
    }

    @Test
    public void test04775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04775");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "6");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04776");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("class [Ljava.lang.Strin------class [Ljava.lang.Strin", "6553391009196553396553390");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04777");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04778");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A", "class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str3, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test04779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04779");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\U002332.0\r1.0\r100.0", (java.lang.CharSequence) "               HI                              HI                              HI 32.0#1.0#100.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04780");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) " -\000-#-\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04781");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("999999999999999999999999999999914040410491999999999999999999999999999999034999999999999999999999999999999914040410491999999999999999999999999999999", "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", 56);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999" + "'", str3, "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999");
    }

    @Test
    public void test04782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04782");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04783");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "10aaaaaaaaaa", (java.lang.CharSequence) "...", (int) '6');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 12 + "'", int3 == 12);
    }

    @Test
    public void test04784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04784");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '1');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 1 + "'", int1 == 1);
    }

    @Test
    public void test04785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04785");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("HI");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI" + "'", str1, "HI");
    }

    @Test
    public void test04786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04786");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-1\001100\0011\001-1\001-1\0010", (-12));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04787");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04788");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\\', (-72));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-72) + "'", int2 == (-72));
    }

    @Test
    public void test04789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04789");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("HI", "HI!\rhi!\r\r\r\rHI!", (-4), (-25));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HI!\rhi!\r\r\r\rHI!HI" + "'", str4, "HI!\rhi!\r\r\r\rHI!HI");
    }

    @Test
    public void test04790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04790");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '4', (int) 'I', 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray5, 'f', (-21), 79);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -21");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test04791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04791");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test04792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04792");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("", 72);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04793");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "a \000#\na", (java.lang.CharSequence) "-1.0\n10.0\n0.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04794");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\\u002332.0\r1.0\r100.0", "                                 D000U\\                                 ", "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u002332.0\r1.0\r100.0" + "'", str3, "\\u002332.0\r1.0\r100.0");
    }

    @Test
    public void test04795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04795");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("#-1\001100\0011\001-1\001-1\0010#", 45);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#-1\001100\0011\001-1\001-1\0010#" + "'", str2, "#-1\001100\0011\001-1\001-1\0010#");
    }

    @Test
    public void test04796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04796");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04797");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "1h10h-1h10h-1h1", (java.lang.CharSequence) "10H0H-1H0");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "1h10h-1h10h-1h1" + "'", charSequence2, "1h10h-1h10h-1h1");
    }

    @Test
    public void test04798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04798");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "34IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u", (java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", 13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04799");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("034", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 034 " + "'", str2, " 034 ");
    }

    @Test
    public void test04800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04800");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "aaaaaaaaaaaaa", (java.lang.CharSequence) "41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04801");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "f", 45);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04802");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\!");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("1 100 1 -1 -1 0                                   ", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = org.apache.commons.lang3.StringUtils.replaceEach("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", strArray2, strArray6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 3");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\!" });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "1 1", " 1 -1 -1 ", "                                   " });
    }

    @Test
    public void test04803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04803");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "               HI               ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04804");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "!ah h#h4hah#", (java.lang.CharSequence) "\\u0061AAAAAAAAAA\\u0061");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04805");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("----1.0#72.0#0.0#-13.0#101.0-----");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "----1.0#72.0#0.0#-13.0#101.0-----" + "'", str1, "----1.0#72.0#0.0#-13.0#101.0-----");
    }

    @Test
    public void test04806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04806");
        int int3 = org.apache.commons.lang3.StringUtils.compare("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-44) + "'", int3 == (-44));
    }

    @Test
    public void test04807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04807");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "a \000#\na", (java.lang.CharSequence) "10HI!410041004HI!-14!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a \000#\na" + "'", charSequence2, "a \000#\na");
    }

    @Test
    public void test04808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04808");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04809");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", " 105033097  9701040 ", 54, 54);
// flaky "1) test04809(org.apache.commons.lang3.StringUtilsRandoopTest9)":         org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str4, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test04810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04810");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("97-104-105-33-97", 102);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97-104-105-33-97" + "'", str2, "97-104-105-33-97");
    }

    @Test
    public void test04811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04811");
        java.lang.CharSequence[] charSequenceArray5 = new java.lang.CharSequence[] { "HI!", "\\u0023" };
        boolean boolean6 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "HI\\u0034", charSequenceArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.prependIfMissing("\\u0020", (java.lang.CharSequence) "HI\001HIH\001", charSequenceArray5);
        org.junit.Assert.assertNotNull(charSequenceArray5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI\001HIH\001\\u0020" + "'", str7, "HI\001HIH\001\\u0020");
    }

    @Test
    public void test04812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04812");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "aH H#H4HaH#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04813");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04814");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", 51);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0" + "'", str2, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
    }

    @Test
    public void test04815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04815");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04816");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence) "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 6);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04817");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("", (-40), '3');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04818");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("65533\r100\r1\r65533\r65533\r0\\u0034", 13);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r0\\u003465533\r100\r1\r65533\r" + "'", str2, "65533\r0\\u003465533\r100\r1\r65533\r");
    }

    @Test
    public void test04819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04819");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "HI!-141...", (-39));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04820");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("10!-1!52!1!32", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10!-1!52!1!32" + "'", str2, "10!-1!52!1!32");
    }

    @Test
    public void test04821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04821");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "1 100 1 -1 -1 0                                   ", 72, (-32));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04822");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04823");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "ava", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-1.0I10.0I0.0", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test04824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04824");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4" + "'", str1, "4");
    }

    @Test
    public void test04825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04825");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("65533h100h1h65533h65533h0", "48a48a51a52a65533a100a1a65533a65533a0a92a117");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533h100h1h65533h65533h0" });
    }

    @Test
    public void test04826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04826");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "a   # 4 a #", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a", (int) 'A');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04827");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'A', 11, 0);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test04828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04828");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("10aaaaaaaaaa", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04829");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("9701040105033097", "3ava3                                                                                                          ", (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9701040105033097" + "'", str3, "9701040105033097");
    }

    @Test
    public void test04830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04830");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("97-104-105-33-97", 332);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            " + "'", str2, "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ");
    }

    @Test
    public void test04831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04831");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "655", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04832");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "a\n \n#\n4\na\n#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04833");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\\u0000fu0034", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\\' + "'", char2 == '\\');
    }

    @Test
    public void test04834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04834");
        float[] floatArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(floatArray0, 'f', 69, 59);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test04835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04835");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", "-52-110101101-1");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: -52-110101101-1");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04836");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray10);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\nAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!\nAAAAAAAAAAH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!4HH4HI!\n", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test04837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04837");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('A');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04838");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04839");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497", 41);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04840");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '!', 302, 57);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 57");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test04841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04841");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 266 + "'", int1 == 266);
    }

    @Test
    public void test04842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04842");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray9);
        java.lang.CharSequence charSequence13 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray9);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ", (java.lang.CharSequence[]) strArray9);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "...", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + charSequence13 + "' != '" + "HI!" + "'", charSequence13, "HI!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!" + "'", str14, "HI!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff" + "'", str15, "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test04843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04843");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("HI4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI4" + "'", str1, "HI4");
    }

    @Test
    public void test04844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04844");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("10aaaaaaaaaa", "", "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10aaaaaaaaaa" + "'", str3, "10aaaaaaaaaa");
    }

    @Test
    public void test04845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04845");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) 'a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04846");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaa" + "'", str1, "aaaaaaaaaa");
    }

    @Test
    public void test04847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04847");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("HI\001HIH\001\\u0020", "0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04848");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance(charSequence0, (java.lang.CharSequence) "6553391009196553396553390", (-31));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04849");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("1h10h-1h10h-1h1", "-1h100h1h-1h-1h0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1h10h-1h10h-1h1" + "'", str2, "1h10h-1h10h-1h1");
    }

    @Test
    public void test04850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04850");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center(" \n\000\n#\n\n", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "  \n\000\n#\n\n  " + "'", str2, "  \n\000\n#\n\n  ");
    }

    @Test
    public void test04851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04851");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("#a4#a", "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-22) + "'", int2 == (-22));
    }

    @Test
    public void test04852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04852");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) " \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04853");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "10aaaaaaaaaa", (java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04854");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("f", (int) '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04855");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("023002300230023002300234");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "023002300230023002300234" + "'", str1, "023002300230023002300234");
    }

    @Test
    public void test04856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04856");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'I');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'f');
        java.nio.charset.Charset charset17 = null;
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset17);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.toString(byteArray6, "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1 100 1 -1 -1 0" + "'", str10, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1I100I1I-1I-1I0" + "'", str12, "-1I100I1I-1I-1I0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1h100h1h-1h-1h0" + "'", str14, "-1h100h1h-1h-1h0");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "-1f100f1f-1f-1f0" + "'", str16, "-1f100f1f-1f-1f0");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str18, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test04857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04857");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     " + "'", str1, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ");
    }

    @Test
    public void test04858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04858");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666", 'f');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f" + "'", str2, "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f");
    }

    @Test
    public void test04859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04859");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", 41);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04860");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4" + "'", str2, "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4");
    }

    @Test
    public void test04861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04861");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!", "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!" + "'", str2, "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!");
    }

    @Test
    public void test04862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04862");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\n', 3, (-44));
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '1', (int) (short) 0, 5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 5");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test04863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04863");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "1 100 1 -1 -1 0003416106-16106-161-");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04864");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" });
    }

    @Test
    public void test04865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04865");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "-1.0010.000.0", (java.lang.CharSequence) "\\u0031");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "-1.0010.000.0" + "'", charSequence2, "-1.0010.000.0");
    }

    @Test
    public void test04866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04866");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\U002332.0\r1.0\r100.0", 43);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04867");
        int[] intArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(intArray0, 'h', 389, (int) '\001');
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test04868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04868");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int8 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray5, strArray7);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) " ", (java.lang.CharSequence[]) strArray7);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test04869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04869");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "9I!hi!9I!                                                               ", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04870");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", "i", (-25));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 2");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04871");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "01001", "-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04872");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "", 204);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str4, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04873");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("class [Ljava.lang.String;class [I", "\\U0066");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "class [Ljava.lang.String;class [I" });
    }

    @Test
    public void test04874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04874");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("-", "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", (int) '1');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 207");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04875");
        int int2 = org.apache.commons.lang3.StringUtils.compare("1004141", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 7 + "'", int2 == 7);
    }

    @Test
    public void test04876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04876");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'f', (int) (short) 100, (int) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '-', 71, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 35");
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
    public void test04877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04877");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 22, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04878");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('a', 59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test04879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04879");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("65533\r4\r4\r65533\r65533", "65533H100H1H65533H65533H0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r4\r4\r65533\r65533" + "'", str2, "\r4\r4\r65533\r65533");
    }

    @Test
    public void test04880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04880");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "HI! hi! HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04881");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("\0010034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0034" + "'", str1, "0034");
    }

    @Test
    public void test04882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04882");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04883");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex(51);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test04884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04884");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissing("fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", (java.lang.CharSequence) "100h10h100h0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f" + "'", str5, "100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f");
    }

    @Test
    public void test04885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04885");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '\n');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character ? is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04886");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("3ava3                                                                                                          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3ava3" + "'", str1, "3ava3");
    }

    @Test
    public void test04887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04887");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str1, "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test04888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04888");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0#72.0#0.0#-13.0#101.0");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "1.0#72.0#0.0#-13.0#101.0" });
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04889");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '\r', (int) (byte) 10, (int) 'I');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 73");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test04890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04890");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "\\u0000                                                   u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04891");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("1010000", 24);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1010000" + "'", str2, "1010000");
    }

    @Test
    public void test04892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04892");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence) "           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04893");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                 \\U000D                                 " + "'", str1, "                                 \\U000D                                 ");
    }

    @Test
    public void test04894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04894");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("-1.0\\10.0\\0.0", "\r-1\001100\0011\001-1\001-1\0010\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\\10.0\\0.0" + "'", str2, "-1.0\\10.0\\0.0");
    }

    @Test
    public void test04895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04895");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA444444444444444444HI!-141004100410HI!", "AHI!AAHI!AAHI!AAHI!AAH...");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04896");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("", (-27));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04897");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("                                                   \r                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test04898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04898");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "32.0\\1.0\\100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04899");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi", "100310310030");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04900");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04901");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("1.0\00010.0\0000.0", "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0\00010.0\0000.0" + "'", str2, "1.0\00010.0\0000.0");
    }

    @Test
    public void test04902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04902");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "9", 4);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04903");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04904");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("4979741044105433", (-2), "65533\r65533\r4\r4\r65533\r");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "4979741044105433" + "'", str3, "4979741044105433");
    }

    @Test
    public void test04905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04905");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("IH!IH!IH!!i!", 96, 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test04906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04906");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("\\u0049");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U0049" + "'", str1, "\\U0049");
    }

    @Test
    public void test04907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04907");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("#a4#a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#a4#a" + "'", str1, "#a4#a");
    }

    @Test
    public void test04908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04908");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("655", 104, "HI!\000h4hi!4hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4655HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4h" + "'", str3, "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4655HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4h");
    }

    @Test
    public void test04909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04909");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("!ih", '9');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '!' + "'", char2 == '!');
    }

    @Test
    public void test04910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04910");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("340", (java.lang.CharSequence) "100910910090", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "340100910910090" + "'", str3, "340100910910090");
    }

    @Test
    public void test04911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04911");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("\\U0034IH!I", "             \0010034\001              ", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test04912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04912");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("ahi!aahi!aahi!aahi!aah...", "-1.0610.060.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0610.060.0" + "'", str2, "-1.0610.060.0");
    }

    @Test
    public void test04913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04913");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 306, (int) 'H');
// flaky "2) test04913(org.apache.commons.lang3.StringUtilsRandoopTest9)":         org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str4, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test04914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04914");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023", (-48), "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u0061H!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test04915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04915");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test04916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04916");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\u0030", "13010");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04917");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04918");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1.0\\10.0\\0.0", (java.lang.CharSequence) "fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test04919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04919");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("h", "\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h" + "'", str2, "h");
    }

    @Test
    public void test04920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04920");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("", (int) '\r', "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0472.040.04" + "'", str3, "1.0472.040.04");
    }

    @Test
    public void test04921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04921");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("IH!IH!IH!!i!", " \000#");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test04922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04922");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", '3');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55" + "'", str2, "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
    }

    @Test
    public void test04923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04923");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0" + "'", str1, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
    }

    @Test
    public void test04924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04924");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'h');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character h is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04925");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.toString(byteArray0, "-1h0h0h10h-1");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: -1h0h0h10h-1");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04926");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (-44));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04927");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("", "1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1" + "'", str2, "1");
    }

    @Test
    public void test04928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04928");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04929");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", (java.lang.CharSequence) "1HI!\001hi!\001\001\001\001HI!1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04930");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "100\n10\n100\n0", 22);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test04931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04931");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "                                                   u0034                                                    ", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04932");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;", 85);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04933");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray5);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a#4a#", (java.lang.CharSequence[]) strArray5);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, '#', 204, (int) (byte) 0);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.joinWith("\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4", (java.lang.Object[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str6, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI!" + "'", str7, "HI!");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!" + "'", str13, "HI!");
    }

    @Test
    public void test04934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04934");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "!300U\\hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04935");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", 48, "0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str3, "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test04936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04936");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("65533\000#\000#6553365533");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\000#\000#6553365533" + "'", str1, "65533\000#\000#6553365533");
    }

    @Test
    public void test04937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04937");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("h4hi!4h", (-9), '6');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "h4hi!4h" + "'", str3, "h4hi!4h");
    }

    @Test
    public void test04938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04938");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("A\n \n#\n4\nA\n#", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a\n \n#\n4\na\n#" + "'", str2, "a\n \n#\n4\na\n#");
    }

    @Test
    public void test04939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04939");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\\');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(shortArray5, '9');
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1a0a0a10a-1" + "'", str11, "-1a0a0a10a-1");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1\\0\\0\\10\\-1" + "'", str13, "-1\\0\\0\\10\\-1");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-190909109-1" + "'", str15, "-190909109-1");
    }

    @Test
    public void test04940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04940");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith(charSequence0, (java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04941");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.Class<?> wildcardClass16 = strArray15.getClass();
        char[] charArray19 = new char[] {};
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.valueOf(charArray19);
        boolean boolean21 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray19);
        boolean boolean22 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray19);
        java.lang.Class<?> wildcardClass23 = charArray19.getClass();
        int[] intArray25 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str27 = org.apache.commons.lang3.StringUtils.join(intArray25, 'a');
        java.lang.Class<?> wildcardClass28 = intArray25.getClass();
        java.lang.String[] strArray38 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray40 = org.apache.commons.lang3.StringUtils.stripAll(strArray38, "");
        boolean boolean41 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray40);
        java.lang.String str42 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray40);
        java.lang.String str43 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray40);
        java.lang.String str47 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray40, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray49 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray50 = org.apache.commons.lang3.StringUtils.stripAll(strArray49);
        java.lang.String str51 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray40, strArray49);
        java.lang.Class<?> wildcardClass52 = strArray49.getClass();
        java.lang.String[] strArray60 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray62 = org.apache.commons.lang3.StringUtils.stripAll(strArray60, "");
        boolean boolean63 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray60);
        java.lang.Class<?> wildcardClass64 = strArray60.getClass();
        java.lang.invoke.TypeDescriptor[] typeDescriptorArray65 = new java.lang.invoke.TypeDescriptor[] { wildcardClass16, wildcardClass23, wildcardClass28, wildcardClass52, wildcardClass64 };
        java.lang.String str66 = org.apache.commons.lang3.StringUtils.join(typeDescriptorArray65);
        java.lang.String str70 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) typeDescriptorArray65, "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014", (int) (byte) 0, 10);
        java.lang.String str72 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) typeDescriptorArray65, "65533100165533655330");
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!" + "'", str13, "HI!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(wildcardClass16);
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] {});
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(wildcardClass23);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "65533a100a1a65533a65533a0" + "'", str27, "65533a100a1a65533a65533a0");
        org.junit.Assert.assertNotNull(wildcardClass28);
        org.junit.Assert.assertNotNull(strArray38);
        org.junit.Assert.assertArrayEquals(strArray38, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray40);
        org.junit.Assert.assertArrayEquals(strArray40, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "I!" + "'", str42, "I!");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "HI!" + "'", str43, "HI!");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "hi!\000\000\000\000HI!" + "'", str47, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray49);
        org.junit.Assert.assertArrayEquals(strArray49, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray50);
        org.junit.Assert.assertArrayEquals(strArray50, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str51, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertNotNull(wildcardClass52);
        org.junit.Assert.assertNotNull(strArray60);
        org.junit.Assert.assertArrayEquals(strArray60, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray62);
        org.junit.Assert.assertArrayEquals(strArray62, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(wildcardClass64);
        org.junit.Assert.assertNotNull(typeDescriptorArray65);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str66, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;" + "'", str70, "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;" + "'", str72, "class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;");
    }

    @Test
    public void test04942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04942");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ", 'h');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 " });
    }

    @Test
    public void test04943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04943");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("                                                   \r                                                   ", "\\U0066");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 1??\\U0066?? ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04944");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("                 #a\000 \000#\0004\000a\000                 ", "-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal octal escape sequence near index 11??-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!??           ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04945");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (int) '9');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04946");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("92\n85\n48\n48\n48\n68\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n1\n-17\n-65\n-67\n-17\n-65\n-67\n0\n92\n117\n48\n48\n51\n52\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n92\n85\n48\n48\n48\n68", 31);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04947");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '1');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\r');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test04948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04948");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("          ", 104, (-52));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04949");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("1.0I72.0I0.0I-13.0I101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0I72.0I0.0I-13.0I101.0" + "'", str1, "1.0I72.0I0.0I-13.0I101.0");
    }

    @Test
    public void test04950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04950");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "0.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04951");
        java.lang.String[] strArray2 = null;
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean8 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("a\000 \000#\0004\000a\000#", (java.lang.Object[]) strArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("----------------------HIHIHIHIHIHIHIHIHIHI", strArray2, strArray7);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.split("HI!", '\n');
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (java.lang.CharSequence[]) strArray15);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.replaceEach("68.0I-28.0I111.0I10.0", strArray2, strArray15);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\\u0068" + "'", str10, "\\u0068");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "----------------------HIHIHIHIHIHIHIHIHIHI" + "'", str11, "----------------------HIHIHIHIHIHIHIHIHIHI");
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "68.0I-28.0I111.0I10.0" + "'", str17, "68.0I-28.0I111.0I10.0");
    }

    @Test
    public void test04952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04952");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000", (-18), 86);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\000..." + "'", str3, "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\000...");
    }

    @Test
    public void test04953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04953");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str1, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test04954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04954");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
// flaky "3) test04954(org.apache.commons.lang3.StringUtilsRandoopTest9)":         org.junit.Assert.assertTrue("'" + int1 + "' != '" + 92 + "'", int1 == 92);
    }

    @Test
    public void test04955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04955");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("100\n1\n1100\n1\n1", "                                       \001\ufffd\ufffd\000\\u003", "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1\n1\n11\n1\n1" + "'", str3, "1\n1\n11\n1\n1");
    }

    @Test
    public void test04956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04956");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("\\u0023");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U0023" + "'", str1, "\\U0023");
    }

    @Test
    public void test04957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04957");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence) "4-----0.101#0.31-#0.0#0.27#0.1----4");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 115 + "'", int2 == 115);
    }

    @Test
    public void test04958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04958");
        int int2 = org.apache.commons.lang3.StringUtils.compare("-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 13 + "'", int2 == 13);
    }

    @Test
    public void test04959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04959");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", 30);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" + "'", str2, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
    }

    @Test
    public void test04960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04960");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp(" \n\000\n#\n\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " \n\000\n#\n" + "'", str1, " \n\000\n#\n");
    }

    @Test
    public void test04961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04961");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("-1 100 1 -1 -1 00034", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 45, (byte) 49, (byte) 32, (byte) 49, (byte) 48, (byte) 48, (byte) 32, (byte) 49, (byte) 32, (byte) 45, (byte) 49, (byte) 32, (byte) 45, (byte) 49, (byte) 32, (byte) 48, (byte) 48, (byte) 48, (byte) 51, (byte) 52 });
    }

    @Test
    public void test04962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04962");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, '\r');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, '\n');
        boolean boolean15 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "655", (java.lang.CharSequence[]) strArray8);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str12, "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!\nhi!\n\n\n\nHI!" + "'", str14, "HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test04963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04963");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("A\000 \000#\0004\000A\000#", "10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test04964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04964");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("32.0h1.0h100.0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test04965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04965");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "10", (java.lang.CharSequence) "4-----0.101#0.31-#0.0#0.27#0.1----4");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04966");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("32.0!1.0!100.0", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0!1.0!100.0" + "'", str2, "32.0!1.0!100.0");
    }

    @Test
    public void test04967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04967");
        char[] charArray12 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray12);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray12);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "a #4a#" + "'", str19, "a #4a#");
    }

    @Test
    public void test04968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04968");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\r', (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test04969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04969");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-11) + "'", int2 == (-11));
    }

    @Test
    public void test04970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04970");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0", "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "4.2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0" + "'", str3, "4.2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
    }

    @Test
    public void test04971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04971");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "-1\n1\n0\n10", (java.lang.CharSequence) "                                                   u0034                                                    ", 43);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04972");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", 96, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04973");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0", (java.lang.CharSequence) "          ...");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04974");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", 18);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04975");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533-100-1-65533-65533-0", (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence[]) strArray13);
        java.lang.String[] strArray18 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray18, '\n');
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.replaceEach("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", strArray13, strArray18);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.joinWith("1aI I#I4IaI1", (java.lang.Object[]) strArray13);
        boolean boolean23 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "65533-100-1-65533-65533-0" + "'", str16, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str21, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "HI!1aI I#I4IaI1hi!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!" + "'", str22, "HI!1aI I#I4IaI1hi!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test04976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04976");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!", (java.lang.CharSequence) "  \n\000\n#\n\n  ", 68);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04977");
        char[] charArray4 = new char[] { ' ' };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "a #4a#", charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + " " + "'", str6, " ");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test04978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04978");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("-71.0\r60.0\r33.0\r31.0\r60.0", "", "                                       \001\ufffd\ufffd\000\\u003");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04979");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("10 0 -1 0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10 0 -1 0" + "'", str2, "10 0 -1 0");
    }

    @Test
    public void test04980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04980");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("10f0f-1f0", "100 1 1");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 100 1 1");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04981");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#", (java.lang.CharSequence) "  \r                                                                                                     ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test04982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04982");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666", (int) '-');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test04983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04983");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "------");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04984");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\\HI\001HI!\\", "-1 100 1 -1 -1 00034", "\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\HI\001HI!\\" + "'", str3, "\\HI\001HI!\\");
    }

    @Test
    public void test04985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04985");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "                                                   U0034                                                    ", "1\n1\n11\n1\n1");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test04986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04986");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("#HI!-141...#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#HI!-141...#" + "'", str1, "#HI!-141...#");
    }

    @Test
    public void test04987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04987");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452" + "'", str1, "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
    }

    @Test
    public void test04988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04988");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test04989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04989");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("ah h#h4hah#\\u0020");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AH H#H4HAH#\\U0020" + "'", str1, "AH H#H4HAH#\\U0020");
    }

    @Test
    public void test04990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04990");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '5' + "'", char1 == '5');
    }

    @Test
    public void test04991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04991");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04992");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA");
// flaky "4) test04992(org.apache.commons.lang3.StringUtilsRandoopTest9)":         org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str1, "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test04993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04993");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test04994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04994");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "-71.0\r60.0\r33.0\r31.0\r60.0", 8, (-43));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 26");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04995");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
    }

    @Test
    public void test04996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04996");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("HI! hi!    HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hI! hi!    HI!" + "'", str1, "hI! hi!    HI!");
    }

    @Test
    public void test04997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04997");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", (java.lang.CharSequence) "-1.0\00010.0\0000.");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test04998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04998");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '9', (int) (short) 10, (-32));
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, ' ', 33, (-21));
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test04999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test04999");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test05000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest9.test05000");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("32.0\\1.0\\100.0", "\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n" + "'", str2, "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n");
    }
}
