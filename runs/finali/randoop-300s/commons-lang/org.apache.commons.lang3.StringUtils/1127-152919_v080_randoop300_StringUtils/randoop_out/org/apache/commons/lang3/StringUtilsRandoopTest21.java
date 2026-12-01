package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest21 {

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
    public void test10501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10501");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "1 100 1 -1 -1 0");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 15 + "'", int1 == 15);
    }

    @Test
    public void test10502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10502");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", "AH H#H4HAH#\\U0020", 579);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668" + "'", str4, "648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668");
    }

    @Test
    public void test10503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10503");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'h');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0068" + "'", str1, "\\u0068");
    }

    @Test
    public void test10504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10504");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", (-31));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                      \\U000DHI!" + "'", str2, "                      \\U000DHI!");
    }

    @Test
    public void test10505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10505");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI", (int) (short) 0, 82);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff..." + "'", str3, "fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff...");
    }

    @Test
    public void test10506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10506");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('f', (int) 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff" + "'", str2, "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff");
    }

    @Test
    public void test10507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10507");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("hi!", "I!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI", (int) '6');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "hi!" });
    }

    @Test
    public void test10508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10508");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("117I48aI51I52", (-70));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10509");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('5', (-47));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10510");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("68HI\\u0000", "65533\r \000#\n\r \000#\n\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "5533\r \000#\n\r \000#\n\r65533\r65533\r" + "'", str2, "5533\r \000#\n\r \000#\n\r65533\r65533\r");
    }

    @Test
    public void test10511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10511");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("aI I#I4IaI", "\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aI I#I4IaI" + "'", str2, "aI I#I4IaI");
    }

    @Test
    public void test10512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10512");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (int) '\n');
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray8 = null;
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.replaceEach("f-1-100-100-1", strArray4, strArray8);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\n", "\n" });
        org.junit.Assert.assertNull(charSequence5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "f-1-100-100-1" + "'", str9, "f-1-100-100-1");
    }

    @Test
    public void test10513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10513");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", "-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!" + "'", str2, "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!");
    }

    @Test
    public void test10514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10514");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray3);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, 'f', 0, (int) 'f');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "                                                                                            ", (-9), (-10));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -9");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ffff\rfff\rfffff" + "'", str8, "ffff\rfff\rfffff");
    }

    @Test
    public void test10515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10515");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 301 + "'", int1 == 301);
    }

    @Test
    public void test10516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10516");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000u0034hi!hi!hi!                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", (java.lang.CharSequence) "HI!\\U000D                             -1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10517");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence3 = null;
        java.lang.String[] strArray12 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "");
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray14);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray14);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray14);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray14);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.appendIfMissing("ahi!a", charSequence3, (java.lang.CharSequence[]) strArray14);
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence[]) strArray14);
        boolean boolean21 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence[]) strArray14);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "I!" + "'", str16, "I!");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "HI!" + "'", str17, "HI!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "ahi!a" + "'", str19, "ahi!a");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test10518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10518");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("-1a010a0a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1a010a0a" + "'", str1, "-1a010a0a");
    }

    @Test
    public void test10519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10519");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test10520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10520");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4" + "'", str1, "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4");
    }

    @Test
    public void test10521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10521");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'I');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'A');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0I1.0I100.0" + "'", str7, "32.0I1.0I100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0\0011.0\001100.0" + "'", str9, "32.0\0011.0\001100.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "32.0A1.0A100.0" + "'", str11, "32.0A1.0A100.0");
    }

    @Test
    public void test10522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10522");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "100 10 100 0", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 55 + "'", int3 == 55);
    }

    @Test
    public void test10523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10523");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "hih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!i65533\r100\r1\r65533\r65533\r0!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!" + "'", str2, "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!");
    }

    @Test
    public void test10524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10524");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("666-1\n1\n0\n10");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "666", "-", "1", "\n", "1", "\n", "0", "\n", "10" });
    }

    @Test
    public void test10525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10525");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10526");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 179 + "'", int2 == 179);
    }

    @Test
    public void test10527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10527");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10528");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "97 104 105 33 97", 79);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "10aaaaaaaaaa", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\001\ufffd\ufffd\000\\u", "", "", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test10529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10529");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("!hi!hi!hi!", '.', '6');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!hi!hi!hi!" + "'", str3, "!hi!hi!hi!");
    }

    @Test
    public void test10530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10530");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 97 + "'", int2 == 97);
    }

    @Test
    public void test10531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10531");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("", 'c');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10532");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("10\\-1\\52\\1\\32", (int) 'i');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                            10\\-1\\52\\1\\32" + "'", str2, "                                                                                            10\\-1\\52\\1\\32");
    }

    @Test
    public void test10533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10533");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("A\n \n#\n4\nA\n", "HI\001HIH\001\\u0020                                                        ", 0);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "A\n \n#\n4\nA\n" });
    }

    @Test
    public void test10534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10534");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("6                                                   \r                                                    -140404104-16", "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6                                                   \r                                                    -140404104-16" + "'", str2, "6                                                   \r                                                    -140404104-16");
    }

    @Test
    public void test10535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10535");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("         AA A#A4AAA#", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10536");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D-1.0\\10.0\\0.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D-1.0\\10.0\\0.0" + "'", str1, "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D-1.0\\10.0\\0.0");
    }

    @Test
    public void test10537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10537");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("class [Ljava.lang.String;class [I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [Ljava.lang.String;class [I" + "'", str1, "class [Ljava.lang.String;class [I");
    }

    @Test
    public void test10538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10538");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '9');
        org.junit.Assert.assertNotNull(intArray1);
// flaky "1) test10538(org.apache.commons.lang3.StringUtilsRandoopTest21)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "4599799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799291179489489519529655339100919655339655339099291179489489519529979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979929117948948951952965533910091965533965533909929117948948951952" + "'", str3, "4599799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799291179489489519529655339100919655339655339099291179489489519529979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979929117948948951952965533910091965533965533909929117948948951952");
    }

    @Test
    public void test10539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10539");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", "32.0I1.0I100.0", "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a" + "'", str3, "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
    }

    @Test
    public void test10540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10540");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "false1fals", (java.lang.CharSequence) "...HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r4444444HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...", 53);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10541");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("hi!5hi!5555hi!", "\\HI\001HI!\\");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi!5hi!5555hi!" });
    }

    @Test
    public void test10542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10542");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;", 69, "10H-1H52H1H32");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
    }

    @Test
    public void test10543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10543");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!aahi!aahi!aahi!aah...                                                   u0034                       hi" + "'", str1, "ahi!aahi!aahi!aahi!aah...                                                   u0034                       hi");
    }

    @Test
    public void test10544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10544");
        int int2 = org.apache.commons.lang3.CharUtils.compare('-', '5');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-8) + "'", int2 == (-8));
    }

    @Test
    public void test10545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10545");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("-------------------------------------------------------------------------------------------------");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, '#');
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "-------------------------------------------------------------------------------------------------" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-------------------------------------------------------------------------------------------------" + "'", str3, "-------------------------------------------------------------------------------------------------");
    }

    @Test
    public void test10546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10546");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("111111111111111111111111111111111111111111111", "", "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "111111111111111111111111111111111111111111111" + "'", str3, "111111111111111111111111111111111111111111111");
    }

    @Test
    public void test10547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10547");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("HI!hi!HI!                                                               ", '4');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "HI!hi!HI!                                                               " });
    }

    @Test
    public void test10548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10548");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase(charSequence0, (java.lang.CharSequence) "10a0a-1a099", (int) '\000');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10549");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("DaHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaD", "1.0 72.0 0.0 -13.0 101.0                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0 72.0 0.0 -13.0 101.0                                 DaHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaD1.0 72.0 0.0 -13.0 101.0                                 " + "'", str2, "1.0 72.0 0.0 -13.0 101.0                                 DaHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaD1.0 72.0 0.0 -13.0 101.0                                 ");
    }

    @Test
    public void test10550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10550");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray1);
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48" });
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48" + "'", charSequence2, "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48" + "'", str3, "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
    }

    @Test
    public void test10551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10551");
        char[] charArray6 = new char[] { 'I', '0', 'I', '!' };
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-32), charArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(charArray6, '\001');
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { 'I', '0', 'I', '!' });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 101 + "'", int7 == 101);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "I0I!" + "'", str8, "I0I!");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "I\0010\001I\001!" + "'", str10, "I\0010\001I\001!");
    }

    @Test
    public void test10552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10552");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "                                                                                            10\\-1\\52\\1\\32");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10553");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("!hi4300u\\hi!", '0');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!hi43u\\hi!" + "'", str2, "!hi43u\\hi!");
    }

    @Test
    public void test10554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10554");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!HI!HI!141004100410I!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence) " -\000-#-\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10555");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIhi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIHI!", "a\\ \\#\\4\\a\\#");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test10556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10556");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh", (java.lang.CharSequence) "1.0i72.0i0.0i-13.0i101.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 54 + "'", int2 == 54);
    }

    @Test
    public void test10557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10557");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("32.57.55.48.49.48.52.48.49.48.53.48.51.51.48.57.55.32", "100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f                                                   u0034                                                    100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", "1h10h-1h10h-1h1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "32.57.55.48.49.48.52.48.49.48.53.48.51.51.48.57.55.32" + "'", str3, "32.57.55.48.49.48.52.48.49.48.53.48.51.51.48.57.55.32");
    }

    @Test
    public void test10558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10558");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", (java.lang.CharSequence) "53100\n10\n100\n035");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10559");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("h", "          49 48 49 48 48 48 48 49 5");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h" + "'", str2, "h");
    }

    @Test
    public void test10560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10560");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("HI!hi!HI!aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaHI\001HI!\001", "\n0\n10666-1\n1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaHI\001HI!\001" + "'", str2, "HI!hi!HI!aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaHI\001HI!\001");
    }

    @Test
    public void test10561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10561");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("a #4a#", (-20));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#" + "'", str2, "a #4a#");
    }

    @Test
    public void test10562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10562");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("HI!\\U!!!D                                  \\U!!!DHI!\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!DHI!", (int) 'U');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\\U!!!D                                  \\U!!!DHI!\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!DHI!" + "'", str2, "HI!\\U!!!D                                  \\U!!!DHI!\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!DHI!");
    }

    @Test
    public void test10563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10563");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff...", "9I!hi!9I!                                                               ", "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff..." + "'", str3, "fffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff...");
    }

    @Test
    public void test10564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10564");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "aH H#H4HaH#", (java.lang.CharSequence) "6                                                   u\001\00134                                                    6");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10565");
        java.lang.String[] strArray1 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------", 10);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.replaceEach("HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", strArray1, strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str6, "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10566");
        int int3 = org.apache.commons.lang3.StringUtils.compare("13", "6553331003136553336553330", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-5) + "'", int3 == (-5));
    }

    @Test
    public void test10567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10567");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", 46);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10568");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI\001HI!", (java.lang.CharSequence) "97\\ \\104\\ \\105\\ \\33\\ \\97");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10569");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", "H84a23a94a54a23a94a54a23a94a23a84a84a94a23a94a54H");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.split("141004100410I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", '0');
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray9);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.prependIfMissing("\\u0000", (java.lang.CharSequence) "13", (java.lang.CharSequence[]) strArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "0001", (java.lang.CharSequence[]) strArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97", strArray3, strArray9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 13 vs 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "I!\\U000D                                 \001\ufffd\ufffd\000\\u00", "", "                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u00", "", "                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u00", "", "                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u00", "", "                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u00", "", "                                 \\U000D", "I!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "141", "41", "41", "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "13\\u0000" + "'", str11, "13\\u0000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test10570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10570");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A", (java.lang.CharSequence) "aH H#H4HaH#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10571");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "\\#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#", (int) '0');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!" + "'", str4, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
    }

    @Test
    public void test10572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10572");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("hi!", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "-1.0\r10.0\r0.0");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test10573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10573");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10574");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aI I#I4IaI", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 47 + "'", int2 == 47);
    }

    @Test
    public void test10575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10575");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("a4 4#444a4#", 52);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a4 4#444a4#" + "'", str2, "a4 4#444a4#");
    }

    @Test
    public void test10576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10576");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000CLASS[lJAVA.LANG.sTRING;CLASS[cCLASS[iCLASS[lJAVA");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test10577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10577");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "-1.0I10.0I0.0", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "-1.0I10.0I0.0" + "'", charSequence2, "-1.0I10.0I0.0");
    }

    @Test
    public void test10578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10578");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("65533a100a1a65533a65533a0");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray2);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, 'H');
        java.lang.Class<?> wildcardClass6 = strArray2.getClass();
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533", "a", "100", "a", "1", "a", "65533", "a", "65533", "a", "0" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533HaH100HaH1HaH65533HaH65533HaH0" + "'", str5, "65533HaH100HaH1HaH65533HaH65533HaH0");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test10579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10579");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("-1f100f1f-1f-1f0", 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10580");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "1 100 1 -1 -1 0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10581");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test10582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10582");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "6553391009196553396553390");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10583");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0034", "!ih!ih!ih!");
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "hi!", (java.lang.CharSequence[]) strArray4);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ", 54, (int) (byte) 10);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", (java.lang.CharSequence[]) strArray4);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test10584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10584");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\\u002d", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10585");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "h!-h4hhh4hhh4hhhi!-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hhhh!", (java.lang.CharSequence) "00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.36d + "'", double2 == 0.36d);
    }

    @Test
    public void test10586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10586");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000-------------------------------140404104-1------------------------------\000#\0004\000A\000#", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 144 + "'", int2 == 144);
    }

    @Test
    public void test10587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10587");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\000\\\ufffdd\001\ufffd\ufffd\000\\u1301\\\ufffdd\001\ufffd\ufffd\000\\u");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\000\\\ufffdd\001\ufffd\ufffd\000\\u1301\\\ufffdd\001\ufffd\ufffd\000\\u" + "'", str1, "\000\\\ufffdd\001\ufffd\ufffd\000\\u1301\\\ufffdd\001\ufffd\ufffd\000\\u");
    }

    @Test
    public void test10588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10588");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ', 5, 5);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "\\u0020");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: \\u0020");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test10589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10589");
        java.lang.String[] strArray1 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh", "1.0072.000.00-13.00101.0");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI4", (java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0", strArray1, strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hhhhhhhhhhhhhhhhhhhhh", "", "", "\000", "", "", "", "\000", "", "", "hhhhhhhhhhhhhhhhhhhhh" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0" + "'", str7, "1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0");
    }

    @Test
    public void test10590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10590");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10591");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("-1c0c0c10c-1", '#');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '-' + "'", char2 == '-');
    }

    @Test
    public void test10592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10592");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray9, 'a');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray9, 'h');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", charArray9);
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(charArray9, '\001', 42, 2);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "aa a#a4aaa#" + "'", str13, "aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "ah h#h4hah#" + "'", str15, "ah h#h4hah#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "a #4a#" + "'", str22, "a #4a#");
    }

    @Test
    public void test10593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10593");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("HI------", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI------" + "'", str2, "HI------");
    }

    @Test
    public void test10594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10594");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10595");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("class [Ljava.lang.Strin------class [Ljava.lang.Strin", '\r');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "class [Ljava.lang.Strin------class [Ljava.lang.Strin" + "'", str2, "class [Ljava.lang.Strin------class [Ljava.lang.Strin");
    }

    @Test
    public void test10596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10596");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("CLASS [LJAVA.LANG.STR", "32.0\n1.0\n100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10597");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) '#', 33);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test10598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10598");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("1#.#0#\000#10#.#0#\000#0#.#0", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 49, (byte) 35, (byte) 46, (byte) 35, (byte) 48, (byte) 35, (byte) 0, (byte) 35, (byte) 49, (byte) 48, (byte) 35, (byte) 46, (byte) 35, (byte) 48, (byte) 35, (byte) 0, (byte) 35, (byte) 48, (byte) 35, (byte) 46, (byte) 35, (byte) 48 });
    }

    @Test
    public void test10599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10599");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u" + "'", str2, "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
    }

    @Test
    public void test10600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10600");
        char char2 = org.apache.commons.lang3.CharUtils.toChar(" 939ava9339ava9339ava9339ava93109\n909\n9-919\n9039ava9339ava9339ava9339ava939 ", '4');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + ' ' + "'", char2 == ' ');
    }

    @Test
    public void test10601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10601");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("1.0472.040.04-13.04101.0");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int7 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\ufffdd\001\ufffd\ufffd\000", strArray3, strArray6);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray6);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "6553311001116553316553310", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0472.040.04-13.04101.0" });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test10602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10602");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '3');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, '3');
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-13100313-13-130" + "'", str14, "-13100313-13-130");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "-13100313-13-130" + "'", str16, "-13100313-13-130");
    }

    @Test
    public void test10603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10603");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaa", 97);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                             \\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaa                             " + "'", str2, "                             \\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaa                             ");
    }

    @Test
    public void test10604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10604");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("class-71.0a60.0a33.0a31.0a60.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "Class-71.0a60.0a33.0a31.0a60.0" + "'", str1, "Class-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test10605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10605");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4", (-2), 'A');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4" + "'", str3, "\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4");
    }

    @Test
    public void test10606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10606");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("034", "41004");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "034" + "'", str2, "034");
    }

    @Test
    public void test10607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10607");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("", "100\0011\0011", 216);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test10608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10608");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", (-35), " \000#\0004\000a\000023002300230023002300234    a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001" + "'", str3, "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
    }

    @Test
    public void test10609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10609");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test10610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10610");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("1.0472.040.04-13.04101.0");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int7 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\ufffdd\001\ufffd\ufffd\000", strArray3, strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray6);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray6);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.joinWith("0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4", (java.lang.Object[]) strArray6);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0472.040.04-13.04101.0" });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\\u0068" + "'", str10, "\\u0068");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "\\u0068" + "'", str12, "\\u0068");
    }

    @Test
    public void test10611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10611");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", "9741044105433497", 286);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test10612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10612");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, '6', 87, (-54));
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0h10.0h0.0" + "'", str7, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test10613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10613");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "a65533a65533a0100a165533a", (java.lang.CharSequence) "...4444444...");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10614");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10615");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("1.0472.040.04-13.04101.0");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int6 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\ufffdd\001\ufffd\ufffd\000", strArray2, strArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1.0472.040.04-13.04101.0" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str7, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test10616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10616");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\r');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', 91, 0);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'D', 0, 71);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 71");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\r10.0\r0.0" + "'", str7, "-1.0\r10.0\r0.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0I10.0I0.0" + "'", str13, "-1.0I10.0I0.0");
    }

    @Test
    public void test10617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10617");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("                                       32.0a1.0a100.0                                       ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                       32.0a1.0a100.0                                       " + "'", str1, "                                       32.0a1.0a100.0                                       ");
    }

    @Test
    public void test10618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10618");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH", "03100\n10\n100\n030", (-62));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH" });
    }

    @Test
    public void test10619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10619");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test10620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10620");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\000\000\000\000\000\000\000\000\000\000" });
    }

    @Test
    public void test10621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10621");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "\\U0034IH!I", (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004           ", (java.lang.CharSequence[]) strArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "iiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray5);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test10622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10622");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("111111111111111111111111111111111111111111111", "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ", 0);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test10623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10623");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("false\\false\\false", (int) 'A');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10624");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", 'a');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "023\\u0023\\u0023\\u0023\\u0023\\u0023\\u", "\000 \000#\0004\000", "\000#" });
    }

    @Test
    public void test10625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10625");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("hhhhhhhh", "a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10626");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str1, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test10627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10627");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "10.-1.52.1.32", (java.lang.CharSequence) "a6 6#646a6#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 13 + "'", int2 == 13);
    }

    @Test
    public void test10628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10628");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a" + "'", str1, "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a");
    }

    @Test
    public void test10629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10629");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", "\0011\0000\\10\0000\\0\0000!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r\0011\0000\\10\0000\\0\0000", "3av");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test10630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10630");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(shortArray5, '#', (-14), (-28));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -14");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1a0a0a10a-1" + "'", str11, "-1a0a0a10a-1");
    }

    @Test
    public void test10631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10631");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("aaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa");
    }

    @Test
    public void test10632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10632");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("32.031.03100.0", (int) 'H');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10633");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, '0');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray0, '3');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a', 295, (-28));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(shortArray0, '!', 91, (int) 'A');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 65");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test10634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10634");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("10h0h-1h0", "11ai i#i4iai1hi!hi!hi!444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10h0h-1h0" + "'", str2, "10h0h-1h0");
    }

    @Test
    public void test10635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10635");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!" + "'", str2, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
    }

    @Test
    public void test10636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10636");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("fHI HI HI                                     ", "68.0.-28.0.111.0.10.0", (-11));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "fHI HI HI                                     " });
    }

    @Test
    public void test10637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10637");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55" + "'", str2, "                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
    }

    @Test
    public void test10638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10638");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + "'", str1, "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Test
    public void test10639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10639");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               " + "'", str1, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
    }

    @Test
    public void test10640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10640");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!" + "'", str1, "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!");
    }

    @Test
    public void test10641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10641");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("", "\\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10642");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test10643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10643");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("\\u00614----11010000", "\001\ufffd\ufffd\000\000\r000\r0\r\001\ufffd\ufffd\000\000\r\001\ufffd\ufffd\000\000\r0                                           ", "65533\001100\0011\00165533\00165533\0010", 23);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\u00614----11010000" + "'", str4, "\\u00614----11010000");
    }

    @Test
    public void test10644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10644");
        char[] charArray5 = new char[] { ' ' };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(charArray5, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.valueOf(charArray5);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ih", charArray5);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray5, '\n');
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", charArray5);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray5, '1');
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1.0\00010.0\0000.0", 0, charArray5);
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + " " + "'", str7, " ");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " " + "'", str8, " ");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + " " + "'", str11, " ");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + " " + "'", str14, " ");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test10645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10645");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("3", "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "-32a32a32a32a32a32a32a32a32a32a32a32a32a1a48a48a51a52a1a32a32a32a32a32a32a32a32a32a32a32a32a32a32-");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "3" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "3" + "'", str4, "3");
    }

    @Test
    public void test10646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10646");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("a   # 4 a #", "                 \n\n\n\n\n\n\n\n\n\n\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001                  ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                 \n\n\n\n\n\n\n\n\n\n\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001                  " + "'", str2, "                 \n\n\n\n\n\n\n\n\n\n\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001                  ");
    }

    @Test
    public void test10647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10647");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "57H55H52H49H48H52H52H49H48H53H52H51H51H52H57H55H45H49H52H48H52H48H52H49H48H52H45H49H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H92H117H48H48H48H100H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H45H49H52H48H52H48H52H49H48H52H45H49H45H49H52H48H52H48H52H49H48H52H45H49");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10648");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", (java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", 64);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10649");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", charSequence1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10650");
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", (java.lang.CharSequence) "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", (-49));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Threshold must not be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10651");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("6                                                   \r                                                    -140404104-16", "68.0I-28.0I111.0I10.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6                                                   \r                                                    -140404104-16" + "'", str2, "6                                                   \r                                                    -140404104-16");
    }

    @Test
    public void test10652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10652");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("6                                                   \r                                                    -140404104-16");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6                                                   \r                                                    -140404104-16" + "'", str1, "6                                                   \r                                                    -140404104-16");
    }

    @Test
    public void test10653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10653");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("                                 \\U000D                                 \001\ufffd\ufffd                                                   \r                                                   \\u0034                                 \\U000D                                 ", (-43), "aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI-13100313-13-130");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                 \\U000D                                 \001\ufffd\ufffd                                                   \r                                                   \\u0034                                 \\U000D                                 " + "'", str3, "                                 \\U000D                                 \001\ufffd\ufffd                                                   \r                                                   \\u0034                                 \\U000D                                 ");
    }

    @Test
    public void test10654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10654");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", '\000');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("-1h0h0h10h-", (java.lang.CharSequence) "HI\\u655334465533655333", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "                                 \\U000D                                 \001\ufffd\ufffd", "\\u0034                                 \\U000D                                 " });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI\\u655334465533655333-1h0h0h10h-" + "'", str6, "HI\\u655334465533655333-1h0h0h10h-");
    }

    @Test
    public void test10655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10655");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("0.001#0.1#0.23", (int) '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0.001#0.1#0.23" + "'", str2, "0.001#0.1#0.23");
    }

    @Test
    public void test10656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10656");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("-1 100 1 -1 -1 0003416106-16106-161", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#", (-72));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "65533100165533655330", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-1", "1", "1", "-1", "-1", "161", "6-161", "6-161" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test10657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10657");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("-130303103-1", 'D');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "D-130303103-1D" + "'", str2, "D-130303103-1D");
    }

    @Test
    public void test10658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10658");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray3);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + charSequence5 + "' != '" + "\\u0068" + "'", charSequence5, "\\u0068");
    }

    @Test
    public void test10659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10659");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10660");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10661");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("                                                                                                                                                                                                                                                                                                                                                                                 ", "100.1.1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                                                                                                                                                                                                                                                                                 " + "'", str2, "                                                                                                                                                                                                                                                                                                                                                                                 ");
    }

    @Test
    public void test10662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10662");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001HI!\001hi!\001\001\001\001HI!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666" + "'", str3, "6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666");
    }

    @Test
    public void test10663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10663");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r-1.0910.090.0\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-62));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10664");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '3', (-36), 27);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -36");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test10665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10665");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10666");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "0000", (java.lang.CharSequence) "13010");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10667");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "hi!\000\000\000\000HI!6");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10668");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "a\000 \000#\0004\000a\000#");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, 'D', (int) (byte) 100, 45);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 45");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 97, 0, 32, 0, 35, 0, 52, 0, 97, 0, 35 });
    }

    @Test
    public void test10669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10669");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("                                        A\000 \000#\0004\000A\000#                                         ", (int) 'D', 389);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                        " + "'", str3, "                        ");
    }

    @Test
    public void test10670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10670");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) " \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10671");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0", (-20), 43);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10672");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533", "-1-1-0-10");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533" + "'", str2, "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
    }

    @Test
    public void test10673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10673");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("\000\000\000\000\000\000\000\000\000\000");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10674");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("", 102, "ahi!aahi!aahi!aahi!aah...");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ah" + "'", str3, "ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ahi!aahi!aahi!aahi!aah...ah");
    }

    @Test
    public void test10675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10675");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", " \000#");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "I", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U000D", "\001\ufffd\ufffd", "\\u0034", "\\U000D" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test10676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10676");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("hi!\000\000\000\000HI!6", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hhi!\000\000\000\000HI!6h" + "'", str2, "hhi!\000\000\000\000HI!6h");
    }

    @Test
    public void test10677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10677");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0a72.0a0.0a-13.0a101.0", '\r');
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0", "32.0I1.0I100.0");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEach("01001", strArray4, strArray7);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "          ...", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "1.0a72.0a0.0a-13.0a101.0" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "-1 100 1 -1 -1 0" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "01001" + "'", str8, "01001");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test10678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10678");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01", (java.lang.CharSequence) "10091091009");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10679");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ", "49548549548548548548549557555552549548552552549548553552551551552557555");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            " + "'", str2, "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ");
    }

    @Test
    public void test10680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10680");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('9');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10681");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ", (java.lang.CharSequence) "hhi!\000\000\000\000HI!6h");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10682");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("ahi!aahi!aahi!aahi!aah...                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH...                 " + "'", str1, "AHI!AAHI!AAHI!AAHI!AAH...                 ");
    }

    @Test
    public void test10683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10683");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (-13));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001!ih!ih!ih!" + "'", str2, "\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test10684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10684");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi", "ah h#h4hah#");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "i" });
    }

    @Test
    public void test10685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10685");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------", "!IH\\u0034ih!i", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-32) + "'", int3 == (-32));
    }

    @Test
    public void test10686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10686");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        int int7 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) " -\000-#-\n", (java.lang.CharSequence[]) strArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissing("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence) "HI!                                 \\U000D                                 hi!              ", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!HI!                                 \\U000D                                 hi!              " + "'", str9, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!HI!                                 \\U000D                                 hi!              ");
    }

    @Test
    public void test10687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10687");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "034", "100.1.1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10688");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r-1.0910.090.0\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10689");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!65533100165533655330!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!", 125);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10690");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("---...", (-1));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10691");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("U");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "U" });
    }

    @Test
    public void test10692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10692");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("1.0i72.0i0.0i-13.0i101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0i72.0i0.0i-13.0i101.0" + "'", str1, "1.0i72.0i0.0i-13.0i101.0");
    }

    @Test
    public void test10693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10693");
        java.lang.String[] strArray2 = null;
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean8 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("a\000 \000#\0004\000a\000#", (java.lang.Object[]) strArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("----------------------HIHIHIHIHIHIHIHIHIHI", strArray2, strArray7);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "HI!hi!HI!aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaHI\001HI!\001", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\\u0068" + "'", str10, "\\u0068");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "----------------------HIHIHIHIHIHIHIHIHIHI" + "'", str11, "----------------------HIHIHIHIHIHIHIHIHIHI");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test10694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10694");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'c', 'H');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'c' + "'", char2 == 'c');
    }

    @Test
    public void test10695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10695");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "HI\\u0034", (-52));
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test10696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10696");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'I');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '!', 2, 70);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 70");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0I1.0I100.0" + "'", str7, "32.0I1.0I100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.041.04100.0" + "'", str9, "32.041.04100.0");
    }

    @Test
    public void test10697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10697");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49", (java.lang.CharSequence) "hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihi", 24);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10698");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("0\000-1\0001\000100", "\001\ufffd\ufffd\000\000\r000\r0\r\001\ufffd\ufffd\000\000\r\001\ufffd\ufffd\000\000\r0", 108, (-67));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 26");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10699");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("                                        A\000 \000#\0004\000A\000#                                         ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                        A\000 \000#\0004\000A\000#                                         " + "'", str1, "                                        A\000 \000#\0004\000A\000#                                         ");
    }

    @Test
    public void test10700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10700");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa" + "'", str1, "101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
    }

    @Test
    public void test10701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10701");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!" + "'", str2, "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!");
    }

    @Test
    public void test10702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10702");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("HI!\000h4hi!4hi!\000\000\000\000HI!", "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10703");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!", (java.lang.CharSequence) "0004300000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10704");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) " \n\000\n#\n\n100", (java.lang.CharSequence) "-1.0\\10.0\\0.0HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", 7);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10705");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10706");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('#', 73);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 73 + "'", int2 == 73);
    }

    @Test
    public void test10707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10707");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("LANG.STRING;CLASS [LJAVA.LANG.STRING;", "\\u0020");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str2, "LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test10708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10708");
        int int3 = org.apache.commons.lang3.StringUtils.compare("                                                   \r                                                    ", "\ufffdd\001\ufffd\ufffd\000", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-65501) + "'", int3 == (-65501));
    }

    @Test
    public void test10709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10709");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("D000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "D000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\" + "'", str1, "D000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\");
    }

    @Test
    public void test10710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10710");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("99310839731153115332391376310639731183973463108397311031033463833116311431053110310335939931083973115311533239137039931083973115311533239137631063973118397346310839731103103346383311631143105311031033593993108397311531153323913763106397311839734631083973110310334638331163114310531103103359", "!", "hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test10711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10711");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f", "aaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa", 68);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa" + "'", str3, "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaa97! !104! !105! !33! !97aaaaaaaaaaaa");
    }

    @Test
    public void test10712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10712");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!\\hi!\\\\\\\\HI!", "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "", "!", "hi!", "", "", "", "", "", "!" });
    }

    @Test
    public void test10713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10713");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "97", "65533\n100\n1\n65533\n65533\n0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10714");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\\HI\001HI!\\!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", 'A');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\\' + "'", char2 == '\\');
    }

    @Test
    public void test10715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10715");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "117.48.48.51.52.65533.100.1.65533.65533.0.92.117.48.48.51.52", (-68));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10716");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("0", "h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0", (int) '9');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "0" });
    }

    @Test
    public void test10717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10717");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAA" + "'", str2, "AAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAA");
    }

    @Test
    public void test10718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10718");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("13010", '3');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1", "010" });
    }

    @Test
    public void test10719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10719");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray6);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray6);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "I!", (java.lang.CharSequence[]) strArray6);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.joinWith("", (java.lang.Object[]) strArray6);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "-1h0h0h10h-", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "I!" + "'", str7, "I!");
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "I!" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "I!" + "'", str11, "I!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test10720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10720");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "G;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str1, "G;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test10721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10721");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("                                                                                                           -71.0a60.0a33.0a31.0a60.0", "\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test10722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10722");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'a');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1a65533a65533a0a92a85a48a48a51a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a72a73a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13" + "'", str3, "1a65533a65533a0a92a85a48a48a51a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a72a73a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13a13");
    }

    @Test
    public void test10723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10723");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10724");
        char[] charArray5 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(charArray5, '\n');
        java.lang.Class<?> wildcardClass9 = charArray5.getClass();
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " \n\000\n#\n\n" + "'", str8, " \n\000\n#\n\n");
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test10725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10725");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a6868.0I-28.0I111.0I10.0", 102);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a6868.0I-28.0I111.0I10.0" + "'", str2, "92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a6868.0I-28.0I111.0I10.0");
    }

    @Test
    public void test10726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10726");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray2);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.joinWith("hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", (java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test10727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10727");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("48548548548549557555552549548552552549548553552551551552557555");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4854854854854955755555254954855255254954855355255155155255755" + "'", str1, "4854854854854955755555254954855255254954855355255155155255755");
    }

    @Test
    public void test10728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10728");
        char[] charArray2 = new char[] { ' ' };
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray2, 'a');
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(charArray2, '\n', (int) '3', 21);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 21");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + " " + "'", str4, " ");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test10729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10729");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("10");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "10" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test10730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10730");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!", (-14), (int) '\000');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10731");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("10!0!-1!0", "-1\n100\n1\n-1\n-1\n0aI I#I4IaI#-1\n100\n1\n-1\n-1\n0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10732");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10733");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10734");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-1\000100\0001\000-1\000-1\0000", "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "f.001#0.1#0.23 IH IH IH 0.001#0.1#0.23 IH IH IHf", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1\000100\0001\000-1\000-1\0000" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test10735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10735");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("3ava", 27);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10736");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#", (java.lang.CharSequence) "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10737");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", (java.lang.CharSequence) "97#104#105#33#97");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10738");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-72), (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10739");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#", (int) 'D');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
    }

    @Test
    public void test10740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10740");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("99U108U97U115U115U32U91U76U106U97U118U97U46U108U97U110U103U46U83U116U114U105U110U103U59U99U108U97U115U115U32U91U70U99U108U97U115U115U32U91U76U106U97U118U97U46U108U97U110U103U46U83U116U114U105U110U103U59U99U108U97U115U115U32U91U76U106U97U118U97U46U108U97U110U103U46U83U116U114U105U110U103U59", "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertNotNull(strArray2);
    }

    @Test
    public void test10741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10741");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\1050330979701040\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10742");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("", "6526496486526526496486536526516", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test10743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10743");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("1.0I72.0I0.0I-13.0I101.0", "-140404104-1                     \\u000d                     -140404104-1");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence0, (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0I72.0I0.0I-13.0I101.0" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test10744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10744");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("class [Ljava.", 41);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "              class [Ljava.              " + "'", str2, "              class [Ljava.              ");
    }

    @Test
    public void test10745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10745");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "-140404104-1                     \\u000d           ...", (java.lang.CharSequence) "A \000#\nA");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10746");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("-1h0h0h10h-1", "false\\false\\false");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1h0h0h10h-1" + "'", str2, "-1h0h0h10h-1");
    }

    @Test
    public void test10747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10747");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "-1\r100\r1\r-1\r-1\r0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10748");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "1aI I#I4IaI1", (java.lang.CharSequence) "1[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10749");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "100 1 -1 -1 0                                   a", (java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10750");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4');
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray2, 'U', (int) (byte) 0, 18);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 18");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!a" + "'", str4, "ahi!a");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "9741044105433497" + "'", str6, "9741044105433497");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ahi!a" + "'", str8, "ahi!a");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "97 104 105 33 97" + "'", str10, "97 104 105 33 97");
    }

    @Test
    public void test10751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10751");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#", 70, "#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#" + "'", str3, "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#");
    }

    @Test
    public void test10752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10752");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("10aaaaaaaaaa", "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132classa7i.ha6h.ha33.ha3i.ha6h.h", "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10aaaaaaaaaa" + "'", str3, "10aaaaaaaaaa");
    }

    @Test
    public void test10753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10753");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("65533H100H1H65533H65533H0", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "465533H100H1H65533H65533H04" + "'", str2, "465533H100H1H65533H65533H04");
    }

    @Test
    public void test10754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10754");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff" + "'", str1, "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
    }

    @Test
    public void test10755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10755");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, "\\u0034");
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.prependIfMissing("\n", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray5, "65533i100i1i65533i65533i0");
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI\\u0034" + "'", str7, "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\n" + "'", str9, "\n");
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI", "" });
    }

    @Test
    public void test10756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10756");
        char[] charArray6 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(charArray6, '\n');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray6, '-');
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + " \n\000\n#\n\n" + "'", str9, " \n\000\n#\n\n");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + " -\000-#-\n" + "'", str11, " -\000-#-\n");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test10757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10757");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str1, "CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test10758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10758");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("\\u0069", (-44));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10759");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668" + "'", str1, "92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668");
    }

    @Test
    public void test10760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10760");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase(charSequence0, (java.lang.CharSequence) "\\u0066");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10761");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "99999999999999999999999999999999999999999999999999999999999999999", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10762");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10763");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("101000019741044105433497", charset1);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ');
        java.nio.charset.Charset charset5 = null;
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset5);
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset9);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 49, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 57, (byte) 55, (byte) 52, (byte) 49, (byte) 48, (byte) 52, (byte) 52, (byte) 49, (byte) 48, (byte) 53, (byte) 52, (byte) 51, (byte) 51, (byte) 52, (byte) 57, (byte) 55 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55" + "'", str4, "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "101000019741044105433497" + "'", str6, "101000019741044105433497");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "101000019741044105433497" + "'", str8, "101000019741044105433497");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "101000019741044105433497" + "'", str10, "101000019741044105433497");
    }

    @Test
    public void test10764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10764");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", (java.lang.CharSequence[]) strArray5);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "a1 100 1 -1 -1 0                                   a", (java.lang.CharSequence[]) strArray5);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "1004141", (java.lang.CharSequence[]) strArray5);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               " + "'", str8, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test10765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10765");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\r');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'H', 47, 140);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 140");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\r10.0\r0.0" + "'", str7, "-1.0\r10.0\r0.0");
    }

    @Test
    public void test10766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10766");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '4');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\000', 2, 0);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '1', 35, (-55));
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.join(longArray5, '0', 17, (-49));
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.join(longArray5, '6');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "104-145241432" + "'", str11, "104-145241432");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "106-165261632" + "'", str25, "106-165261632");
    }

    @Test
    public void test10767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10767");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10768");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi" + "'", str1, "hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi");
    }

    @Test
    public void test10769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10769");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("9                                                                                                           -71.0a60.0a33.0a31.0a60.09", "HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9                                                                                                           -71.0a60.0a33.0a31.0a60.09" + "'", str2, "9                                                                                                           -71.0a60.0a33.0a31.0a60.09");
    }

    @Test
    public void test10770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10770");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\\U002332.0\r1.0\r100.");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "002332010100" + "'", str1, "002332010100");
    }

    @Test
    public void test10771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10771");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("U", "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffff", "1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "U" + "'", str3, "U");
    }

    @Test
    public void test10772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10772");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("a \000#\n-1\0010\0010\00110\001-", 'c');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ca \000#\n-1\0010\0010\00110\001-c" + "'", str2, "ca \000#\n-1\0010\0010\00110\001-c");
    }

    @Test
    public void test10773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10773");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n             \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 82 + "'", int3 == 82);
    }

    @Test
    public void test10774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10774");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("10HI!410041004HI!-14!ih10H0H-1H0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10HI!410041004HI!-14!IH10H0H-1H0" + "'", str1, "10HI!410041004HI!-14!IH10H0H-1H0");
    }

    @Test
    public void test10775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10775");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "4----11010000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10776");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test10777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10777");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("hi");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi" + "'", str1, "hi");
    }

    @Test
    public void test10778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10778");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue('\r');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character ? is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10779");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10780");
        char[] charArray6 = new char[] {};
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray6);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray6);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", charArray6);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", charArray6);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a! !#!4!a!#", (int) '.', charArray6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray6, 'U', (int) 'f', 301);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 301");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test10781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10781");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("                                                    4300u                                                   0000", 51, '9');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                    4300u                                                   0000" + "'", str3, "                                                    4300u                                                   0000");
    }

    @Test
    public void test10782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10782");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\U0034" + "'", str1, "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\U0034");
    }

    @Test
    public void test10783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10783");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "10D-1D52D1D32", "0\0011\001-1\001-1\0010-1\00110");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test10784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10784");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\\u0041", (java.lang.CharSequence) "HI!HI!HI!HI!HI!H\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 99 + "'", int2 == 99);
    }

    @Test
    public void test10785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10785");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "hhi!\000\000\000\000HI!6h", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test10786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10786");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\0010034\001", 0, 'h');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\0010034\001" + "'", str3, "\0010034\001");
    }

    @Test
    public void test10787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10787");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", 111);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10788");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("iah4hi!4hai", (-60), 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "iah4hi!4hai" + "'", str3, "iah4hi!4hai");
    }

    @Test
    public void test10789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10789");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", (-91), "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str3, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test10790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10790");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "1h10h-1h10h-1h1", (java.lang.CharSequence) "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", (int) '6');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10791");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih", (-72));
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("00011001110", (java.lang.CharSequence) "-1f1f0f10", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1f1f0f1000011001110" + "'", str6, "-1f1f0f1000011001110");
    }

    @Test
    public void test10792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10792");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", "                                                                                                                                                                                                                                                                                                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test10793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10793");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-52-110101101-1i6                                                   \r                                                    -140404104-16i", (-11));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10794");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("100\n1\n1100\n1\n1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100\n1\n1100\n1\n1" + "'", str1, "100\n1\n1100\n1\n1");
    }

    @Test
    public void test10795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10795");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!hi!HI!" + "'", str13, "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test10796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10796");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("117a48a48a51a52a65533a100a1a65533a65533a0a92a117a48a48a51a52", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117a48a48a51a52a65533a100a1a65533a65533a0a92a117a48a48a51a52" + "'", str2, "117a48a48a51a52a65533a100a1a65533a65533a0a92a117a48a48a51a52");
    }

    @Test
    public void test10797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10797");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314", "aa a#a4aaa#");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u0031" });
    }

    @Test
    public void test10798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10798");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf(charSequence0, charSequence1, (-59));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10799");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("-1!100!100!10", "\001\ufffd\ufffd\000\\u003\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n", "CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;\rCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;\rCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;", (-56));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1!100!100!10" + "'", str4, "-1!100!100!10");
    }

    @Test
    public void test10800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10800");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000" + "'", str1, "A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000");
    }

    @Test
    public void test10801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10801");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "\rhi\\U0000         A0 0#040A0#\rhi\\U0000          101000019741044105433497I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I101000019741044105433497", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test10802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10802");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "-1I100I1I-1I-1I0", (java.lang.CharSequence) "1class ...");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10803");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\001HI!\001", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 1, (byte) 72, (byte) 73, (byte) 33, (byte) 1 });
    }

    @Test
    public void test10804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10804");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh", "648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10805");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence) "\r", 20);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10806");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "a!300U\\hi!");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" });
    }

    @Test
    public void test10807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10807");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\rHI\\u0000         a0 0#040a0#\rHI\\u0000          HI!hi!HI!", "10.-1.52.1.32", "");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test10808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10808");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\001\001\001\001\001\001\001\001\001\001", "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132classa7i.ha6h.ha33.ha3i.ha6h.h", 389);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001" });
    }

    @Test
    public void test10809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10809");
        char[] charArray6 = new char[] {};
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray6);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray6);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", charArray6);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", charArray6);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!IH!IH!IH!", 11, charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test10810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10810");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\r-1.0\\10.0\\0.0", 39, 'D');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "DDDDDDDDDDDD\r-1.0\\10.0\\0.0DDDDDDDDDDDDD" + "'", str3, "DDDDDDDDDDDD\r-1.0\\10.0\\0.0DDDDDDDDDDDDD");
    }

    @Test
    public void test10811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10811");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!", (java.lang.CharSequence) "\\u002d");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10812");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'H');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'c', 30, 579);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 579");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0H1.0H100.0" + "'", str7, "32.0H1.0H100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0a1.0a100.0" + "'", str9, "32.0a1.0a100.0");
    }

    @Test
    public void test10813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10813");
        char[] charArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray0, '6', 65429, 66);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test10814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10814");
        char char2 = org.apache.commons.lang3.CharUtils.toChar(" f\000f#f\n", 'f');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + ' ' + "'", char2 == ' ');
    }

    @Test
    public void test10815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10815");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("A00h0100h10h1A", "classa7i.ha6h.ha33.ha3i.ha6h.h");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A00h0100h10h1A" + "'", str2, "A00h0100h10h1A");
    }

    @Test
    public void test10816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10816");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "100h10h100h0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10817");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("-1\0010\0010\00110\001-", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\0010\0010\00110\001-" + "'", str2, "-1\0010\0010\00110\001-");
    }

    @Test
    public void test10818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10818");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u0061AAAAAAAAAA\\u0061", "100310310030", (-114));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...                 ", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\u0061AAAAAAAAAA\\u0061" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test10819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10819");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IH!IH!IH!!", "HI!\rhi!\r\r\r\rHI!");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0", (java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "", "", "", "", "", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 302 + "'", int6 == 302);
    }

    @Test
    public void test10820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10820");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "1.0 72.0 0.0 -13.0 101.0", (java.lang.CharSequence) "h                                 \\U000D                                 \001\ufffd\ufffdh");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10821");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "01001", '\\');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10822");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", "\001\n\ufffd\n\ufffd\001", 0);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test10823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10823");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("-71.0\r60.0\r33.0\r31.0\r60.0", "65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r", 111);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray4, "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004           ");
        boolean boolean7 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-7", ".", ".", ".", ".", "." });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "-7", ".", ".", ".", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test10824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10824");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIHI\001" + "'", str1, "\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIHI\001");
    }

    @Test
    public void test10825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10825");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "32.0\r1.0\r100.0", 20);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10826");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("a! !#!4!a!#", (int) 'I', "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "97-104-105-33-97               a! !#!4!a!#97-104-105-33-97               " + "'", str3, "97-104-105-33-97               a! !#!4!a!#97-104-105-33-97               ");
    }

    @Test
    public void test10827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10827");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("\\u0030", "HI!1aI I#I4IaI1hi!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!", 0, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 70");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10828");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "#", (java.lang.CharSequence[]) strArray9);
        java.lang.Class<?> wildcardClass14 = strArray9.getClass();
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.splitByCharacterType("\000\000\000\000\000\000\000\000\000\000");
        java.lang.Class<?> wildcardClass17 = strArray16.getClass();
        java.lang.Class[] classArray19 = new java.lang.Class[2];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray20 = (java.lang.Class<?>[]) classArray19;
        wildcardClassArray20[0] = wildcardClass14;
        wildcardClassArray20[1] = wildcardClass17;
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.join(wildcardClassArray20);
        java.lang.String str26 = org.apache.commons.lang3.StringUtils.join(wildcardClassArray20);
        java.lang.String str27 = org.apache.commons.lang3.StringUtils.join((java.lang.reflect.GenericDeclaration[]) wildcardClassArray20);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str13, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertNotNull(wildcardClass17);
        org.junit.Assert.assertNotNull(classArray19);
        org.junit.Assert.assertArrayEquals(classArray19, new java.lang.Class[] { java.lang.String[].class, java.lang.String[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray20);
        org.junit.Assert.assertArrayEquals(wildcardClassArray20, new java.lang.Class[] { java.lang.String[].class, java.lang.String[].class });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str25, "class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str26, "class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str27, "class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test10829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10829");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "HI\001HIH\001\\u0020                                                        ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10830");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034", "!300U\\hi!10\n0\n-1\n0!300U\\hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test10831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10831");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", "ca \000#\n-1\0010\0010\00110\001-c");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034" + "'", str2, "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034");
    }

    @Test
    public void test10832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10832");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase(" 3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3 ");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "9");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + " 939ava9339ava9339ava9339ava93109\n909\n9-919\n9039ava9339ava9339ava9339ava939 " + "'", str5, " 939ava9339ava9339ava9339ava93109\n909\n9-919\n9039ava9339ava9339ava9339ava939 ");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#" + "'", str6, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
    }

    @Test
    public void test10833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10833");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("034                                                    ", 0, 101);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "034                                                    " + "'", str3, "034                                                    ");
    }

    @Test
    public void test10834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10834");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl", (java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10835");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h-1.0\00010.0\0000.0", '1');
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.", (java.lang.CharSequence[]) strArray5);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, '4', (int) '0', 12);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "h-", ".0\000", "0.0\0000.0" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "h-", "0\000", "0.0\0000.0" });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test10836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10836");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "4599799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799799291179489489519529655339100919655339655339099291179489489519529979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979979929117948948951952965533910091965533965533909929117948948951952");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10837");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "a\\ \\#\\4\\a\\#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10838");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI" + "'", str1, "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI");
    }

    @Test
    public void test10839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10839");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', 101, (int) (byte) 0);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'i', (-77), 96);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -77");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1.0410.040.0" + "'", str15, "-1.0410.040.0");
    }

    @Test
    public void test10840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10840");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\001', '\001');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test10841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10841");
        char[] charArray4 = new char[] { ' ' };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray4, 'a');
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "h-1.0\00010.0\0000.0", charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "65533\n100\n1\n65533\n65533\n0", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + " " + "'", str6, " ");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test10842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10842");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.", 5);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449" + "'", str3, "45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449");
    }

    @Test
    public void test10843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10843");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", charArray10);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) " \n\000\n#\n\n", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a #4a#" + "'", str13, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test10844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10844");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("\\!1HI!\001hi!\001\001\001\001HI!1", "a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111\\!1HI!\001hi!\001\001\001\001HI!1a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111" + "'", str2, "a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111\\!1HI!\001hi!\001\001\001\001HI!1a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
    }

    @Test
    public void test10845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10845");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence) "                                 D000U\\                                 ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10846");
        int int2 = org.apache.commons.lang3.CharUtils.compare('I', ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 41 + "'", int2 == 41);
    }

    @Test
    public void test10847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10847");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "HI!hi!HI!");
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.replaceEach("100\n10\n100\n0", strArray3, strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray6);
        java.lang.String[] strArray23 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray25 = org.apache.commons.lang3.StringUtils.stripAll(strArray23, "");
        java.lang.String str26 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray23);
        java.lang.String str27 = org.apache.commons.lang3.StringUtils.prependIfMissing("          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray23);
        java.lang.String str28 = org.apache.commons.lang3.StringUtils.appendIfMissing("I!", (java.lang.CharSequence) "32.0#1.0#100.0", (java.lang.CharSequence[]) strArray23);
        java.lang.String str29 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("-52", strArray6, strArray23);
        int int30 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" });
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "100\n10\n100\n0" + "'", str9, "100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray25);
        org.junit.Assert.assertArrayEquals(strArray25, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str26, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str27, "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "I!" + "'", str28, "I!");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "-52" + "'", str29, "-52");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + (-1) + "'", int30 == (-1));
    }

    @Test
    public void test10848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10848");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5", "aHI!hi!HI!\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10849");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\r');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\\');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'U');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0\r1.0\r100.0" + "'", str7, "32.0\r1.0\r100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0\\1.0\\100.0" + "'", str9, "32.0\\1.0\\100.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "32.0U1.0U100.0" + "'", str11, "32.0U1.0U100.0");
    }

    @Test
    public void test10850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10850");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ", (java.lang.CharSequence) "00000000000000000000000000000000000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10851");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("97-104-105-33-97");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "97-104-105-33-97" + "'", str1, "97-104-105-33-97");
    }

    @Test
    public void test10852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10852");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('\001', 20);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test10853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10853");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", (java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", (-11));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10854");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("1.0h72.0h0.0h-13.0h101.032.041.04100.0", "Ih0hIh!");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test10855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10855");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aI I#I4IaI");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4" + "'", str1, "4");
    }

    @Test
    public void test10856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10856");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", "I!HI4300U\\hi!I!HI4300U\\hi!HI!\000h4hi!4hi!\000\000\000\000HI!I!HI4300U\\hi!I!HI4300U\\hi!");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111" });
    }

    @Test
    public void test10857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10857");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ", "c");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 " + "'", str2, "                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ");
    }

    @Test
    public void test10858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10858");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 8 + "'", int2 == 8);
    }

    @Test
    public void test10859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10859");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "3av", (-231));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10860");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", '3');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0" + "'", str2, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0");
    }

    @Test
    public void test10861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10861");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('D');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test10862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10862");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "IH!IH!IH!!i!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10863");
        java.lang.CharSequence charSequence1 = null;
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray10, '\000');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", charArray10);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsAny(charSequence1, charArray10);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "AAAAAAAAAAAAAAAAAAAAAAAA", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str13, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "aa a#a4aaa#" + "'", str15, "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test10864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10864");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", 7);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034" + "'", str2, "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034");
    }

    @Test
    public void test10865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10865");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '.', (-21));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-21) + "'", int2 == (-21));
    }

    @Test
    public void test10866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10866");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI-13100313-13-130");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 318 + "'", int2 == 318);
    }

    @Test
    public void test10867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10867");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\\1\0011\\", (-578), (-60));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10868");
        double[] doubleArray5 = new double[] { 1.0d, 72, 0, (-13), 101 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray5, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(doubleArray5, 'c', 801, 54);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 54");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 1.0d, 72.0d, 0.0d, (-13.0d), 101.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str7, "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str9, "1.0 72.0 0.0 -13.0 101.0");
    }

    @Test
    public void test10869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10869");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test10870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10870");
        boolean[] booleanArray3 = new boolean[] { true, false, true };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '5');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\\', 47, 0);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "true5false5true" + "'", str5, "true5false5true");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test10871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10871");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAny(charSequence0, (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test10872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10872");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", (java.lang.CharSequence) "0!1-!0!01", (int) '1');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10873");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("01101003400340034003401101", (-72));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "01101003400340034003401101" + "'", str2, "01101003400340034003401101");
    }

    @Test
    public void test10874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10874");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", (java.lang.CharSequence) "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10875");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "\\u0048", (java.lang.CharSequence) "-1\n100\n1\n-1\n-1\n0aI I#I4IaI#-1\n100\n1\n-1\n-1\n0", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10876");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 62 + "'", int2 == 62);
    }

    @Test
    public void test10877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10877");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", "1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h1h33h73h72h33h73h72h33h73h72h33h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h49h52h48h52h48h52h49h48h52h45h49h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h48h51h52h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h49h52h48h52h48h52h49h48h52h45h49h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45h45", (-231));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 511");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test10878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10878");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\000\000\000\000\000\000\000\000\000\000", "h4hi!4h");
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray2);
        java.lang.CharSequence charSequence4 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", charSequence3, "\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + charSequence4 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", charSequence4, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test10879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10879");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("#a4#a", "65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#a4#a" + "'", str2, "#a4#a");
    }

    @Test
    public void test10880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10880");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000", "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test10881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10881");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.constant.Constable[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "100", (java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "IH!IH!IH!!", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" + "'", str5, "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test10882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10882");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", 29);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str2, "\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test10883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10883");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '4', 72);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test10884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10884");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("000100101", " \001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001 ", "                                                                                                                                                                                                                     49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", 42);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "000100101" + "'", str4, "000100101");
    }

    @Test
    public void test10885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10885");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("13.0A1.0", "-141004100410");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-14100410041013.0A1.0-141004100410" + "'", str2, "-14100410041013.0A1.0-141004100410");
    }

    @Test
    public void test10886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10886");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("false4false4false                                                                                     ", '4');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "false", "false", "false                                                                                     " });
    }

    @Test
    public void test10887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10887");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'f');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, '9');
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test10888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10888");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "                                                      \r-1.0\\10.0\\0.0\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10889");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", (java.lang.CharSequence) "#\nA\n4\n#\n \nA", (int) '3');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10890");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("106-165261632");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '1' + "'", char1 == '1');
    }

    @Test
    public void test10891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10891");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10892");
        short[] shortArray4 = new short[] { (short) 100, (byte) 10, (byte) 100, (byte) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, '9');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '9');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h', (int) '4', (int) '3');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 51");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 100, (short) 10, (short) 100, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "100\n10\n100\n0" + "'", str6, "100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "100910910090" + "'", str8, "100910910090");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "100910910090" + "'", str10, "100910910090");
    }

    @Test
    public void test10893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10893");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5", (java.lang.CharSequence) "i6                                                   \r                                                    -140404104-16i", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10894");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray4);
        java.lang.CharSequence charSequence6 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray4);
        int int7 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!", (java.lang.CharSequence[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "97i104i105i33i97", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNull(charSequence6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test10895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10895");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-1 100 1 -1 -1 0                                   ", (java.lang.CharSequence) "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10896");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        java.lang.String[] strArray17 = org.apache.commons.lang3.StringUtils.stripAll(strArray12);
        java.lang.String[] strArray18 = org.apache.commons.lang3.StringUtils.stripAll(strArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.prependIfMissing("9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449", (java.lang.CharSequence) "\\                                                   \\", (java.lang.CharSequence[]) strArray18);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449" + "'", str19, "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449");
    }

    @Test
    public void test10897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10897");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", (java.lang.CharSequence) "          ", (int) '\001');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10898");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("          ", "");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6, 'a', (int) '4', 100);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence) "ah h#h4hah#", (java.lang.CharSequence[]) strArray6);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray6);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray6);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "          " });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#" + "'", str11, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str14, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test10899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10899");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10900");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("280a-50a-69a52a100a-2", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ?????????????????????????????????");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 50, (byte) 56, (byte) 48, (byte) 97, (byte) 45, (byte) 53, (byte) 48, (byte) 97, (byte) 45, (byte) 54, (byte) 57, (byte) 97, (byte) 53, (byte) 50, (byte) 97, (byte) 49, (byte) 48, (byte) 48, (byte) 97, (byte) 45, (byte) 50 });
    }

    @Test
    public void test10901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10901");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("                                        A\000 \000#\0004\000A\000#                                         ", 332);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                        A\000 \000#\0004\000A\000#                                                                                                                                                                                                                                                                                         " + "'", str2, "                                        A\000 \000#\0004\000A\000#                                                                                                                                                                                                                                                                                         ");
    }

    @Test
    public void test10902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10902");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", (java.lang.CharSequence) "hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihi");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10903");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "                                          ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10904");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("a\r \r#\r4\ra\r#", (int) 'f', '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001a\r \r#\r4\ra\r#" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001a\r \r#\r4\ra\r#");
    }

    @Test
    public void test10905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10905");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("  \r                                                                                                     ", "65533A100A1A65533A65533A013.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I65533A100A1A65533A65533A0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissing("4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314", (java.lang.CharSequence) "a \000#\na", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "  \r                                                                                                     " });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "a \000#\na4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314" + "'", str5, "a \000#\na4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314");
    }

    @Test
    public void test10906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10906");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray1);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, "\001\001\001\001\001\001\001\001\001\001");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray1);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray1);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HI!" + "'", str4, "HI!");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test10907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10907");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000", "100 1 -1 -1 0                                   a", "                                          ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000" + "'", str3, "h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000");
    }

    @Test
    public void test10908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10908");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("      ", "92\n85\n48\n48\n48\n68\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n1\n-17\n-65\n-67\n-17\n-65\n-67\n0\n92\n117\n48\n48\n51\n52\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n92\n85\n48\n48\n48\n68", "I!HI4300U\\hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "      " + "'", str3, "      ");
    }

    @Test
    public void test10909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10909");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "-1-100-100-1", 295);
