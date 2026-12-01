package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest16 {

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
    public void test08001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08001");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333", 57, 38);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08002");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0034", "!ih!ih!ih!");
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "hi!", (java.lang.CharSequence[]) strArray5);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ", 54, (int) (byte) 10);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", (java.lang.CharSequence[]) strArray5);
        int int12 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test08003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08003");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '!', (-4));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-4) + "'", int2 == (-4));
    }

    @Test
    public void test08004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08004");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray3);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray3);
        java.lang.CharSequence charSequence6 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertNull(str4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\r" + "'", str5, "\r");
        org.junit.Assert.assertEquals("'" + charSequence6 + "' != '" + "\r" + "'", charSequence6, "\r");
    }

    @Test
    public void test08005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08005");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("ffff\rfff\rfffff", "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", "!HI!HI!");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test08006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08006");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08007");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa                ", (-8), '6');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa                " + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa                ");
    }

    @Test
    public void test08008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08008");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", 70, 'I');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str3, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test08009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08009");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", "48a48a51a52a65533a100a1a65533a65533a0a92a117");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test08010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08010");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 238, ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                               va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "                                                               va.lang.String;class [Ljava.lang.String;class [Ljava!HI4300U\\hi!\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test08011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08011");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("1.0I72.0I0.0I-13.0I101.0", (int) (byte) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0I72...." + "'", str2, "1.0I72....");
    }

    @Test
    public void test08012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08012");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("A00h0100h10h1A", "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ", "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A00h0100h10h1A" + "'", str3, "A00h0100h10h1A");
    }

    @Test
    public void test08013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08013");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08014");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("            \\u0023", (int) '5', "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" + "'", str3, "            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }

    @Test
    public void test08015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08015");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "0.0#0.01#0.1-", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test08016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08016");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i", (java.lang.CharSequence) "13");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08017");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08018");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "#-1\001100\0011\001-1\001-1\0010#", (-69));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08019");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("a#4a#a#4a#a#4a#", "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a#4a#a#4a#a#4a#" + "'", str2, "a#4a#a#4a#a#4a#");
    }

    @Test
    public void test08020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08020");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hhhhhhhhhhhhhhhhhhhhh1.0?10.0?0.0hhhhhhhhhhhhhhhhhhhhh");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08021");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("6553351005156553356553350", "a6 6#646a6#", 51);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "6553351005156553356553350" + "'", str3, "6553351005156553356553350");
    }

    @Test
    public void test08022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08022");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "ah4hi!4ha", (java.lang.CharSequence) "\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.sTRING;CLASS [lJAVA.LANG.sTRING;CLASS [lJAVA#", (-53));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08023");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#", 54);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#" + "'", str2, "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#");
    }

    @Test
    public void test08024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08024");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999", "class [Ljava.lang.Strin------class [Ljava.lang.Strin", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999" + "'", str3, "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999");
    }

    @Test
    public void test08025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08025");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("A          ...A", "-52");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "A          ...A" });
    }

    @Test
    public void test08026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08026");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("AH H#H4HAH#\\U0020", "             \0010034\001              ", "hi!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test08027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08027");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("hi!", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "-1.0\r10.0\r0.0");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA", (java.lang.CharSequence[]) strArray3);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.constant.Constable[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "hi" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi" + "'", str7, "hi");
    }

    @Test
    public void test08028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08028");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("ACLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;A", "HI!                                 \\U000D                                 hi!              ", "141004100410                                                   u0034                                                    141004100410");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 37??HI!                                 \\U000D                                 hi!              ??                                     ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08029");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("65533\r4\r4\r65533\r65533", "H45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48H", "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r4\r4\r65533\r65533" + "'", str3, "65533\r4\r4\r65533\r65533");
    }

    @Test
    public void test08030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08030");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08031");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("!HI!HI!", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!HI!HI!" + "'", str2, "!HI!HI!");
    }

    @Test
    public void test08032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08032");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("-110101101-1", (int) 'c', (-53));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08033");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("1 1- 1 -1 -1 -                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1 1- 1 -1 -1 -                                   " + "'", str1, "1 1- 1 -1 -1 -                                   ");
    }

    @Test
    public void test08034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08034");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08035");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("6553311001116553316553310", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6553311001116553316553310" + "'", str2, "6553311001116553316553310");
    }

    @Test
    public void test08036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08036");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "!IH\\u0034ih!i");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08037");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("00340034003400340034                                                                                                                ", 'f');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "00340034003400340034                                                                                                                " + "'", str2, "00340034003400340034                                                                                                                ");
    }

    @Test
    public void test08038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08038");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003", "", "HI!\rHI!\r\r\r\rHI!HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003" + "'", str3, "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
    }

    @Test
    public void test08039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08039");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000\ufffdd\001\ufffd\ufffd\000\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0004aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08040");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("classa7i.ha6h.ha33.ha3i.ha6h.h", "a\\ \\#\\4\\a\\#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08041");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("97! !1065533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533", '-');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "97! !1065533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533" });
    }

    @Test
    public void test08042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08042");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA444444444444444444HI!-141004100410HI!", "6553351005156553356553350");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08043");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "                                        A\000 \000#\0004\000A\000#                                         ");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 92 + "'", int1 == 92);
    }

    @Test
    public void test08044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08044");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOf(charSequence0, (java.lang.CharSequence) "1003131");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08045");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test08046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08046");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "-1.0410.040.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08047");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "                                                   u0034                                                    ", (java.lang.CharSequence) "falseafalseafalse");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 108 + "'", int2 == 108);
    }

    @Test
    public void test08048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08048");
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray7);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray7);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-141004100410" + "'", str8, "-141004100410");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "!" + "'", str9, "!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#" + "'", str12, "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
    }

    @Test
    public void test08049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08049");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence0, (java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08050");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\\u0061AAAAAAAAAA\\u0061", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0061AAAAAAAAAA\\u0061" + "'", str2, "\\u0061AAAAAAAAAA\\u0061");
    }

    @Test
    public void test08051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08051");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", "                                 \\U000D                                 \001\ufffd\ufffd");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str2, "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test08052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08052");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08053");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", "\001\n\ufffd\n\ufffd\001", 57);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str4, "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test08054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08054");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", (-6));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     " + "'", str2, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ");
    }

    @Test
    public void test08055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08055");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("HI! hi! HI!", "100H10H100H0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI! hi! HI!" + "'", str2, "HI! hi! HI!");
    }

    @Test
    public void test08056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08056");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "!", 1);
        java.lang.Class<?> wildcardClass4 = strArray3.getClass();
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" });
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test08057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08057");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08058");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001", charArray11);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "#", charArray11);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\n", charArray11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(charArray11, '9', 67, 301);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 301");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test08059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08059");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649", "false\\false\\false", (-5));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649" + "'", str3, "5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649");
    }

    @Test
    public void test08060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08060");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08061");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u0048", "HI!\rhi!\r\r\r\rHI!");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("          ", "");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, 'a', (int) '4', 100);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray8);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray8);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#", strArray5, strArray8);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-1.0\r10.0\r0.0", (java.lang.CharSequence[]) strArray8);
        java.lang.String[] strArray19 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("4979741044105433", "          ...");
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", strArray8, strArray19);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\\u0048" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "          " });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#" + "'", str15, "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n \000#");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "4979741044105433" });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str20, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test08062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08062");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#", "", 63);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000", "\000#\0004\000A\000#" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test08063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08063");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa", "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI", (-8));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa" + "'", str3, "aaaaaaaaa\\u005caaaaaaaaaaaa\r65533\r65533\r65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaa");
    }

    @Test
    public void test08064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08064");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "!ih444444444444444444HI!-141004100410HI!", (-73));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str3, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test08065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08065");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452" + "'", str1, "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
    }

    @Test
    public void test08066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08066");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan", (java.lang.CharSequence) "117a48a48a51a52a65533a100a1a65533a65533a0a92a117a48a48a51a52");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08067");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f", "48a48a51a52a65533a100a1a65533a65533a0a92a117");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f" + "'", str2, "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f");
    }

    @Test
    public void test08068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08068");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "9I!hi!9I!                                                               ", "!a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08069");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("aI I#I4IaI#", "-1\n100\n1\n-1\n-1\n0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\n100\n1\n-1\n-1\n0aI I#I4IaI#-1\n100\n1\n-1\n-1\n0" + "'", str2, "-1\n100\n1\n-1\n-1\n0aI I#I4IaI#-1\n100\n1\n-1\n-1\n0");
    }

    @Test
    public void test08070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08070");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("555555555555555555555555555555555555555555555555", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "                                       \\u0034", 332);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "555555555555555555555555555555555555555555555555" + "'", str4, "555555555555555555555555555555555555555555555555");
    }

    @Test
    public void test08071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08071");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'c');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0063" + "'", str1, "\\u0063");
    }

    @Test
    public void test08072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08072");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex('i');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08073");
        java.lang.CharSequence charSequence1 = null;
        char[] charArray17 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray17);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray17);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.valueOf(charArray17);
        int int21 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray17);
        boolean boolean22 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray17);
        int int23 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray17);
        int int24 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!-141...", charArray17);
        int int25 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U000D", charArray17);
        int int26 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence1, 10, charArray17);
        java.lang.String str28 = org.apache.commons.lang3.StringUtils.join(charArray17, 'c');
        boolean boolean29 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r", charArray17);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "a #4a#" + "'", str20, "a #4a#");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 5 + "'", int24 == 5);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "ac c#c4cac#" + "'", str28, "ac c#c4cac#");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test08074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08074");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("-          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0", "\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.", "");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test08075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08075");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32a32a32a32a32a32a32a32a32a32a32a32a32a1a48a48a51a52a1a32a32a32a32a32a32a32a32a32a32a32a32a32a32", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a #4a#" + "'", str12, "a #4a#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a #4a#" + "'", str13, "a #4a#");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a #4a#" + "'", str14, "a #4a#");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
    }

    @Test
    public void test08076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08076");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(302);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08077");
        java.lang.CharSequence charSequence4 = null;
        java.lang.CharSequence charSequence5 = null;
        char[] charArray13 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray13, '\000');
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence5, charArray13);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone(charSequence4, charArray13);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "#", charArray13);
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", charArray13);
        int int21 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", charArray13);
        boolean boolean22 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003", charArray13);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str16, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test08078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08078");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence) "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08079");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\\', (int) '-', 56);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 56");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "falseafalseafalse" + "'", str7, "falseafalseafalse");
    }

    @Test
    public void test08080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08080");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("a3 3#343a3#", 'H');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a3 3#343a3#" + "'", str2, "a3 3#343a3#");
    }

    @Test
    public void test08081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08081");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0031", (int) '#', (-73));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08082");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("6");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6" + "'", str1, "6");
    }

    @Test
    public void test08083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08083");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i", 43, "0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i" + "'", str3, "-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0!ihHI\\u0034!i");
    }

    @Test
    public void test08084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08084");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08085");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("HI!!ih!ih!ih!hi!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!HI!", 24);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!!ih!ih!ih!hi!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!HI!" + "'", str2, "HI!!ih!ih!ih!hi!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!!ih!ih!ih!HI!");
    }

    @Test
    public void test08086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08086");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000-------------------------------140404104-1------------------------------\000#\0004\000A\000#", "A\\ \\#\\4\\A\\#");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A\\ \\#\\4\\A\\#");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08087");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "               HI               ", charArray9);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray9, '6');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a #4a#" + "'", str12, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a6 6#646a6#" + "'", str15, "a6 6#646a6#");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
    }

    @Test
    public void test08088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08088");
        char[] charArray10 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (int) (byte) 100, charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.valueOf(charArray10);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "4----1.0#72.0#0.0#-13.0#101.0-----4", (-9), charArray10);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u31", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + " \000#\n" + "'", str12, " \000#\n");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + " \000#\n" + "'", str14, " \000#\n");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 8 + "'", int15 == 8);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
    }

    @Test
    public void test08089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08089");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08090");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 67, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08091");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((-10));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08092");
        char[] charArray3 = new char[] { ' ' };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray3, 'a');
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray3);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "65533I100I1I65533I65533I0HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", charArray3);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + " " + "'", str5, " ");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test08093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08093");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\", 98, '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str3, "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test08094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08094");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("-52-110101101-1", 238, (-69));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test08095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08095");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "97110411051197", (java.lang.CharSequence) "HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444HI\001HI!\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08096");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("4.2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "4", ".", "2", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "1", ".", "0472", ".", "040", ".", "04", "-", "13", ".", "04101", ".", "0" });
    }

    @Test
    public void test08097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08097");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("                                             034                                                    ", "a1 100 1 -1 -1 0                                   a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                             034                                                    " + "'", str2, "                                             034                                                    ");
    }

    @Test
    public void test08098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08098");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("10f0f-1f0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10f0f-1f" + "'", str1, "10f0f-1f");
    }

    @Test
    public void test08099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08099");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str1, "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test08100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08100");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("10h0h-1h", "");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "10h0h-1h" });
    }

    @Test
    public void test08101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08101");
        short[] shortArray4 = new short[] { (short) 10, (short) 0, (short) -1, (short) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, ' ');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'f', 755, (int) '\n');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 10");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 10, (short) 0, (short) -1, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "10 0 -1 0" + "'", str6, "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "10a0a-1a0" + "'", str8, "10a0a-1a0");
    }

    @Test
    public void test08102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08102");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-1.0\n10.0\n0.0", "65533 aaaaaaaaaaaa\\u005caaaaaaaaaaaa aaaaaaaaaaaa\\u005caaaaaaaaaaaa", (-17));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1.", "\n1", ".", "\n", ".", "" });
    }

    @Test
    public void test08103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08103");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\r-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0", 'H');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\r' + "'", char2 == '\r');
    }

    @Test
    public void test08104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08104");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("00340034003400340034                                                                                                                ", "HI\001HIH\001\\u0020", (-40));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "00340034003400340034                                                                                                                " });
    }

    @Test
    public void test08105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08105");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.Class<?> wildcardClass4 = strArray3.getClass();
        float[] floatArray8 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(floatArray8, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(floatArray8, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.Class<?> wildcardClass15 = floatArray8.getClass();
        java.lang.String[] strArray17 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray17);
        java.lang.Class<?> wildcardClass19 = strArray17.getClass();
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray20 = new java.lang.reflect.GenericDeclaration[] { wildcardClass4, wildcardClass15, wildcardClass19 };
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(genericDeclarationArray20);
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) genericDeclarationArray20, "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#", 51, (-68));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(wildcardClass4);
        org.junit.Assert.assertNotNull(floatArray8);
        org.junit.Assert.assertArrayEquals(floatArray8, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1.0\00010.0\0000.0" + "'", str10, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(wildcardClass15);
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertNotNull(genericDeclarationArray20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;" + "'", str21, "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
    }

    @Test
    public void test08106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08106");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "00000000000000000000000000000000000000000A\\ \\#\\4\\A\\#", 101, (-40));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08107");
        char[] charArray11 = new char[] { 'I', '0', 'I', '!' };
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-32), charArray11);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "                                 D000U\\                                 ", (int) '4', charArray11);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\\u0000", charArray11);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA", charArray11);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray11, 'h');
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'I', '0', 'I', '!' });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 101 + "'", int12 == 101);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Ih0hIh!" + "'", str17, "Ih0hIh!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test08108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08108");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08109");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0", 'f');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0" });
    }

    @Test
    public void test08110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08110");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('f');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'f' + "'", char1 == 'f');
    }

    @Test
    public void test08111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08111");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('i');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08112");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\u0001");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HIaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray2);
        int int4 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u0001" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test08113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08113");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (java.lang.CharSequence) "HI!-141...#", (int) 'H');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08114");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", (java.lang.CharSequence) "\\u0000fu0034", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08115");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "\\u002332.0\r1.0\r100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test08116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08116");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('U');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08117");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("IIIIIIIahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "IIIIIIIahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" });
    }

    @Test
    public void test08118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08118");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("65533\r100\r1\r65533\r65533\r0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence[]) strArray4);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, '4');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, "-1I100I1I-1I-1I0", 301, (-32));
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "65533\r", "\r", "\r65533\r65533\r" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str5, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533\r4\r4\r65533\r65533\r" + "'", str7, "65533\r4\r4\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test08119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08119");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "117I48aI51I52");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test08120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08120");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi" + "'", str1, "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi");
    }

    @Test
    public void test08121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08121");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "a", '0');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08122");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", 'a');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001" });
    }

    @Test
    public void test08123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08123");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str1, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test08124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08124");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI" + "'", str2, "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI");
    }

    @Test
    public void test08125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08125");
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
        boolean boolean33 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray25);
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
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test08126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08126");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "10h0h-1h0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '-');
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.joinWith("-71.0a60.0a33.0a31.0a60.0", (java.lang.Object[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str5, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str7, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test08127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08127");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "ac c#c4cac#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08128");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("666-1\n1\n0\n10");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "666", "-", "1", "\n", "1", "\n", "0", "\n", "10" });
    }

    @Test
    public void test08129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08129");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((-103));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08130");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\\U000D", "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 302, 6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissing("\\HI\001HI!\\", (java.lang.CharSequence) "false\001false\001false", (java.lang.CharSequence[]) strArray4);
        java.lang.CharSequence charSequence10 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "D" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\\HI\001HI!\\false\001false\001false" + "'", str9, "\\HI\001HI!\\false\001false\001false");
        org.junit.Assert.assertEquals("'" + charSequence10 + "' != '" + "D" + "'", charSequence10, "D");
    }

    @Test
    public void test08131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08131");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan" + "'", str1, "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan");
    }

    @Test
    public void test08132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08132");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                  ...", (int) '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A" + "'", str2, "A");
    }

    @Test
    public void test08133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08133");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\\u000a");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\\u000a" });
    }

    @Test
    public void test08134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08134");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;", "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", 70);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "CLASS [LJAVA.LANG.STR", "NG;CLASS [LJAVA.LANG.STR", "NG;" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "CLASS [LJAVA.LANG.STR" + "'", str4, "CLASS [LJAVA.LANG.STR");
    }

    @Test
    public void test08135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08135");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('-');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08136");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", "555555555555555555555555555555555555555555555555", "340");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!" + "'", str3, "\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!");
    }

    @Test
    public void test08137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08137");
        byte[] byteArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(byteArray0, 'c');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test08138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08138");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '4');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\000', 2, 0);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '1', 35, (-55));
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.join(longArray5, '0', 17, (-49));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = org.apache.commons.lang3.StringUtils.join(longArray5, '!', (-91), (-300));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -91");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "104-145241432" + "'", str11, "104-145241432");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test08139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08139");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("10a0a-1a099", (-28), "ava");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10a0a-1a099" + "'", str3, "10a0a-1a099");
    }

    @Test
    public void test08140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08140");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("65533I100I1I65533I65533I0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533i100i1i65533i65533i0" + "'", str2, "65533i100i1i65533i65533i0");
    }

    @Test
    public void test08141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08141");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh", 'A');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh" + "'", str2, "hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh");
    }

    @Test
    public void test08142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08142");
        float[] floatArray5 = new float[] { (-71), 60, 33, 31, 60 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray5, '\r');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray5, 'a');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray5, 'i');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray5, '6', 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 100");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { (-71.0f), 60.0f, 33.0f, 31.0f, 60.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-71.0\r60.0\r33.0\r31.0\r60.0" + "'", str7, "-71.0\r60.0\r33.0\r31.0\r60.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-71.0a60.0a33.0a31.0a60.0" + "'", str9, "-71.0a60.0a33.0a31.0a60.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-71.0i60.0i33.0i31.0i60.0" + "'", str11, "-71.0i60.0i33.0i31.0i60.0");
    }

    @Test
    public void test08143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08143");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08144");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("#a\000 \000#\0004\000a\000");
        java.lang.String[] strArray12 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "");
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray14);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray14);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray14);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a #4a#", (java.lang.CharSequence[]) strArray14);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray14);
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.stripAll(strArray14, "\\!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("-1.0I10.0I0.", strArray2, strArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 2 vs 6");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "#a\000", "\000#\0004\000a\000" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "I!" + "'", str16, "I!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] { "HI", "hi", "", "", "", "HI" });
    }

    @Test
    public void test08145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08145");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01", "\n");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01" + "'", str2, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01");
    }

    @Test
    public void test08146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08146");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih \n\000\n#\n", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08147");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "-1a010a0a", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08148");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("HI!\rhi!\r\r\r\rHI!HI", "-1.0I10.0I0.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\rhi!\r\r\r\rHI!HI" + "'", str2, "HI!\rhi!\r\r\r\rHI!HI");
    }

    @Test
    public void test08149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08149");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa                ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08150");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08151");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;", 314);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;" + "'", str2, "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
    }

    @Test
    public void test08152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08152");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'f');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '0', 53, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 35");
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
    public void test08153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08153");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("HI!\nhi!\n\n\n\nHI!", "-1-100-100-10");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: -1-100-100-10");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08154");
        long[] longArray3 = new long[] { 100, 1, 1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(longArray3, 'a', (int) (byte) 1, (int) (short) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray3, 'h', 22, (-32));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray3, '1', 91, (int) (byte) 0);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray3, '.');
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "100.1.1" + "'", str17, "100.1.1");
    }

    @Test
    public void test08155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08155");
        int int3 = org.apache.commons.lang3.StringUtils.compare("HI!5hi!5555HI!", "\\u0069", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-20) + "'", int3 == (-20));
    }

    @Test
    public void test08156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08156");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000", "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-104) + "'", int2 == (-104));
    }

    @Test
    public void test08157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08157");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\\u0000                                                   u0034                                                    ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0000                                                   U0034                                                    " + "'", str2, "\\U0000                                                   U0034                                                    ");
    }

    @Test
    public void test08158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08158");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("65533\r65533\r4\r4\r65533\r", '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '6' + "'", char2 == '6');
    }

    @Test
    public void test08159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08159");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aI I#I4IaI", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aI I#I", "IaI" });
    }

    @Test
    public void test08160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08160");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "0\0011\001-1\001-1\0010-1\00110");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 48, 1, 49, 1, 45, 49, 1, 45, 49, 1, 48, 45, 49, 1, 49, 48 });
    }

    @Test
    public void test08161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08161");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\\');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1a0a0a10a-1" + "'", str11, "-1a0a0a10a-1");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1\\0\\0\\10\\-1" + "'", str13, "-1\\0\\0\\10\\-1");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1a0a0a10a-1" + "'", str15, "-1a0a0a10a-1");
    }

    @Test
    public void test08162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08162");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(6);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08163");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'c', 64, 216);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 216");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test08164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08164");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", 238, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08165");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;#" + "'", str2, "#class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;#");
    }

    @Test
    public void test08166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08166");
        byte[] byteArray0 = new byte[] {};
        byte[] byteArray1 = new byte[] {};
        byte[] byteArray2 = new byte[] {};
        byte[] byteArray3 = new byte[] {};
        byte[] byteArray4 = new byte[] {};
        byte[] byteArray5 = new byte[] {};
        byte[][] byteArray6 = new byte[][] { byteArray0, byteArray1, byteArray2, byteArray3, byteArray4, byteArray5 };
        byte[][][] byteArray7 = new byte[][][] { byteArray6 };
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray7);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertNotNull(byteArray7);
    }

    @Test
    public void test08167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08167");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("f-1A0A0A10A-1f", "\\u000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "f-1A0A0A10A-1f" + "'", str2, "f-1A0A0A10A-1f");
    }

    @Test
    public void test08168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08168");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "!HI4300U\\hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08169");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.", "ava", 402);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0." });
    }

    @Test
    public void test08170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08170");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray16);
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
    public void test08171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08171");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("class[Ljava.lang.String;class[Cclass[Iclass[Ljava.lang.String;class[Ljava.lang.String;ahh#h4hah#");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'c' + "'", char1 == 'c');
    }

    @Test
    public void test08172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08172");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("ahi!aahi!aahi!aahi!aah...", "\\u002332.0\r1.0\r100.0");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray2);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "ahi!aahi!aahi!aahi!aah..." });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!aahi!aahi!aahi!aah..." + "'", str4, "ahi!aahi!aahi!aahi!aah...");
    }

    @Test
    public void test08173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08173");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa           ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08174");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "-1h100h1h-1h-1h0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08175");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("-1.0010.000.0", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0010.000.0" + "'", str2, "-1.0010.000.0");
    }

    @Test
    public void test08176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08176");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "5533\000#\000#55335533", (java.lang.CharSequence) "0A0A10A-1-1A0A0A10A-1-1A0A0A4HI!4", 9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08177");
        byte[] byteArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(byteArray0, 'A', (int) (short) 1, (int) (short) 10);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test08178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08178");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring(" \n\000\n#\n", (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08179");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------", "a #4a#HIa #4a#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------" + "'", str2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------");
    }

    @Test
    public void test08180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08180");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) " \n\000\n#\n\n100", (java.lang.CharSequence) "HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08181");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08182");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("D000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\", "!IH!IH!IH!", "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test08183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08183");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("-1.0\00010.0\0000.", "100h10h100h0", 43);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-", ".", "\000", ".", "\000", "." });
    }

    @Test
    public void test08184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08184");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0", "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test08185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08185");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("100\n1\n", "a #4a#", 85);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "100\n1\n" + "'", str3, "100\n1\n");
    }

    @Test
    public void test08186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08186");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("6", (-32));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6" + "'", str2, "6");
    }

    @Test
    public void test08187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08187");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("...4444444...");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, 'c');
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "...", "4444444", "..." });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "...c4444444c..." + "'", str3, "...c4444444c...");
    }

    @Test
    public void test08188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08188");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "0.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0" + "'", str2, "0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0");
    }

    @Test
    public void test08189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08189");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314", 91);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314" + "'", str2, "4aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00314");
    }

    @Test
    public void test08190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08190");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000\ufffdd\001\ufffd\ufffd\000\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0004aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000\ufffdd\001\ufffd\ufffd\000\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0004aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000\ufffdd\001\ufffd\ufffd\000\\u\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0004aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test08191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08191");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("a#4a#", 'a');
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "          49 48 49 48 48 48 48 49 5");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "#4", "#" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "#", "#" });
    }

    @Test
    public void test08192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08192");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'I');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, '9');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'f', 52, 33);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 33");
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
    }

    @Test
    public void test08193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08193");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("!hi4300u\\hi!", "\\u0039");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!hi4300u\\hi!" + "'", str2, "!hi4300u\\hi!");
    }

    @Test
    public void test08194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08194");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", (java.lang.CharSequence) "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08195");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 1, (short) 0, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'f');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\001');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray4, '-');
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 1, (short) 0, (short) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1\n1\n0\n10" + "'", str6, "-1\n1\n0\n10");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1f1f0f10" + "'", str8, "-1f1f0f10");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1\0011\0010\00110" + "'", str10, "-1\0011\0010\00110");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1-1-0-10" + "'", str12, "-1-1-0-10");
    }

    @Test
    public void test08196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08196");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!a#4a#\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111", "100310310030\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#100310310030");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test08197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08197");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars(" \n444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444\n ", '4', '1');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n " + "'", str3, " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n ");
    }

    @Test
    public void test08198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08198");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("00000340000000034000000003400000000340000000034000", 280, '6');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0000034000000003400000000340000000034000000003400066666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666" + "'", str3, "0000034000000003400000000340000000034000000003400066666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666");
    }

    @Test
    public void test08199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08199");
        char[] charArray6 = new char[] { '#', '1', '-' };
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", 86, charArray6);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "HI\001HIH\001", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { '#', '1', '-' });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 130 + "'", int7 == 130);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test08200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08200");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("c", "1", "97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "c" + "'", str3, "c");
    }

    @Test
    public void test08201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08201");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("class [Ljava.lang.String;class [I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class[Ljava.lang.String;class[I" + "'", str1, "class[Ljava.lang.String;class[I");
    }

    @Test
    public void test08202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08202");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("HI!-141...");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!-141..." + "'", str1, "HI!-141...");
    }

    @Test
    public void test08203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08203");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("0.0", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "\\U0034\\U0034\\U032.0\\1.0\\100.0\\U0034\\U0034\\U00");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0.0" + "'", str3, "0.0");
    }

    @Test
    public void test08204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08204");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("4                                                    ", (-5), (-31));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08205");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '\000', (int) (short) 1, (int) '4');
        boolean boolean20 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.appendIfMissing("        ...", (java.lang.CharSequence) "ava", (java.lang.CharSequence[]) strArray12);
        java.lang.CharSequence charSequence22 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "hi!\000\000\000\000HI!" + "'", str19, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "        ..." + "'", str21, "        ...");
        org.junit.Assert.assertEquals("'" + charSequence22 + "' != '" + "HI!" + "'", charSequence22, "HI!");
    }

    @Test
    public void test08206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08206");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "0004300000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08207");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("HI!5hi!5555HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!5hi!5555HI!" + "'", str1, "HI!5hi!5555HI!");
    }

    @Test
    public void test08208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08208");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020a", "A          ...A", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 16");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08209");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOf(charSequence0, (java.lang.CharSequence) "HIaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 130);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08210");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("IH!IH!IH!!i!", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IH!IH!IH!!i!" + "'", str2, "IH!IH!IH!!i!");
    }

    @Test
    public void test08211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08211");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "ffff\rfff\rfffff");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08212");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("false\\false\\false", "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;" + "'", str2, "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
    }

    @Test
    public void test08213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08213");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("A0 0#040A0#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "000400" + "'", str1, "000400");
    }

    @Test
    public void test08214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08214");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "0", ".", "0", "IIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\\", "U", "0034", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "0", ".", "0" });
    }

    @Test
    public void test08215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08215");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        int int7 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", (java.lang.Object[]) strArray6);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-19100919-19-190", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 30 + "'", int7 == 30);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\r\r" + "'", str8, "\r\r");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" + "'", str10, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test08216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08216");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 0, 98);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08217");
        int int2 = org.apache.commons.lang3.CharUtils.compare('0', 'f');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-54) + "'", int2 == (-54));
    }

    @Test
    public void test08218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08218");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '!');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'H', (int) (byte) 10, 306);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 306");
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
    public void test08219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08219");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("-1.0410.040.0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0410.040.0" + "'", str2, "-1.0410.040.0");
    }

    @Test
    public void test08220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08220");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0", "1!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!32.0#1.0#100.01");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0" + "'", str2, "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0");
    }

    @Test
    public void test08221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08221");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", 238, "100H1H1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1" + "'", str3, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1H1100H1");
    }

    @Test
    public void test08222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08222");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test08223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08223");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("C", 4, 104);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test08224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08224");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) ' ', 68);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 68 + "'", int2 == 68);
    }

    @Test
    public void test08225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08225");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "          49 48 49 48 48 48 48 49 5\000\\\ufffdD\001\ufffd\ufffd\000\\U0034AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\\ufffdD\001\ufffd\ufffd\000\\U0034          49 48 49 48 48 48 48 49 5");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08226");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.toString(byteArray6, " 034 ");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message:  034 ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1h100h1h-1h-1h0" + "'", str10, "-1h100h1h-1h-1h0");
    }

    @Test
    public void test08227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08227");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014", "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 67);
        int int4 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test08228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08228");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\\U000D\rHI\\u0000                              ", (java.lang.CharSequence) "100#10#100#0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08229");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("410-141004100410-141004100410HI!", "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-50) + "'", int3 == (-50));
    }

    @Test
    public void test08230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08230");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHCLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08231");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("\001\n\ufffd\n\ufffd\001", (-21));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08232");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", 389);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08233");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("44", (java.lang.CharSequence) "1004141", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "100414144" + "'", str3, "100414144");
    }

    @Test
    public void test08234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08234");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u0068", "hi!", 0);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("", (java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray6);
        int int8 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI" + "'", str7, "HI");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
    }

    @Test
    public void test08235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08235");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("\\u0001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0001" + "'", str1, "\\u0001");
    }

    @Test
    public void test08236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08236");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("-1.0\\10.0\\0.0", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\\10.0\\0.0" + "'", str2, "-1.0\\10.0\\0.0");
    }

    @Test
    public void test08237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08237");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("HI", (-31));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08238");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08239");
        float[] floatArray2 = new float[] { 13, 1L };
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(floatArray2, 'A');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(floatArray2, '#', (-49), 61);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -49");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray2);
        org.junit.Assert.assertArrayEquals(floatArray2, new float[] { 13.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "13.0A1.0" + "'", str4, "13.0A1.0");
    }

    @Test
    public void test08240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08240");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("", "\\HI\001HI!\\false\001false\001false", "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test08241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08241");
        byte[] byteArray1 = new byte[] { (byte) 10 };
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(byteArray1, '-');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(byteArray1, '\\', 150, 0);
        java.lang.Class<?> wildcardClass8 = byteArray1.getClass();
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 10 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10" + "'", str3, "10");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test08242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08242");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "100414144", (java.lang.CharSequence) "0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0", 34);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08243");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str2, "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test08244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08244");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", (java.lang.CharSequence) "0000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08245");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI! \\U000D hi! \\U000D \\U000D \\U000D \\U000D HI!", 0, (-47));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08246");
        long[] longArray3 = new long[] { 100, 1, 1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(longArray3, 'a', (int) (byte) 1, (int) (short) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray3, 'h', 22, (-32));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray3, 'a');
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "100a1a1" + "'", str13, "100a1a1");
    }

    @Test
    public void test08247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08247");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\n');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test08248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08248");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("-71.0\r60.0\r33.0\r31.0\r60.0", "\n\n\n\n\n\n\n\n\n\n\nahi!aahi!aahi!aahi!aah...\n\n\n\n\n\n\n\n\n\n\n\n", "1.0472.040.04");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-71.0\r60.0\r33.0\r31.0\r60.0" + "'", str3, "-71.0\r60.0\r33.0\r31.0\r60.0");
    }

    @Test
    public void test08249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08249");
        char[] charArray1 = new char[] { '\n' };
        char[] charArray3 = new char[] { '\n' };
        char[][] charArray4 = new char[][] { charArray1, charArray3 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray4);
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] { '\n' });
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { '\n' });
        org.junit.Assert.assertNotNull(charArray4);
    }

    @Test
    public void test08250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08250");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("-1 100 1 -1 -1 0", "U002332.0\r1.0\r100.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1 100 1 -1 -1 0" + "'", str2, "-1 100 1 -1 -1 0");
    }

    @Test
    public void test08251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08251");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str1, "1.0 72.0 0.0 -13.0 101.0");
    }

    @Test
    public void test08252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08252");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) 'U');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test08253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08253");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("5705505204904805205204904805305205105105205705504504905204805204805204904805204504903203203203203203203203203203203203203203203203203203203203203209201170480480480100032032032032032032032032032032032032032032032032032032032032032045049052048052048052049048052045049045049052048052048052049048052045049", '#');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "5705505204904805205204904805305205105105205705504504905204805204805204904805204504903203203203203203203203203203203203203203203203203203203203203209201170480480480100032032032032032032032032032032032032032032032032032032032032032045049052048052048052049048052045049045049052048052048052049048052045049" });
    }

    @Test
    public void test08254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08254");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", (java.lang.CharSequence) "655", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08255");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("D000U\\");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "d000u\\" + "'", str1, "d000u\\");
    }

    @Test
    public void test08256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08256");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa", "-1.0\00010.0\0000.0", "CLASS [LJAVA.LANG.STR");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa" + "'", str3, "101.0-----65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
    }

    @Test
    public void test08257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08257");
        char[] charArray8 = new char[] { ' ' };
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(charArray8, 'a');
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray8);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray8);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) (byte) 10, charArray8);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray8, '-', 96, 0);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "                                 D000U\\                                 ", charArray8);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ihHI\\u0034!ih", 38, charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + " " + "'", str10, " ");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 33 + "'", int18 == 33);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
    }

    @Test
    public void test08258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08258");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\000");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\000" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08259");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08260");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, ' ');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\\');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test08261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08261");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132", 42, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132" + "'", str3, "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132");
    }

    @Test
    public void test08262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08262");
        int int3 = org.apache.commons.lang3.StringUtils.compare("-1.0a10.0a0.0", "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 13 + "'", int3 == 13);
    }

    @Test
    public void test08263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08263");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", '0');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\0011\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149" + "'", str2, "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\0011\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
    }

    @Test
    public void test08264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08264");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'U');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0U1.0U100.0" + "'", str7, "32.0U1.0U100.0");
    }

    @Test
    public void test08265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08265");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray12);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "0034", (java.lang.CharSequence[]) strArray12);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '.', (-104), 111);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -104");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!hi!HI!" + "'", str15, "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test08266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08266");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("0\0011\001-1\001-1\0010-1\00110");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0\0011\001-1\001-1\0010-1\00110" + "'", str1, "0\0011\001-1\001-1\0010-1\00110");
    }

    @Test
    public void test08267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08267");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) " 9701040105033097 ", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08268");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny(charSequence0, (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08269");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava30\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\523ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3", 295);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase(" \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n ", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
// flaky "1) test08269(org.apache.commons.lang3.StringUtilsRandoopTest16)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str6, " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test08270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08270");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 5);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08271");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("A0 0#040A0#", "-1.010.00.0", "\\u0061AAAAAAAAAA\\u0061");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A0 0#040A0#" + "'", str3, "A0 0#040A0#");
    }

    @Test
    public void test08272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08272");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.", "\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101." + "'", str2, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.");
    }

    @Test
    public void test08273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08273");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F", "023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F" + "'", str2, "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F");
    }

    @Test
    public void test08274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08274");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'A');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0041" + "'", str1, "\\u0041");
    }

    @Test
    public void test08275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08275");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("#...141-!IH#", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002#...141-!IH#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002#...141-!IH#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002");
    }

    @Test
    public void test08276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08276");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test08277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08277");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" });
    }

    @Test
    public void test08278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08278");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("AA1A-1-1AAA1A-1-1AAA", 238);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1A-1-1AAA1A-1-1AAAAA" + "'", str2, "1A-1-1AAA1A-1-1AAAAA");
    }

    @Test
    public void test08279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08279");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence0, "\\U002332.0\r1.0\r100.01.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08280");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------4" + "'", str2, "4-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------4");
    }

    @Test
    public void test08281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08281");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('3', (-62));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08282");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\\u0000", (java.lang.CharSequence) "                                                   u0034                                                    ", (java.lang.CharSequence[]) strArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "10a0a-1a0", (java.lang.CharSequence[]) strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ", (java.lang.CharSequence[]) strArray6);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               " });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str7, "\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test08283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08283");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "C");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08284");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI", "\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497\000\00034-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497" + "'", str3, "-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497\000\00034-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497");
    }

    @Test
    public void test08285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08285");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("a1 100 1 -1 -1 0                                   a", "1.0472.040.04-13.04101.0\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a1 100 1 -1 -1 0                                   a" + "'", str2, "a1 100 1 -1 -1 0                                   a");
    }

    @Test
    public void test08286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08286");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("48a48a51a52a65533a100a1a65533a65533a0a92a117", "D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08287");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "I!-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (java.lang.CharSequence) "4----1.0#72.0#0.0#-13.0#101.0-----4");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08288");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "\r-1.0\\10.0\\0.0\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08289");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("\0001.0#72.0#0.0#-13.0#101.0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\000' + "'", char1 == '\000');
    }

    @Test
    public void test08290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08290");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIhi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiHI!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hihi!" + "'", str1, "hi!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiHI!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hihi!");
    }

    @Test
    public void test08291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08291");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "1.0i72.0i0.0i-13.0i101.0", " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08292");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test08293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08293");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (int) '\n');
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "3100\n10\n100\n03", (java.lang.CharSequence[]) strArray4);
        java.lang.CharSequence charSequence7 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\n", "\n" });
        org.junit.Assert.assertNull(charSequence5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNull(charSequence7);
    }

    @Test
    public void test08294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08294");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("-1 100 1 -1 -1 0003416106-16106-161", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#", (-72));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "\r\r", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-1", "1", "1", "-1", "-1", "161", "6-161", "6-161" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test08295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08295");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '!' + "'", char1 == '!');
    }

    @Test
    public void test08296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08296");
        char[] charArray6 = new char[] { ' ' };
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(charArray6, 'a');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ih", charArray6);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray6, '\n');
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", charArray6);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) " 9701040105033097 ", (-32), charArray6);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " " + "'", str8, " ");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + " " + "'", str9, " ");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + " " + "'", str12, " ");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + " " + "'", str15, " ");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test08297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08297");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668", "100-105201032", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test08298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08298");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: d000u\\ 4300u\\???? d000u\\??????????????????????????????????????????????????????????????????????????");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08299");
        java.lang.CharSequence charSequence3 = null;
        java.lang.CharSequence charSequence4 = null;
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny(charSequence4, (java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("-140404104-1                     \\u000d                     -140404104-1", charSequence3, (java.lang.CharSequence[]) strArray8);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\001", (java.lang.CharSequence[]) strArray8);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, "-1.0010.000.0");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str10, "-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0." + "'", str13, "-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test08300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08300");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((int) '3');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08301");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", "\\U0066", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-60) + "'", int3 == (-60));
    }

    @Test
    public void test08302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08302");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "\\U0066");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08303");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("hI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!" + "'", str1, "hI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!");
    }

    @Test
    public void test08304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08304");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\n\n    \n\000\n#", (java.lang.CharSequence) "32a32a32a32a32a32a32a32a32a32a32a32a32a1a48a48a51a52a1a32a32a32a32a32a32a32a32a32a32a32a32a32a32");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08305");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", 266, 25);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08306");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\0011\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149", (java.lang.CharSequence) "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08307");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("141004100410                                                   u0034                                                    141004100410", "\n\n\n\n\n\n\n\n\n\n\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "0\000-1\0001\000100");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "141004100410                                                   u0034                                                    141004100410" + "'", str3, "141004100410                                                   u0034                                                    141004100410");
    }

    @Test
    public void test08308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08308");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('H');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "H" + "'", str1, "H");
    }

    @Test
    public void test08309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08309");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("                       \001\ufffd\ufffd\000\\u0034                        ", '1');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                       \001\ufffd\ufffd\000\\u0034                        " + "'", str2, "                       \001\ufffd\ufffd\000\\u0034                        ");
    }

    @Test
    public void test08310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08310");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020", (java.lang.CharSequence) "\\u0000");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.57d + "'", double2 == 0.57d);
    }

    @Test
    public void test08311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08311");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("I\\u0034!ih!ihH", "HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!", (int) 'i');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "               HI               ", (int) '\000', 6);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "u", "ih", "ih" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "u               HI               ih               HI               ih" + "'", str7, "u               HI               ih               HI               ih");
    }

    @Test
    public void test08312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08312");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "!ih\\U0034IH!I", (java.lang.CharSequence[]) strArray4);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, "HI\001HIH\001", 280, (-40));
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test08313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08313");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.countMatches(charSequence0, (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08314");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "a-1 13ava3");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08315");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08316");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("4                                                    ", "i!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4                                                    " + "'", str2, "4                                                    ");
    }

    @Test
    public void test08317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08317");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("HI! hi! HI!", "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", "HI!\001hi!\001\001\001\001HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI! hi! HI!" + "'", str3, "HI! hi! HI!");
    }

    @Test
    public void test08318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08318");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("HI!1aI I#I4IaI1hi!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!", (int) '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!HI!1aI I#I4IaI1hi" + "'", str2, "!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!HI!1aI I#I4IaI1hi");
    }

    @Test
    public void test08319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08319");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!" + "'", str1, "!");
    }

    @Test
    public void test08320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08320");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("#-1\001100\0011\001-1\001-1\0010#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#-1\001100\0011\001-1\001-1\0010#" + "'", str1, "#-1\001100\0011\001-1\001-1\0010#");
    }

    @Test
    public void test08321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08321");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "340", (java.lang.CharSequence) "HI\\u0000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08322");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("-1\0011\0010\00110", "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;" + "'", str2, "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
    }

    @Test
    public void test08323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08323");
        char[] charArray2 = new char[] {};
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.valueOf(charArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray2);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(charArray2, '0');
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", charArray2);
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] {});
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test08324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08324");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "0.0#0.01#0.1-");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 48, 46, 48, 35, 48, 46, 48, 49, 35, 48, 46, 49, 45 });
    }

    @Test
    public void test08325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08325");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "1.0h72.0h0.0h-13.0h101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08326");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray15);
        java.lang.String[] strArray17 = org.apache.commons.lang3.StringUtils.stripAll(strArray15);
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
    }

    @Test
    public void test08327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08327");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("65533a100a1a65533a65533a0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533a100a1a65533a65533a0" + "'", str2, "65533a100a1a65533a65533a0");
    }

    @Test
    public void test08328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08328");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '6');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6" + "'", str1, "6");
    }

    @Test
    public void test08329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08329");
        java.lang.CharSequence charSequence3 = null;
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray11, '\000');
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence3, charArray11);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023", (-55), charArray11);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "H45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48H", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str14, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test08330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08330");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "-141004100410 \000#", (java.lang.CharSequence) "321321321321321321321321321321321321321114814815115211132132132132132132132132132132132132132132classa7i.ha6h.ha33.ha3i.ha6h.h", 579);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08331");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray5);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "!" + "'", str7, "!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "!" });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test08332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08332");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", (-103));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str2, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test08333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08333");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("1.0I72.0I0.0I-13.0I101.0", "-140404104-1                     \\u000d                     -140404104-1");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0I72.0I0.0I-13.0I101.0" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test08334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08334");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("#\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n#", "HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08335");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "-71.0a60.0a33.0a31.0a60.0", (java.lang.CharSequence) "32", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08336");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "HI!-141...#", (java.lang.CharSequence) "-110101101-1", 48);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08337");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "d000u\\                                 iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii65533\r100\r1\r65533\r65533\r0iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", (java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08338");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", 369, '9');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" + "'", str3, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
    }

    @Test
    public void test08339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08339");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, ' ');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test08340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08340");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-190909109-1", (-231), 130);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08341");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '4', 266, (-6));
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test08342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08342");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#", "32.041.04100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#" + "'", str2, "#...141-!IH#HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0#...141-!IH#");
    }

    @Test
    public void test08343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08343");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("class-71.0a60.0a33.0a31.0a60.0", 23, "1.0#72.0#0.");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class-71.0a60.0a33.0a31.0a60.0" + "'", str3, "class-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test08344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08344");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533-100-1-65533-65533-0" + "'", str1, "65533-100-1-65533-65533-0");
    }

    @Test
    public void test08345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08345");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08346");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\1050330979701040\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-141004100410" + "'", str7, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "!" + "'", str8, "!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test08347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08347");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex(111);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08348");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray1);
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test08349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08349");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "03100\n10\n100\n030", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0a \000#\n!IH!IH!IH!", 68);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08350");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "                                                                                                   ...", (java.lang.CharSequence) "0001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08351");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("A023002300230023002300234    #A\000 \000#\0004\000A\000023002300230023002300234    A");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0230023002300230023002344023002300230023002300234" + "'", str1, "0230023002300230023002344023002300230023002300234");
    }

    @Test
    public void test08352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08352");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "a3 3#343a3#");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 97, 51, 32, 51, 35, 51, 52, 51, 97, 51, 35 });
    }

    @Test
    public void test08353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08353");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "97 104 105 33 97", 79);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\001\ufffd\ufffd\000\\u", "", "", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\001\ufffd\ufffd\000\\u\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str4, "\001\ufffd\ufffd\000\\u\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test08354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08354");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("4979741044105433", "hi!\000\000\000\000HI!6");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4979741044105433" + "'", str2, "4979741044105433");
    }

    @Test
    public void test08355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08355");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\0010034", (int) '0');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "034" + "'", str2, "034");
    }

    @Test
    public void test08356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08356");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray9);
        int int11 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray9);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence[]) strArray9);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "65533\r4\r4\r65533\r65533", (java.lang.CharSequence[]) strArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("1-15212", (java.lang.CharSequence) "100 1 -1 -1 0                                   a", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-141004100410" + "'", str10, "-141004100410");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "1-15212100 1 -1 -1 0                                   a" + "'", str14, "1-15212100 1 -1 -1 0                                   a");
    }

    @Test
    public void test08357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08357");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "HI!\000hi!\000\000\000\000HI!", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08358");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray3);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str4, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI!" + "'", str5, "HI!");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test08359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08359");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("HI\\u0034", "-140404104-1", (-44));
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "65533446553365533");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI\\u", "3" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI\\u655334465533655333" + "'", str7, "HI\\u655334465533655333");
    }

    @Test
    public void test08360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08360");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence) "32.0a1.0a100.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08361");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "-15100515-15-150", (java.lang.CharSequence) "...c4444444c...");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08362");
        java.lang.String[] strArray1 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray3 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray5 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray7 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[][] strArray8 = new java.lang.String[][] { strArray1, strArray3, strArray5, strArray7 };
        java.lang.String[] strArray10 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray12 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray14 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray16 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[][] strArray17 = new java.lang.String[][] { strArray10, strArray12, strArray14, strArray16 };
        java.lang.String[] strArray19 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray21 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray23 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[] strArray25 = new java.lang.String[] { "32.0#1.0#100.0" };
        java.lang.String[][] strArray26 = new java.lang.String[][] { strArray19, strArray21, strArray23, strArray25 };
        java.lang.String[][][] strArray27 = new java.lang.String[][][] { strArray8, strArray17, strArray26 };
        java.lang.String[][][][] strArray28 = new java.lang.String[][][][] { strArray27 };
        java.lang.String str29 = org.apache.commons.lang3.StringUtils.join(strArray28);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray25);
        org.junit.Assert.assertArrayEquals(strArray25, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertNotNull(strArray27);
        org.junit.Assert.assertNotNull(strArray28);
    }

    @Test
    public void test08363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08363");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", "", "1004141", 12);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097" + "'", str4, "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097");
    }

    @Test
    public void test08364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08364");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ", (java.lang.CharSequence) "HI\\u0000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08365");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("          ", "\\!");
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.appendIfMissing("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "ah h#h4hah#\\u0020", (java.lang.CharSequence[]) strArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEach("-1\0010\0010\00110\001-1", strArray2, strArray8);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "          " });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020" + "'", str10, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str11, "-1\0010\0010\00110\001-1");
    }

    @Test
    public void test08366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08366");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-1.0610.060.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08367");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens(" \000#", "\000", (-13));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "45545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { " ", "#" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test08368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08368");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 69 + "'", int1 == 69);
    }

    @Test
    public void test08369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08369");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\\\ufffdd\001\ufffd\ufffd\000\\u0034", 0, '0');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str3, "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test08370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08370");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I", "101000019741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "101000019741044105433497I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I101000019741044105433497" + "'", str2, "101000019741044105433497I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I101000019741044105433497");
    }

    @Test
    public void test08371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08371");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "0\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\52", 24);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08372");
        char[] charArray8 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "32.041.04100.0", charArray8);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "hhhhhhhh", charArray8);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "class[Ljava.lang.String;class[I", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test08373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08373");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\U0034\\U0034\\U032.0\\1.0\\100.0\\U0034\\U0034\\U00", 68);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08374");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "d000u\\                                 iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii65533\r100\r1\r65533\r65533\r0iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", (java.lang.CharSequence) "65533I100I1I65533I65533I0", 47);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08375");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u" + "'", str2, "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u");
    }

    @Test
    public void test08376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08376");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("-1\r100\r1\r-1\r-1\r0", "----------------------HIHIHIHIHIHIHIHIHIHI");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ----------------------HIHIHIHIHIHIHIHIHIHI");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08377");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('5');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08378");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0" + "'", str1, "101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
    }

    @Test
    public void test08379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08379");
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray7);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", (java.lang.CharSequence[]) strArray7);
        int int11 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "9741044105433497", (java.lang.CharSequence[]) strArray7);
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.splitByCharacterType("");
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("-1.0 10.0 0.0", strArray7, strArray13);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1.0 10.0 0.0" + "'", str14, "-1.0 10.0 0.0");
    }

    @Test
    public void test08380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08380");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("!ih444444444444444444HI!-141004100410HI!", "ah h#h4hah#", "-65533-");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test08381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08381");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("32.0#1.0#100.0", "92385348348348368332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332313-173-653-673-173-653-67303923117348348351352332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332332392385348348348368", 18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 281");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08382");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08383");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034", "1.0a72.0a0.0a-13.0a101.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034" + "'", str2, "\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034");
    }

    @Test
    public void test08384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08384");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("", '\\');
        int int4 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "-19100919-19-190", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test08385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08385");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08386");
        char[] charArray10 = new char[] { 'I', '0', 'I', '!' };
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-32), charArray10);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\\u000a", charArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray10, 'a');
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444", charArray10);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             ", charArray10);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\rah h#h4hah#\\u0020\r\r", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'I', '0', 'I', '!' });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 101 + "'", int11 == 101);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Ia0aIa!" + "'", str14, "Ia0aIa!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test08387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08387");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray4);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, 'H');
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034HI!", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!" + "'", str7, "hi!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test08388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08388");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("a \000#\na");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a \000#\na" + "'", str1, "a \000#\na");
    }

    @Test
    public void test08389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08389");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "ava", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "1.0472.040.04-13.04101.0", charArray10);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test08390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08390");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "65533\r", 238, 70);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08391");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("hi");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi" + "'", str1, "hi");
    }

    @Test
    public void test08392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08392");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\\u002332.0\r1.0\r100.01.0\00010.0\0000.0", "1.0a72.0a0.0a-13.0a101.");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 43 + "'", int2 == 43);
    }

    @Test
    public void test08393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08393");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\nahi!aahi!aahi!aahi!aah...\n\n\n\n\n\n\n\n\n\n\n\n", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 88);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08394");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '.', ' ');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '.' + "'", char2 == '.');
    }

    @Test
    public void test08395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08395");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", ' ', '1');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00001\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00001\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test08396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08396");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray12, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.stripAll(strArray21);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray12, strArray21);
        java.lang.String[] strArray33 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray35 = org.apache.commons.lang3.StringUtils.stripAll(strArray33, "");
        boolean boolean36 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray35);
        java.lang.String str37 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray35);
        java.lang.String str38 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray35);
        java.lang.String str42 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray35, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray44 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray45 = org.apache.commons.lang3.StringUtils.stripAll(strArray44);
        java.lang.String str46 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray35, strArray44);
        java.lang.String str48 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray44, "HI!-141004100410HI!");
        int int49 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray44);
        java.lang.String str50 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("55u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", strArray12, strArray44);
        boolean boolean51 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray12);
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
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "I!" + "'", str37, "I!");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "HI!" + "'", str38, "HI!");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "hi!\000\000\000\000HI!" + "'", str42, "hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str46, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + (-1) + "'", int49 == (-1));
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "55u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u" + "'", str50, "55u\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test08397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08397");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test08398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08398");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\U000D", "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 302, 6);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "D" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test08399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08399");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D", "lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D" + "'", str2, "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D");
    }

    @Test
    public void test08400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08400");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI", charArray10);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1 100 1 -1 -1 0                                   ", charArray10);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray10, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(charArray10, '\001', 14, (int) '9');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 57");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a   # 4 a #" + "'", str16, "a   # 4 a #");
    }

    @Test
    public void test08401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08401");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("               HI                              HI                              HI 32.0#1.0#100.0", "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "               HI                              HI                              HI 32.0#1.0#100.0" + "'", str2, "               HI                              HI                              HI 32.0#1.0#100.0");
    }

    @Test
    public void test08402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08402");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("", "\\u0055");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08403");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("!300U\\hi!10\n0\n-1\n0!300U\\hi!", (-22), 130);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08404");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08405");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("65533\r65533\r4\r4\r65533\r", (int) (short) 10, 'h');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r65533\r4\r4\r65533\r" + "'", str3, "65533\r65533\r4\r4\r65533\r");
    }

    @Test
    public void test08406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08406");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("100\n1\n1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10011" + "'", str1, "10011");
    }

    @Test
    public void test08407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08407");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("", "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ", (-59));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
    }

    @Test
    public void test08408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08408");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h4hi!4h", "#HI!-141...#", (int) '\\');
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.split("\\u0034", 'I');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;", strArray4, strArray7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 4 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "h", "hi", "", "h" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "\\u0034" });
    }

    @Test
    public void test08409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08409");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("32.031.03100.0", "3A-1-100-100-1A3");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 3A-1-100-100-1A3");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08410");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3" + "'", str1, "3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3");
    }

    @Test
    public void test08411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08411");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "a-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020a", (java.lang.CharSequence) "HI!HI!HI!HI!HI!H\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test08412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08412");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "105033097  9701040");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08413");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "-19100919-19-190");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 16 + "'", int1 == 16);
    }

    @Test
    public void test08414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08414");
        int int2 = org.apache.commons.lang3.StringUtils.compare("65533\r65533\r4\r4\r65533\r", "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-48) + "'", int2 == (-48));
    }

    @Test
    public void test08415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08415");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08416");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\001ahi0000a\001", (java.lang.CharSequence) "99310839731153115332391376310639731183973463108397311031033463833116311431053110310335939931083973115311533239137039931083973115311533239137631063973118397346310839731103103346383311631143105311031033593993108397311531153323913763106397311839734631083973110310334638331163114310531103103359", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08417");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "class [Ljava.", (java.lang.CharSequence) "a5 5#545a5#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08418");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("\\U0031", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U" + "'", str2, "\\U");
    }

    @Test
    public void test08419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08419");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '3', (int) 'A', 22);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 22");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "10a-1a52a1a32" + "'", str15, "10a-1a52a1a32");
    }

    @Test
    public void test08420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08420");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "1.0h72.0h0.0h-13.0h101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08421");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "a6 6#646a6#", (java.lang.CharSequence) "          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08422");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("A\000 \000#\0004\000A\000#", 55);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A\000 \000#\0004\000A\000#                                            " + "'", str2, "A\000 \000#\0004\000A\000#                                            ");
    }

    @Test
    public void test08423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08423");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter(" 105033097  9701040 ", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08424");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n ", (java.lang.CharSequence) "1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 308 + "'", int2 == 308);
    }

    @Test
    public void test08425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08425");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (int) '\n');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, 'f', 54, 42);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\n", "\n" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "" });
    }

    @Test
    public void test08426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08426");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("65533\r4\r4\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\r4\r4\r65533\r65533" + "'", str1, "65533\r4\r4\r65533\r65533");
    }

    @Test
    public void test08427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08427");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "10h0h-1h0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08428");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I", 0, "D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I" + "'", str3, "I132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!I");
    }

    @Test
    public void test08429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08429");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) '0', '4');
// flaky "2) test08429(org.apache.commons.lang3.StringUtilsRandoopTest16)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test08430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08430");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("13010");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "13010" });
    }

    @Test
    public void test08431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08431");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("-1 100 1 -1 -1 0                                   ", "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "65533I100I1I65533I65533I0", 18);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1 100 1 -1 -1 0                                   " + "'", str4, "-1 100 1 -1 -1 0                                   ");
    }

    @Test
    public void test08432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08432");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("10011", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10011" + "'", str2, "10011");
    }

    @Test
    public void test08433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08433");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "-1.0\00010.0\0000.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08434");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("65533\000#\000#6553365533", '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\000#\000#6553365533" + "'", str2, "65533\000#\000#6553365533");
    }

    @Test
    public void test08435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08435");
        int int3 = org.apache.commons.lang3.StringUtils.compare("-1A0A0A10A-1", "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 44 + "'", int3 == 44);
    }

    @Test
    public void test08436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08436");
        boolean[] booleanArray4 = new boolean[] { true, false, false, true };
        boolean[] booleanArray9 = new boolean[] { true, false, false, true };
        boolean[][] booleanArray10 = new boolean[][] { booleanArray4, booleanArray9 };
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(booleanArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(booleanArray10);
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { true, false, false, true });
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, false, false, true });
        org.junit.Assert.assertNotNull(booleanArray10);
    }

    @Test
    public void test08437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08437");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("!ih!ih!ih!", "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unescaped trailing backslash near index 24??d000u\\ 4300u\\???? d000u\\");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08438");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "iah4hi!4hai", (java.lang.CharSequence) "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\0011\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08439");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("          ", "\\!");
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray17 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray19 = org.apache.commons.lang3.StringUtils.stripAll(strArray17, "");
        boolean boolean20 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray19);
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray19);
        int int22 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray19);
        int int23 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray19);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray19);
        boolean boolean25 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "10!-1!52!1!32", (java.lang.CharSequence[]) strArray19);
        java.lang.String[] strArray35 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray37 = org.apache.commons.lang3.StringUtils.stripAll(strArray35, "");
        boolean boolean38 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray37);
        java.lang.String str39 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray37);
        java.lang.String str40 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray37);
        boolean boolean41 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray37);
        java.lang.String[] strArray42 = org.apache.commons.lang3.StringUtils.stripAll(strArray37);
        java.lang.String[] strArray43 = org.apache.commons.lang3.StringUtils.stripAll(strArray37);
        int int44 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (java.lang.CharSequence[]) strArray43);
        java.lang.String str45 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("97! !104! !105! !33! !97", strArray19, strArray43);
        java.lang.String str46 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray4, strArray43);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "          " });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "I!" + "'", str21, "I!");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 13 + "'", int23 == 13);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "HI!" + "'", str24, "HI!");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "I!" + "'", str39, "I!");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "HI!" + "'", str40, "HI!");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "97! !104! !105! !33! !97" + "'", str45, "97! !104! !105! !33! !97");
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "" + "'", str46, "");
    }

    @Test
    public void test08440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08440");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-60));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test08441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08441");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#" + "'", str2, "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#");
    }

    @Test
    public void test08442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08442");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "AVAJL[ SSALC;GNIRTS.GNAL.AVAJL[ SSALC;GNIRTS.GNAL.AV\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U4300U\\IH\000\000\000\000\000\000\000\000\000\0004300U\\\000\ufffd\ufffd\001\ufffd4300U1-401404041-1-401404041-                     D000U\\                     1-401404041-7943345014401479\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rIH\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003", 204);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08443");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0", "32.0I1.0I100.0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.joinWith("\0010034", (java.lang.Object[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "a\\ \\#\\4\\a\\#", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-1 100 1 -1 -1 0" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1 100 1 -1 -1 0" + "'", str5, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test08444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08444");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int8 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray5, strArray7);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray7);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray7);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, "-52-110101101-1i6                                                   \r                                                    -140404104-16i", (int) (short) 0, (-19));
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test08445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08445");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", (-28));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08446");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!" + "'", str1, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-HI4!!!!!!!!!!");
    }

    @Test
    public void test08447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08447");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("6553351005156553356553350", "a4 4#444a4#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6553351005156553356553350" + "'", str2, "6553351005156553356553350");
    }

    @Test
    public void test08448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08448");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("9701040105033097", "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "aaaaaaaaa1.0472.040.04HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "97", "1", "", "", "1", "5", "", "", "", "97" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test08449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08449");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("ahi!aahi!aahi!aahi!aah...", "\\u002332.0\r1.0\r100.0");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "32.041.04100.0");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "ahi!aahi!aahi!aahi!aah..." });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!aahi!aahi!aahi!aah..." + "'", str4, "ahi!aahi!aahi!aahi!aah...");
    }

    @Test
    public void test08450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08450");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "D000U\\ 4300U\\\000\ufffd\ufffd\001 D000U\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str1, "D000U\\ 4300U\\\000\ufffd\ufffd\001 D000U\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test08451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08451");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih", (int) 'U');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08452");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test08453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08453");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "ihaaaaaaa...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08454");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08455");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip(" 105033097  9701040            ", "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "105033097  9701" + "'", str2, "105033097  9701");
    }

    @Test
    public void test08456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08456");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", "A");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08457");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", '0');
        int int5 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence[]) strArray4);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray4);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", "23" });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", "23" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test08458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08458");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08459");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test08460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08460");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray7);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", charSequence1, (java.lang.CharSequence[]) strArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-141004100410" + "'", str8, "-141004100410");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "!" + "'", str9, "!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str11, "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "!" + "'", str12, "!");
    }

    @Test
    public void test08461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08461");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("333333333333333333333-1\0010\0010\00110\001-");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "333333333333333333333-1\0010\0010\00110\001-" + "'", str1, "333333333333333333333-1\0010\0010\00110\001-");
    }

    @Test
    public void test08462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08462");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;", 24);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" });
    }

    @Test
    public void test08463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08463");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "!HI4300U\\hi!", (java.lang.CharSequence) "false4false4false");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08464");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("A0 0#040A0#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "A0 0#040A0#" + "'", str1, "A0 0#040A0#");
    }

    @Test
    public void test08465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08465");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "65533I100I1I65533I65533I065533H100H1H65533H65533H0", "class[Ljava.lang.String;class[I");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08466");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("a   # 4 a #", 111);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a   # 4 a #" + "'", str2, "a   # 4 a #");
    }

    @Test
    public void test08467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08467");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "117a48a48a51a52a65533a100a1a65533a65533a0a92a117a48a48a51a52");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08468");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "    ", (java.lang.CharSequence) "HI!-141004100410HI!", 61);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08469");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI-13100313-13-130");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08470");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str2, "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test08471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08471");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("AA1A-1-1AAA1A-1-1AAA", 402);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AAAA1A-1-1AAA1A-1-1A" + "'", str2, "AAAA1A-1-1AAA1A-1-1A");
    }

    @Test
    public void test08472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08472");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('4');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4" + "'", str1, "4");
    }

    @Test
    public void test08473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08473");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", (-45));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08474");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aI I#I4IaI", '\\', 'f');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI" + "'", str3, "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI");
    }

    @Test
    public void test08475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08475");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "32.0h1.0h100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08476");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("\001\001\001\001\001\001\001\001\001\001", 0, (int) (byte) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001" + "'", str3, "\001");
    }

    @Test
    public void test08477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08477");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) " 105033097  9701040 ", (java.lang.CharSequence) "65533A100A1A65533A65533A0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test08478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08478");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08479");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", "65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-44) + "'", int2 == (-44));
    }

    @Test
    public void test08480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08480");
        double[] doubleArray5 = new double[] { 1.0d, 72, 0, (-13), 101 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray5, ' ');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray5, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '5', 6, 92);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 92");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 1.0d, 72.0d, 0.0d, (-13.0d), 101.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str7, "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str9, "1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str11, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test08481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08481");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "6                                                   \r                                                    -140404104-16");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08482");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) " 034 ", 79);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08483");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", "\r\r");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ??");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08484");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "I!HI4300U\\hi!I!HI4300U\\hi!HI!\000h4hi!4hi!\000\000\000\000HI!I!HI4300U\\hi!I!HI4300U\\hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08485");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h-1.0\00010.0\0000.0", '1');
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "\n", (-39), (-35));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -39");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "h-", ".0\000", "0.0\0000.0" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "h-", "0\000", "0.0\0000.0" });
    }

    @Test
    public void test08486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08486");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray13);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a #4a#", (java.lang.CharSequence[]) strArray13);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray13);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a", (java.lang.CharSequence[]) strArray13);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;!ihHI\\u0034!ih", (java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test08487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08487");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("65533\r100\r1\r65533\r65533\r0a \000#\n!IH!IH!IH!", "53100\n10\n100\n035");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test08488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08488");
        short[] shortArray4 = new short[] { (short) 10, (short) 0, (short) -1, (short) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, ' ');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'a');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray4, '!');
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 10, (short) 0, (short) -1, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "10 0 -1 0" + "'", str6, "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "10h0h-1h0" + "'", str8, "10h0h-1h0");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "10a0a-1a0" + "'", str10, "10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "10!0!-1!0" + "'", str12, "10!0!-1!0");
    }

    @Test
    public void test08489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08489");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('\\');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\" + "'", str1, "\\");
    }

    @Test
    public void test08490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08490");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("1.0\n72.0\n0.0\n-13.0\n101.0", '1');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "11.0\n72.0\n0.0\n-13.0\n101.01" + "'", str2, "11.0\n72.0\n0.0\n-13.0\n101.01");
    }

    @Test
    public void test08491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08491");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("HI! hi! HI!", "532.0a1.0a100.05");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI! hi! HI!" + "'", str2, "HI! hi! HI!");
    }

    @Test
    public void test08492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08492");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "ah4hi!4ha", (java.lang.CharSequence) "HIHI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!", 42);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test08493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08493");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "\r-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal octal escape sequence near index 12???-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA?-1.0\\10.0\\0.0??            ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08494");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "class [Ljava.lang.Strin------class [Ljava.lang.Strin");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test08495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08495");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4655HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4h");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test08496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08496");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '5');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test08497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08497");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'H', '\n');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'H' + "'", char2 == 'H');
    }

    @Test
    public void test08498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08498");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("44", "A023002300230023002300234    #A\000 \000#\0004\000A\000023002300230023002300234    A", "#a4#a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "44" + "'", str3, "44");
    }

    @Test
    public void test08499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08499");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "\\u002332.0", (java.lang.CharSequence) "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test08500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest16.test08500");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("D000U\\ 4300U\\\000\ufffd\ufffd\001 D000U\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", 0, 'A');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "D000U\\ 4300U\\\000\ufffd\ufffd\001 D000U\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str3, "D000U\\ 4300U\\\000\ufffd\ufffd\001 D000U\\\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }
}