// flaky "2) test10909(org.apache.commons.lang3.StringUtilsRandoopTest21)":         org.junit.Assert.assertTrue("'" + int3 + "' != '" + 15 + "'", int3 == 15);
    }

    @Test
    public void test10910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10910");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", '#', '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000\001\0004\000a\000\001" + "'", str3, "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000\001\0004\000a\000\001");
    }

    @Test
    public void test10911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10911");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("ahi!hi!hi!\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!hi!hi!\\u0034" + "'", str1, "ahi!hi!hi!\\u0034");
    }

    @Test
    public void test10912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10912");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray10, 'h');
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(charArray10, '\n');
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence0, 51, charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aa a#a4aaa#" + "'", str14, "aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "ah h#h4hah#" + "'", str16, "ah h#h4hah#");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "a\n \n#\n4\na\n#" + "'", str18, "a\n \n#\n4\na\n#");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
    }

    @Test
    public void test10913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10913");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10914");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("-1.0\\10.0\\0.0", "");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissing("i!", (java.lang.CharSequence) "IH!IH!IH!!", (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray4);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-1.0\\10.0\\0.0" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "IH!IH!IH!!i!" + "'", str5, "IH!IH!IH!!i!");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\\10.0\\0.0" + "'", str7, "-1.0\\10.0\\0.0");
    }

    @Test
    public void test10915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10915");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\001', (-578));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-578) + "'", int2 == (-578));
    }

    @Test
    public void test10916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10916");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000u0034hi!hi!hi!                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10917");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("-110101101-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1-101101011-" + "'", str1, "1-101101011-");
    }

    @Test
    public void test10918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10918");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "65533\r \000#\n\r \000#\n\r65533\r65533\r", charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a #4a#" + "'", str13, "a #4a#");
    }

    @Test
    public void test10919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10919");
        char[] charArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(charArray0, '#');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test10920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10920");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) ".0\00110.0\0010.0-1", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n32.0\\1.0\\100.0\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10921");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("!a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #" + "'", str1, "!a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #4a#a #");
    }

    @Test
    public void test10922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10922");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test10923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10923");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", (java.lang.CharSequence[]) strArray2);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "-1.0\r10.0\r0.0");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "aclass", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;a" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "aclass-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;a" + "'", str5, "aclass-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;class-1.0\r10.0\r0.0[Ljava.lang.String;a");
    }

    @Test
    public void test10924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10924");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("-1.0010.000.0", '\000');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '-' + "'", char2 == '-');
    }

    @Test
    public void test10925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10925");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("32.0U1.0U100.0", "106-165261632");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0U1.0U100.0" + "'", str2, "32.0U1.0U100.0");
    }

    @Test
    public void test10926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10926");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", "\001\n\ufffd\n\ufffd\001", 0);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.split("hi!\000\000\000\000HI!", "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 30);
        java.lang.CharSequence charSequence11 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.replaceEach("\\u0000                                                   u0034                                                    ", strArray5, strArray10);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "H", "!" });
        org.junit.Assert.assertEquals("'" + charSequence11 + "' != '" + "hi!" + "'", charSequence11, "hi!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str12, "\\u0000                                                   u0034                                                    ");
    }

    @Test
    public void test10927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10927");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'c', 'f');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'c' + "'", char2 == 'c');
    }

    @Test
    public void test10928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10928");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "-1a0a0a10a-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test10929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10929");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("-130303103-1", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-130303103-1" + "'", str2, "-130303103-1");
    }

    @Test
    public void test10930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10930");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("HI!\rhi!\r\r\r\rHI!HI", 40);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\rhi!\r\r\r\rHI!HI" + "'", str2, "HI!\rhi!\r\r\r\rHI!HI");
    }

    @Test
    public void test10931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10931");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "32.0H1.0H100.0", (java.lang.CharSequence) "                                 D000U\\                                 ", 33);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10932");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("48a48a51a52a65533a100a1a65533a65533a0a92a117", 'h');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
    }

    @Test
    public void test10933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10933");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("I!", "");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray3);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!-141...", (java.lang.CharSequence[]) strArray3);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "I!" + "'", str7, "I!");
    }

    @Test
    public void test10934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10934");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0\\u0034", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10935");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("                                                                                                                                                -1.0h10.0h0.0                                                                                                                                                ", 27);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10936");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u0033", (java.lang.CharSequence) "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test10937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10937");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "97\000104\000105\00033\00097", (java.lang.CharSequence) " 9701040105033097 ", 51);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10938");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("class[Ljava.lang.String;class[Cclass[Iclass[Ljava.lang.String;class[Ljava.lang.String;ahh#h4hah#", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "class[Ljava.lang.String;class[Cclass[Iclass[Ljava.lang.String;class[Ljava.lang.String;ahh#h4hah#" + "'", str2, "class[Ljava.lang.String;class[Cclass[Iclass[Ljava.lang.String;class[Ljava.lang.String;ahh#h4hah#");
    }

    @Test
    public void test10939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10939");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("", "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", "true5false5true", (int) '9');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test10940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10940");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10941");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center(" 9701040105033097 ", (-39), '0');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + " 9701040105033097 " + "'", str3, " 9701040105033097 ");
    }

    @Test
    public void test10942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10942");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihhi\\u0034!i" + "'", str1, "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihhi\\u0034!i");
    }

    @Test
    public void test10943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10943");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "1111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111", (java.lang.CharSequence) "ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10944");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", '\000', 'D');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097" + "'", str3, "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097");
    }

    @Test
    public void test10945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10945");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "34003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n030", (java.lang.CharSequence) "100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f                                                   u0034                                                    100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", 295);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test10946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10946");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("AHI!AAHI!AAHI!AAHI!AAH...", "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissing("a3 3#343a3#", (java.lang.CharSequence) "HI!1aII#I4IaI1hi!1aII#I4IaI11aII#I4IaI11aII#I4IaI11aII#I4IaI1HI!", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "AHI!AAHI!AAHI!AAHI!AAH..." });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI!1aII#I4IaI1hi!1aII#I4IaI11aII#I4IaI11aII#I4IaI11aII#I4IaI1HI!a3 3#343a3#" + "'", str5, "HI!1aII#I4IaI1hi!1aII#I4IaI11aII#I4IaI11aII#I4IaI11aII#I4IaI1HI!a3 3#343a3#");
    }

    @Test
    public void test10947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10947");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("3");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3" + "'", str1, "3");
    }

    @Test
    public void test10948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10948");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test10949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10949");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("-14100410041013.0A1.0-141004100410", "true5false5true");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-14100410041013.0A1.0-141004100410" + "'", str2, "-14100410041013.0A1.0-141004100410");
    }

    @Test
    public void test10950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10950");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA             ", '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA             " + "'", str2, "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA             ");
    }

    @Test
    public void test10951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10951");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'H' + "'", char1 == 'H');
    }

    @Test
    public void test10952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10952");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.stripAll(strArray21);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray12, strArray21);
        int int24 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", (java.lang.CharSequence[]) strArray12);
        java.lang.String[] strArray26 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "101000019741044105433497");
        boolean boolean27 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray26);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!\000\000\000\000HI!" + "'", str19, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str23, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test10953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10953");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "lang.String;class [Ljava.lang.String;", (java.lang.CharSequence) "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test10954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10954");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10955");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'I');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, '9');
        java.nio.charset.Charset charset17 = null;
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset17);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = org.apache.commons.lang3.StringUtils.join(byteArray6, '0', 17, 64);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 64");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1 100 1 -1 -1 0" + "'", str10, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1I100I1I-1I-1I0" + "'", str12, "-1I100I1I-1I-1I0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1h100h1h-1h-1h0" + "'", str14, "-1h100h1h-1h-1h0");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "-19100919-19-190" + "'", str16, "-19100919-19-190");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str18, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test10956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10956");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("0\0011\001-1\001-1\0010-1\00110");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0\0011\001-1\001-1\0010-1\00110" + "'", str1, "0\0011\001-1\001-1\0010-1\00110");
    }

    @Test
    public void test10957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10957");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((-69));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10958");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((-7));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10959");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!", "ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A", (int) (short) 1);
        int int4 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test10960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10960");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("               HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034      ", "f-1A0A0A10A-1f");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "               HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034      " + "'", str2, "               HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034      ");
    }

    @Test
    public void test10961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10961");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "\\!", (int) '0');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\nahi!aahi!aahi!aahi!aah...\n\n\n\n\n\n\n\n\n\n\n\n", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test10962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10962");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\\\ufffdd\001\ufffd\ufffd\000\\u0034", '\n');
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.constant.ConstantDesc[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\\ufffdd\001\ufffd\ufffd\000\\u0034" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str4, "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test10963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10963");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '\000');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, '4', 325, (-8));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(intArray1, '1');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str3, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449" + "'", str5, "5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "5715515214914815215214914815315215115115215715514514915214815214815214914815214514913213213213213213213213213213213213213213213213213213213213213219211171481481481100132132132132132132132132132132132132132132132132132132132132132145149152148152148152149148152145149145149152148152148152149148152145149" + "'", str11, "5715515214914815215214914815315215115115215715514514915214815214815214914815214514913213213213213213213213213213213213213213213213213213213213213219211171481481481100132132132132132132132132132132132132132132132132132132132132132145149152148152148152149148152145149145149152148152148152149148152145149");
    }

    @Test
    public void test10964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10964");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", 21);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D" + "'", str2, "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D");
    }

    @Test
    public void test10965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10965");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("-1.0\00010.0\0000.0-1.9741044105433497", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1.0\00010.0\0000.0-1.9741044105433497" + "'", str4, "-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test10966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10966");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533" + "'", str2, "\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533");
    }

    @Test
    public void test10967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10967");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", 13, charArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray10, '5', 87, (int) '6');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 54");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test10968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10968");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("\\u0049", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a\\u0049a" + "'", str2, "a\\u0049a");
    }

    @Test
    public void test10969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10969");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("", "\001\n\ufffd\n\ufffd\001", 0);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("!ih", "          ", 5);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEach("65533\r100\r1\r65533\r65533\r0", strArray5, strArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "-------------------------------------------------------------------------------------------------", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "!ih" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "65533\r100\r1\r65533\r65533\r0" + "'", str10, "65533\r100\r1\r65533\r65533\r0");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test10970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10970");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("a-1 13ava3", 7, '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a-1 13ava3" + "'", str3, "a-1 13ava3");
    }

    @Test
    public void test10971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10971");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("10f0f-1f0", "-------------------------------------------------------------------------------------------------");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10f0f-1f0" + "'", str2, "10f0f-1f0");
    }

    @Test
    public void test10972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10972");
        char[] charArray14 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray14);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray14);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.valueOf(charArray14);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray14);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray14);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-141004100410", charArray14);
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.valueOf(charArray14);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.valueOf(charArray14);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.valueOf(charArray14);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.valueOf(charArray14);
        int int25 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "f32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000f", (-47), charArray14);
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a #4a#" + "'", str17, "a #4a#");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "a #4a#" + "'", str21, "a #4a#");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "a #4a#" + "'", str22, "a #4a#");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "a #4a#" + "'", str23, "a #4a#");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "a #4a#" + "'", str24, "a #4a#");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 16 + "'", int25 == 16);
    }

    @Test
    public void test10973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10973");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "10909-190                                            u0034                                                    ", 25);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10974");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("hi", "                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", 101);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi" + "'", str3, "hi");
    }

    @Test
    public void test10975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10975");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52", 579);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52" + "'", str2, "1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52");
    }

    @Test
    public void test10976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10976");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA             ", "    ");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test10977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10977");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("", 'a', '9');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test10978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10978");
        short[] shortArray4 = new short[] { (short) 100, (byte) 10, (byte) 100, (byte) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, '9');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '9');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'f');
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 100, (short) 10, (short) 100, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "100\n10\n100\n0" + "'", str6, "100\n10\n100\n0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "100910910090" + "'", str8, "100910910090");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "100910910090" + "'", str10, "100910910090");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "100f10f100f0" + "'", str12, "100f10f100f0");
    }

    @Test
    public void test10979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10979");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) " a\000a#a\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10980");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-1-100-100-1", "\ufffdd\001\ufffd\ufffd\000\\u0034                                                                                         aa a#a4aaa#", 51);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1-100-100-1" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test10981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10981");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh\\u002332.0\r1.0\r100.01.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh\\u002332.0\r1.0\r100.01.0\00010.0\0000.0" + "'", str1, "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh\\u002332.0\r1.0\r100.01.0\00010.0\0000.0");
    }

    @Test
    public void test10982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10982");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, 'a', (int) (byte) 100, (-1));
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray2, '\n');
        java.nio.charset.Charset charset11 = null;
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray2, '5', 310, 61);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 61");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ahi!a" + "'", str8, "ahi!a");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "97\n104\n105\n33\n97" + "'", str10, "97\n104\n105\n33\n97");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ahi!a" + "'", str12, "ahi!a");
    }

    @Test
    public void test10983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10983");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("          ", "");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissing("false1false1false", (java.lang.CharSequence) "H-1H52H1H32", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "          " });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false1false1falseH-1H52H1H32" + "'", str5, "false1false1falseH-1H52H1H32");
    }

    @Test
    public void test10984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10984");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("F");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "F" + "'", str1, "F");
    }

    @Test
    public void test10985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10985");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "-1 100 1 -1 -1 0", (java.lang.CharSequence) "a \000#\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test10986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10986");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('D');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10987");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!", "!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test10988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10988");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#" + "'", str2, "-1.0#10.0#0.0class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
    }

    @Test
    public void test10989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10989");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "                                             034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10990");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", 17);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" });
    }

    @Test
    public void test10991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10991");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test10992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10992");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("...L[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalca", "10f0f-1f", "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "...L[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalca" + "'", str3, "...L[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalc;gnirtS.gnal.avajL[ ssalca");
    }

    @Test
    public void test10993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10993");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("", "                                       \001\ufffd\ufffd\000\\u003");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
    }

    @Test
    public void test10994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10994");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\\u0061AAAAAAAAAA\\u0061", 74);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10995");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('I', (-14));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test10996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10996");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("ffff\rfff\rfffff", (int) '!');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ffff\rfff\rfffff" + "'", str2, "ffff\rfff\rfffff");
    }

    @Test
    public void test10997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10997");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '\000', (int) (short) 1, (int) '4');
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence[]) strArray12);
        boolean boolean21 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray12);
        boolean boolean22 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '5');
        boolean boolean25 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase(charSequence0, (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!\000\000\000\000HI!" + "'", str19, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "HI!5hi!5555HI!" + "'", str24, "HI!5hi!5555HI!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test10998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10998");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", (-77), (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00155\00152\0014" + "'", str3, "57\00155\00152\0014");
    }

    @Test
    public void test10999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test10999");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023-1f100f1f-1f-1f0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023-1f100f1f-1f-1f0" + "'", str1, "a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023-1f100f1f-1f-1f0");
    }

    @Test
    public void test11000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest21.test11000");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', 101, (int) (byte) 0);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '4');
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'A');
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'c');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1.0410.040.0" + "'", str15, "-1.0410.040.0");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "-1.0A10.0A0.0" + "'", str17, "-1.0A10.0A0.0");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "-1.0c10.0c0.0" + "'", str19, "-1.0c10.0c0.0");
    }
}
