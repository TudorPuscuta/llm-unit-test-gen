package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest19 {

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
    public void test09501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09501");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("!ih\\U0034IH!I");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "!ih\\U0034IH!I" });
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09502");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('9');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '9' + "'", char1 == '9');
    }

    @Test
    public void test09503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09503");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "HI!-1H100H1H-1H-1H0hi!-1H100H1H-1H-1H0-1H100H1H-1H-1H0-1H100H1H-1H-1H0-1H100H1H-1H-1H0HI!");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test09504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09504");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "-52-110101101-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09505");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\\u0023 \r#\r4\ra\r#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH \r#\r4\ra\r#HI\\u0034", 59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0023 \r#\r4\ra\r#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH \r#\r4\ra\r#HI\\u0034" + "'", str2, "\\u0023 \r#\r4\ra\r#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH \r#\r4\ra\r#HI\\u0034");
    }

    @Test
    public void test09506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09506");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497\000\00034-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497", "68.0I-28.0I111.0I10.0", "\\!", 59);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497\000\00034-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497" + "'", str4, "-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497\000\00034-1.\000\0001\000.\000\000\000.\000-1.9741\000441\0005433497");
    }

    @Test
    public void test09507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09507");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", (java.lang.CharSequence) "HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09508");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("6526496486526526496486536526516");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "6526496486526526496486536526516" + "'", str1, "6526496486526526496486536526516");
    }

    @Test
    public void test09509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09509");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-15100515-15-150hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi", 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09510");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test09511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09511");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("ahi!aahi!aahi!aahi!aah...                                                   u0034                       hi", 42);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!aahi!aahi!aahi!aah...                 " + "'", str2, "ahi!aahi!aahi!aahi!aah...                 ");
    }

    @Test
    public void test09512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09512");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("-1\0010\0010\00110\001-");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1\0010\0010\00110\001-" + "'", str1, "-1\0010\0010\00110\001-");
    }

    @Test
    public void test09513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09513");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", 56);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000" + "'", str2, "h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000");
    }

    @Test
    public void test09514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09514");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("", 'U');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09515");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("-130303103-1", "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!", 85);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-130303103-1" });
    }

    @Test
    public void test09516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09516");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "!IH\\u0034ih!i");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09517");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("3ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava30\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\523ava33ava33ava33ava310\n0\n-1\n03ava33ava33ava33ava3", "a0 0#040a0#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09518");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("-1 100 1 -1 -1 0", 'i', '5');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1 100 1 -1 -1 0" + "'", str3, "-1 100 1 -1 -1 0");
    }

    @Test
    public void test09519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09519");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0", "!IH\\u0034ih!i");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0" + "'", str2, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10A0A-1A0");
    }

    @Test
    public void test09520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09520");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, '4');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'H', 42, 0);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\n');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'f');
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'H');
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test09521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09521");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("0.0#0.01#0.1-", 'U');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "0.0#0.01#0.1-" });
    }

    @Test
    public void test09522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09522");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "a100 1 1 100 1 1#100 1 14100 1 1a100 1 1#100 1 1H100 1 1Ia100 1 1 100 1 1#100 1 14100 1 1a100 1 1#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09523");
        java.lang.CharSequence charSequence3 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("-1!100!100!10");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("65533-100-1-65533-65533-0", charSequence3, (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray5, "3ava3");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissing("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "65533-100-1-65533-65533-0" + "'", str6, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffdaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str10, "\ufffdd\001\ufffd\ufffdaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09524");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\r');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', 91, 0);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'I');
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\\', 12, 2);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.join(floatArray3, '9', 51, (-12));
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'c');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0\r10.0\r0.0" + "'", str7, "-1.0\r10.0\r0.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0I10.0I0.0" + "'", str13, "-1.0I10.0I0.0");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "-1.0h10.0h0.0" + "'", str19, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "-1.0c10.0c0.0" + "'", str25, "-1.0c10.0c0.0");
    }

    @Test
    public void test09525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09525");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence0, charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09526");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("", "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09527");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("-71.0a60.0a33.0a31.0a60.0", "h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-71.0a60.0a33.0a31.0a60.0" + "'", str2, "-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test09528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09528");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("32", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32" + "'", str2, "32");
    }

    @Test
    public void test09529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09529");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "32.0\0011.0\001100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09530");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("65533IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           65533", "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           65533" + "'", str2, "65533IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           65533");
    }

    @Test
    public void test09531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09531");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "65533\r", (java.lang.CharSequence) "00000340000000034000000003400000000340000000034000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09532");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.appendIfMissing("aH H#H4HaH#", (java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "aH H#H4HaH#" + "'", str18, "aH H#H4HaH#");
    }

    @Test
    public void test09533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09533");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("4-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------4" + "'", str1, "4-------------------------------140404104-1------------------------------034-------------------------------140404104-1------------------------------4");
    }

    @Test
    public void test09534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09534");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens(" 939ava9339ava9339ava9339ava93109\n909\n9-919\n9039ava9339ava9339ava9339ava939 ", "                                          ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "939ava9339ava9339ava9339ava93109\n909\n9-919\n9039ava9339ava9339ava9339ava939", "" });
    }

    @Test
    public void test09535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09535");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09536");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (int) '\n');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.joinWith("AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", (java.lang.Object[]) strArray5);
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a#4a#", (java.lang.CharSequence[]) strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '#', 204, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = org.apache.commons.lang3.StringUtils.replaceEach("hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh", strArray5, strArray11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 2 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\n", "\n" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n" + "'", str6, "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str12, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!" + "'", str13, "HI!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test09537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09537");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("", "1.0I72....", 45);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
    }

    @Test
    public void test09538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09538");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a68", "a #4a#HIa #4a#", "0a-1a1a100");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a68" + "'", str3, "92a85a48a48a48a68a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a1a-17a-65a-67a-17a-65a-67a0a92a117a48a48a51a52a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a32a92a85a48a48a48a68");
    }

    @Test
    public void test09539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09539");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, '0');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray0, '3');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a', 295, (-28));
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'A', 23, 86);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 86");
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test09540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09540");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa", "");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa" });
    }

    @Test
    public void test09541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09541");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "!IH\\u0034ih!i");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09542");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray8);
        int int10 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray8);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "h4hi!4h", (java.lang.CharSequence[]) strArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray8);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray8);
        java.lang.String[] strArray17 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (int) '\n');
        java.lang.CharSequence charSequence18 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray17);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.replaceEach("", strArray8, strArray17);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", (java.lang.CharSequence[]) strArray17);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-141004100410" + "'", str9, "-141004100410");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "!" + "'", str12, "!");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "\n", "\n" });
        org.junit.Assert.assertNull(charSequence18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test09543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09543");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\000", "!hi!hi!hi!", 102);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000" + "'", str3, "\000");
    }

    @Test
    public void test09544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09544");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "32.061.06100.0", (java.lang.CharSequence) " \000#\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09545");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("1.0472.040.04");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0472.040.04" + "'", str1, "1.0472.040.04");
    }

    @Test
    public void test09546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09546");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI!                                 \\U000D                                 hi!              ", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", (-31));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09547");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("a \000#\n", (-104));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09548");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1!100!100!10", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001HI!\001hi!\001\001\001\001HI!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test09549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09549");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!hi4300u\\hi!", "9701040105033097");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!hi", "", "", "", "u\\hi!" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!hi" + "'", str3, "!hi");
    }

    @Test
    public void test09550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09550");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray13);
        java.lang.String[] strArray18 = org.apache.commons.lang3.StringUtils.stripAll(strArray13);
        int int19 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "f-1A0A0A10A-1f", (java.lang.CharSequence[]) strArray13);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.prependIfMissing("                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "-1.0410.040.0", (java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!" + "'", str16, "HI!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 14 + "'", int19 == 14);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str20, "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test09551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09551");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("false\\false\\false", (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false\\false\\false" + "'", str2, "false\\false\\false");
    }

    @Test
    public void test09552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09552");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-1.0I10.0I0.0", (java.lang.CharSequence) "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09553");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("\0001.0#72.0#0.0#-13.0#101.0", '0');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\000' + "'", char2 == '\000');
    }

    @Test
    public void test09554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09554");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\\u0061", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0061" + "'", str2, "\\u0061");
    }

    @Test
    public void test09555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09555");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\r\r                                                   U0034                                                    a0 0#040a0#\r\r                                                   U0034                                                    ", 0, '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r                                                   U0034                                                    a0 0#040a0#\r\r                                                   U0034                                                    " + "'", str3, "\r\r                                                   U0034                                                    a0 0#040a0#\r\r                                                   U0034                                                    ");
    }

    @Test
    public void test09556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09556");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a", "\\");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test09557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09557");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi" + "'", str2, "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi");
    }

    @Test
    public void test09558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09558");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("\n0\n10666-1\n1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\n0\n10666-1\n1" + "'", str1, "\n0\n10666-1\n1");
    }

    @Test
    public void test09559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09559");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-1.0I10.0I0.0", '\r');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09560");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("100H1H1", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09561");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("a \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00", 0, "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00" + "'", str3, "a \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00");
    }

    @Test
    public void test09562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09562");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "aa a#a4aaa#", (int) (short) -1);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray5);
        int int7 = org.apache.commons.lang3.StringUtils.lastIndexOfAny(charSequence1, (java.lang.CharSequence[]) strArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "#", (java.lang.CharSequence[]) strArray5);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\000", "\000\000HI\\u" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\000" + "'", str9, "\000");
    }

    @Test
    public void test09563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09563");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("-1.0i10.0i0.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0i10.0i0.0" + "'", str1, "-1.0i10.0i0.0");
    }

    @Test
    public void test09564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09564");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi", "-1.0110.010.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09565");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("            \\u0023", "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "            \\u0023" + "'", str2, "            \\u0023");
    }

    @Test
    public void test09566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09566");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("!IH!IH!IH!", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!" + "'", str2, "!IH!IH!IH!");
    }

    @Test
    public void test09567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09567");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("a \000# a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a \000# a" + "'", str1, "a \000# a");
    }

    @Test
    public void test09568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09568");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("                       \001\ufffd\ufffd\000\\u0034                        ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffd\ufffd\000\\u0034" + "'", str1, "\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test09569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09569");
        java.lang.CharSequence charSequence1 = null;
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray9, '\000');
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence1, charArray9);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(charArray9, '\r');
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray9, 'A');
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str12, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str15, "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "aA A#A4AaA#" + "'", str17, "aA A#A4AaA#");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test09570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09570");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('.');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09571");
        char[] charArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", charArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09572");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020", (java.lang.CharSequence) "-1.0\00110.0\0010.0", 49);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09573");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", (java.lang.CharSequence) "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09574");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", 286);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!" + "'", str2, "           u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!");
    }

    @Test
    public void test09575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09575");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad(";gnirtS.gnal.avajL[ ssalcF[ ssalc;gnirtS.gnal.avajL[ ssalc", (-14), 'f');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + ";gnirtS.gnal.avajL[ ssalcF[ ssalc;gnirtS.gnal.avajL[ ssalc" + "'", str3, ";gnirtS.gnal.avajL[ ssalcF[ ssalc;gnirtS.gnal.avajL[ ssalc");
    }

    @Test
    public void test09576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09576");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA", "ah4hi!4ha");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09577");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0034", "!ih!ih!ih!");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "hi!", (java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "1010000");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\U0034" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "\\U0034" });
    }

    @Test
    public void test09578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09578");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "100-105201032");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09579");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aa a#a4aaa#", (java.lang.CharSequence) "\\U005C");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09580");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("AA A#A4AAA#", "c", 30);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "AA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#" + "'", str3, "AA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#cAA A#A4AAA#");
    }

    @Test
    public void test09581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09581");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("4----11010000", "0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4----11010000" + "'", str2, "4----11010000");
    }

    @Test
    public void test09582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09582");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.stripAll(strArray1);
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "HI!" + "'", charSequence3, "HI!");
    }

    @Test
    public void test09583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09583");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava", (java.lang.CharSequence) "100A1A1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 47 + "'", int2 == 47);
    }

    @Test
    public void test09584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09584");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("AH H#H4HAH#\\U0020", "1.0I72.0I0.0I-13.0I101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AH H#H4HAH#\\U0020" + "'", str2, "AH H#H4HAH#\\U0020");
    }

    @Test
    public void test09585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09585");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u002332.0\r1.0\r100.0", "HI!\nhi!\n\n\n\nHI!");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u002332.0\r1.0\r100.0" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test09586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09586");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "1 100 1 -1 -1 0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09587");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("\r-1.0\\10.0\\0.0\r", 69);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                      \r-1.0\\10.0\\0.0\r" + "'", str2, "                                                      \r-1.0\\10.0\\0.0\r");
    }

    @Test
    public void test09588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09588");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa           ", (java.lang.CharSequence) "\\HI\001HI!\\!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09589");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\\U0023", "HI!\rhi!\r\r\r\rHI!HI", (-231));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 17");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09590");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("                                                    4300u                                                   0000", "-1I100I1I-1I-1I0aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test09591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09591");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09592");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("65533\000#\000#6553365533", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, 'a', (-45), (-11));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -45");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 54, (byte) 53, (byte) 53, (byte) 51, (byte) 51, (byte) 0, (byte) 35, (byte) 0, (byte) 35, (byte) 54, (byte) 53, (byte) 53, (byte) 51, (byte) 51, (byte) 54, (byte) 53, (byte) 53, (byte) 51, (byte) 51 });
    }

    @Test
    public void test09593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09593");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0", "ffff\rfff\rfffff");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-57) + "'", int2 == (-57));
    }

    @Test
    public void test09594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09594");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "H100H1H65533H65533H", (java.lang.CharSequence) "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.35d + "'", double2 == 0.35d);
    }

    @Test
    public void test09595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09595");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "                                          hi\001hi!\001                                           ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09596");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("A\n \n#\n4\nA\n", (int) '\001', 'U');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A\n \n#\n4\nA\n" + "'", str3, "A\n \n#\n4\nA\n");
    }

    @Test
    public void test09597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09597");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "hi\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    hi");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09598");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", "                     \\u000d                     ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str3, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test09599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09599");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09600");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", 92, 301);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str4, "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test09601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09601");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("i!", "10f0f-1f0", "\n");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "i!" + "'", str3, "i!");
    }

    @Test
    public void test09602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09602");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("\\u0048");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0048" + "'", str1, "\\u0048");
    }

    @Test
    public void test09603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09603");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("92685648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668", (int) '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668" + "'", str2, "648648648668632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632616-176-656-676-176-656-67606926117648648651652632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632632692685648648648668");
    }

    @Test
    public void test09604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09604");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-1", "\\U005C");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09605");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("ahi!aahi!aahi!aahi!aah...", "\\u002332.0\r1.0\r100.0");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "1111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "ahi!aahi!aahi!aahi!aah..." });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test09606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09606");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-------------------------------140404104-1----------", "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, '\000', (int) (byte) 0, 295);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-------------------------------140404104-1----------" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-------------------------------140404104-1----------" + "'", str6, "-------------------------------140404104-1----------");
    }

    @Test
    public void test09607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09607");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", "AAAAAAAAAAAA\\U005CAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test09608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09608");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "C", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (-54));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09609");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\', 35, (-45));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '\\');
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, '!', 9, (int) (short) 0);
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(longArray5, '.');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "10\\-1\\52\\1\\32" + "'", str15, "10\\-1\\52\\1\\32");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "10.-1.52.1.32" + "'", str21, "10.-1.52.1.32");
    }

    @Test
    public void test09610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09610");
        int int3 = org.apache.commons.lang3.StringUtils.compare("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", "999999999999999999999999999999914040410491999999999999999999999999999999034999999999999999999999999999999914040410491999999999999999999999999999999", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 48 + "'", int3 == 48);
    }

    @Test
    public void test09611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09611");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("131313131313131313131313131313131313131333373372333373372333373372333345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345348351352345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "131313131313131313131313131313131313131333373372333373372333373372333345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345348351352345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345" + "'", str1, "131313131313131313131313131313131313131333373372333373372333373372333345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345348351352345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345");
    }

    @Test
    public void test09612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09612");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("-1!100!100!10");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "\\u0023", 100, 0);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "\\HI\001HI!\\false\001false\001false");
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "340100910910090", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test09613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09613");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("340100910910090", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "340100910910090" + "'", str2, "340100910910090");
    }

    @Test
    public void test09614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09614");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.prependIfMissing("-1\0010\0010\00110\001-", (java.lang.CharSequence) "a \000#\n", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "a \000#\n-1\0010\0010\00110\001-" + "'", str4, "a \000#\n-1\0010\0010\00110\001-");
    }

    @Test
    public void test09615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09615");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("                                        A\000 \000#\0004\000A\000#                                         ", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#                                         " + "'", str2, "#                                         ");
    }

    @Test
    public void test09616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09616");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test09617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09617");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\ufffd\ufffd\000\\u00a4", "-1.0110.010.0", "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test09618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09618");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ", "117I48I48I51I52I65533I100I1I6553HI\001HIH\001\\u0020", "4----11010000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa-----------------------------------------------------------------ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   -                       hi               " + "'", str3, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa-----------------------------------------------------------------ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   -                       hi               ");
    }

    @Test
    public void test09619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09619");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "a \000#\n", "131313131313131313131313131313131313131333373372333373372333373372333345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345348351352345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345349352348352348352349348352345349345345345345345345345345345345345345345345345345345345345345345345345345345345345345345345");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" + "'", str3, "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
    }

    @Test
    public void test09620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09620");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "...999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999", (java.lang.CharSequence) "a6 6#646a6#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09621");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" + "'", str1, "\\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }

    @Test
    public void test09622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09622");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "s[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09623");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("65533a100a1a65533a65533a0", '\r');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "aI I#I4IaI#", 91, (int) '6');
        boolean boolean8 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "65533a100a1a65533a65533a0" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "65533a100a1a65533a65533a" });
    }

    @Test
    public void test09624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09624");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("HI!\000h4hi!4hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!\000h4hi!4hi!\000\000\000\000HI!" + "'", str1, "HI!\000h4hi!4hi!\000\000\000\000HI!");
    }

    @Test
    public void test09625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09625");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("3-13-130-1310031");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3-13-130-1310031" + "'", str1, "3-13-130-1310031");
    }

    @Test
    public void test09626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09626");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "a\000 \000#\000HI4", (java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09627");
        char[] charArray14 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray14);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray14);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI", charArray14);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1 100 1 -1 -1 0                                   ", charArray14);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (int) '!', charArray14);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "!ih!ih!ih!", charArray14);
        boolean boolean21 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-1\001100\0011\001-1\001-1\00101.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", charArray14);
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 1 + "'", int18 == 1);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test09628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09628");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "65533H100H1H65533H65533H0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09629");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, '-');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0-10.0-0.0" + "'", str11, "-1.0-10.0-0.0");
    }

    @Test
    public void test09630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09630");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\ufffdd\001\ufffd\ufffd\000", "100-105201032", (int) 'I');
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.joinWith("1000101", (java.lang.Object[]) strArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.replaceEach("hi!-141004100410hi!-141004100410-141004100410-141004100410-141004100410hi!", strArray4, strArray8);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str11, "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "hi!-141004100410hi!-141004100410-141004100410-141004100410-141004100410hi!" + "'", str12, "hi!-141004100410hi!-141004100410-141004100410-141004100410-141004100410hi!");
    }

    @Test
    public void test09631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09631");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\ufffd\ufffd\000ah h#h4hah#\\u0020uah h#h4hah#\\u0020ah h#h4hah#\\u002034", '6');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09632");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '9');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '9' + "'", char1 == '9');
    }

    @Test
    public void test09633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09633");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001", charArray11);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "#", charArray11);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray11, 'I');
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsOnly(charSequence0, charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "aI I#I4IaI#" + "'", str17, "aI I#I4IaI#");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test09634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09634");
        java.lang.CharSequence[] charSequenceArray5 = new java.lang.CharSequence[] { "HI!", "\\u0023" };
        boolean boolean6 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "HI\\u0034", charSequenceArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", charSequenceArray5);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneBlank(charSequenceArray5);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAnyBlank(charSequenceArray5);
        org.junit.Assert.assertNotNull(charSequenceArray5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str7, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test09635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09635");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray11);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", charArray11);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray11, '\r');
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(charArray11, ' ', 79, (-21));
        boolean boolean21 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!\001hi!\001\001\001\001HI!", charArray11);
        int int22 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "false4false4false", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str16, "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test09636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09636");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("                                                   \r                                                   ");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray1, "13\\u0000");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
    }

    @Test
    public void test09637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09637");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "48a48a51a52a65533a100a1a65533a65533a0a92a117", '.');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09638");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("                                 \\U000D                                 \001\ufffd\ufffd", "                                                   \r                                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09639");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", (java.lang.CharSequence) "\\U003", 82);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09640");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("                                                   \r                                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test09641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09641");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray16);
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
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test09642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09642");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("41004", "      ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "41004" + "'", str2, "41004");
    }

    @Test
    public void test09643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09643");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("U", "I");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I" + "'", str2, "I");
    }

    @Test
    public void test09644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09644");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "            \\u0023", "\rHI\\u0000         a0 0#040a0#\rHI\\u0000          HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09645");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09646");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\r\r" + "'", str1, "\r\r");
    }

    @Test
    public void test09647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09647");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09648");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test09649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09649");
        int int2 = org.apache.commons.lang3.CharUtils.compare('i', '.');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 59 + "'", int2 == 59);
    }

    @Test
    public void test09650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09650");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'i');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '#');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0i10.0i0.0" + "'", str13, "-1.0i10.0i0.0");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1.0#10.0#0.0" + "'", str15, "-1.0#10.0#0.0");
    }

    @Test
    public void test09651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09651");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap(" 9701040105033097 ", "-141004100410");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 9701040105033097 " + "'", str2, " 9701040105033097 ");
    }

    @Test
    public void test09652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09652");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("se\\false\\false", "100-105201032");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 66 + "'", int2 == 66);
    }

    @Test
    public void test09653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09653");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("11ai i#i4iai1hi!hi!hi!444444444444444444444444444444444444444444444444444444444444444", "va.lang.String;class [Ljava.lang.String;class [Ljava", " \n444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444\n ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "11ai i#i4iai1hi!hi!hi!444444444444444444444444444444444444444444444444444444444444444" + "'", str3, "11ai i#i4iai1hi!hi!hi!444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test09654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09654");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\\u0030", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09655");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("1.0I72.0I0.0I-13.0I101.0", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0I72.0I0.0I-13.0I101.0" + "'", str2, "1.0I72.0I0.0I-13.0I101.0");
    }

    @Test
    public void test09656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09656");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97" + "'", str2, "97\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n9797\n104\n105\n33\n97");
    }

    @Test
    public void test09657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09657");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("hi!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiHI!AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hiAHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 hihi!", "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234", (int) '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test09658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09658");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.03ava", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a #4a#" + "'", str12, "a #4a#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a #4a#" + "'", str13, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test09659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09659");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray7);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI\\u0034", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test09660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09660");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("aaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09661");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!ih444444444444444444HI!-141004100410HI!", "ahi!aahi!aahi!aahi!aah...");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "", "", "444444444444444444HI", "-141004100410HI", "" });
    }

    @Test
    public void test09662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09662");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("                                 D000U\\                                 ", 82);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 D000U\\                                 " + "'", str2, "                                 D000U\\                                 ");
    }

    @Test
    public void test09663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09663");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "-140404104-1                     \\u000d                     -140404104-1", 99);
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test09664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09664");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("45I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", "hihi!\rhi!\r\r\r\rhi!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "45I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str3, "45I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I97I92I117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test09665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09665");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("00000000000000000000000000000000000000000A\\ \\#\\4\\A\\#", "0 1.0 100.00132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "00000000000000000000000000000000000000000A\\ \\#\\4\\A\\#" + "'", str2, "00000000000000000000000000000000000000000A\\ \\#\\4\\A\\#");
    }

    @Test
    public void test09666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09666");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("", "100310310030");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09667");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'h');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '1', (-91), (int) 'A');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -91");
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
    public void test09668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09668");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", "65533\r \000#\n\r \000#\n\r65533\r65533\r");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "HI", "974104410", "4", "497-140404104-1", "\\u000d", "-140404104-1-140404104-1" });
    }

    @Test
    public void test09669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09669");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi", (int) '4', 85);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii" + "'", str3, "iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii");
    }

    @Test
    public void test09670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09670");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "00000000000000000000000000000000000000000A\\ \\#\\4\\A\\#", (java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09671");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("-71.0a60.0a33.0a31.0a60.0", (-7));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-71.0a60.0a33.0a31.0a60.0" + "'", str2, "-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test09672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09672");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H" + "'", str1, "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023H");
    }

    @Test
    public void test09673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09673");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "6553351005156553356553350", ";gnirtS.gnal.avajL[ ssalcF[ ssalc;gnirtS.gnal.avajL[ ssalc");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str3, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test09674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09674");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\001\001\001\001\001\001\001\001\001\001", "65533c100c1c65533c65533c0", "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", str3, "\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test09675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09675");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("                                                   \r                                                    ", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (int) '#');
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray4);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "                                                   \r                                                    " });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "" });
    }

    @Test
    public void test09676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09676");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        int int7 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", (java.lang.Object[]) strArray6);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 30 + "'", int7 == 30);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\r\r" + "'", str8, "\r\r");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0" + "'", str10, "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test09677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09677");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '\000');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0000" + "'", str1, "\\u0000");
    }

    @Test
    public void test09678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09678");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [L...", "3-13-130-1310031");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [L..." + "'", str2, "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [L...");
    }

    @Test
    public void test09679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09679");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("65533\r100\r1\r65533\r65533\r0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533\r100\r1\r65533\r65533\r0" + "'", str1, "65533\r100\r1\r65533\r65533\r0");
    }

    @Test
    public void test09680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09680");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\000');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0\0001.0\000100.0" + "'", str7, "32.0\0001.0\000100.0");
    }

    @Test
    public void test09681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09681");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) " a\000a#a\n", (java.lang.CharSequence) "d000u\\ 4300u\\\000\ufffd\ufffd\001 d000u\\", (-22));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09682");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", 13, charArray11);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\u005c", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test09683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09683");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", " \000#", true);
// flaky "1) test09683(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertTrue("'" + int3 + "' != '" + 73 + "'", int3 == 73);
    }

    @Test
    public void test09684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09684");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", "U002332.0\r1.0\r100.                                                   \r                                                   \\U00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\U0034");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 122??U002332.0?1.0?100.                                                   ?                                                   \\U00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\U0034??                                                                                                                          ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09685");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "\\\ufffd\ufffd\000\\u0034 \\U000D", "\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 1??\\U000D ???\\u0034 \\U000D?? ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09686");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09687");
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
        java.lang.String str32 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666", (java.lang.CharSequence) "HI! \\U000D hi! \\U000D \\U000D \\U000D \\U000D HI!", (java.lang.CharSequence[]) strArray25);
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
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666" + "'", str32, "6666666666666666666666666666666666666666666666666666666666666666666666666666666666666666666IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class6[Ljava.lang.String;class6[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII6666666666496486496486486486486496576556526496486526526496486536526516516526576556666666666666");
    }

    @Test
    public void test09688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09688");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "C", 57);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09689");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "10909-190                                            u0034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09690");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-1.0h10.0h0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09691");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "HI!\000hi!\000\000\000\000HI!", 15);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09692");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '.');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '.' + "'", char1 == '.');
    }

    @Test
    public void test09693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09693");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!", (-47), (-39));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str4, "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test09694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09694");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator(" \001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001 ", "\\u002d");
        java.lang.Class<?> wildcardClass3 = strArray2.getClass();
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { " \001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001 " });
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test09695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09695");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09696");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09697");
        char[] charArray4 = new char[] {};
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray4);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "HI\001HI!\001", charArray4);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", charArray4);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(charArray4, '\000');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray4, '9', (-3), (-231));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] {});
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test09698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09698");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray23 = org.apache.commons.lang3.StringUtils.stripAll(strArray22);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray13, strArray22);
        boolean boolean25 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str26 = org.apache.commons.lang3.StringUtils.joinWith("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.Object[]) strArray13);
        boolean boolean27 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray13);
        boolean boolean28 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "-1\001100\0011\001-1\001-1\0010", (java.lang.CharSequence[]) strArray13);
        java.lang.String str32 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '3', 39, 69);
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!" + "'", str26, "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!ahi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aHI!");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
    }

    @Test
    public void test09699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09699");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("I!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", "fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f", "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "h!-h4hhh4hhh4hhhi!-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hhhh!" + "'", str3, "h!-h4hhh4hhh4hhhi!-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hh-h4hhh4hhh4hhhh!");
    }

    @Test
    public void test09700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09700");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", 74, "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str3, "\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test09701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09701");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("HI!HI!HI!141004100410I!HI!HI!HI!HI!HI!HI!HI!", "13", "\ufffd\ufffd\000ah h#h4hah#\\u0020uah h#h4hah#\\u0020ah h#h4hah#\\u002034");
// flaky "2) test09701(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!HI!HI!.4.004.004.0I!HI!HI!HI!HI!HI!HI!HI!" + "'", str3, "HI!HI!HI!.4.004.004.0I!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test09702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09702");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("4hi!4", " ");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "-1a0a0a10a-1", (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", (java.lang.CharSequence) "U002332.0\r1.0\r100.", (java.lang.CharSequence[]) strArray5);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ", (int) '4', (int) (short) -1);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "4hi!4" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034" + "'", str8, "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test09703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09703");
        int int2 = org.apache.commons.lang3.CharUtils.compare('f', '\r');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 89 + "'", int2 == 89);
    }

    @Test
    public void test09704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09704");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("100\n10\n100\n0", "hi!HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!HHI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!!", (-103));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "100\n10\n100\n0" });
    }

    @Test
    public void test09705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09705");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("65533\raaaaaaaaaaaa\\u005caaaaaaaaaaaa\raaaaaaaaaaaa\\u005caaaaaaaaaaaa");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa", "aaaaaaaaaaaa\\u005caaaaaaaaaaaa" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test09706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09706");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance(charSequence0, (java.lang.CharSequence) "                                       \\u0034", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09707");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("10", "-1.0\r10.0\r0.0", 59);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010" + "'", str3, "10-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010-1.0\r10.0\r0.010");
    }

    @Test
    public void test09708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09708");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("ahi!hi!hi!\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!hi!hi!\\u0034" + "'", str1, "ahi!hi!hi!\\u0034");
    }

    @Test
    public void test09709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09709");
        double[] doubleArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4', 79, (-17));
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test09710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09710");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("AAAAAAAAAAAA\\U005CAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaa\\u005caaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaa\\u005caaaaaaaaaaaa");
    }

    @Test
    public void test09711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09711");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("#", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034", 25, (int) '4');
// flaky "3) test09711(org.apache.commons.lang3.StringUtilsRandoopTest19)":             org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 53");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09712");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("100\0011\0011", "6");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "100\0011\0011" });
    }

    @Test
    public void test09713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09713");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;", "a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;" + "'", str2, "class [Ljava.lang.String;65533100165533655330class [C65533100165533655330class [I65533100165533655330class [Ljava.lang.String;65533100165533655330class [Ljava.lang.String;");
    }

    @Test
    public void test09714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09714");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("               HI                              HI                              HI 32.0#1.0#100.0", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0HI\001HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "               HI                              HI                              HI 32.0#1.0#100.0" + "'", str2, "               HI                              HI                              HI 32.0#1.0#100.0");
    }

    @Test
    public void test09715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09715");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "FFFF\rFFF\rFFFFF", (java.lang.CharSequence) "classa7i.ha6h.ha33.ha3i.ha6h.h");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09716");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("aaaaaaaaaaaaaaaaaaaaaaaa", "\ufffdd\001\ufffd");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09717");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "32.0#1.0#100.0HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!", (java.lang.CharSequence) "                                                                                                   ...");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09718");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray10);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray10);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!" + "'", str13, "HI!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test09719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09719");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", (-91));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09720");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, '1');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\000', 0, (int) (byte) 0);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\n');
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-110101101-1" + "'", str11, "-110101101-1");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "-1\n0\n0\n10\n-1" + "'", str17, "-1\n0\n0\n10\n-1");
    }

    @Test
    public void test09721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09721");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aa a#a4aaa#", "          ", (int) (byte) 1);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.split("00h0100h10h1", '6');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("10!0!-1!0", strArray5, strArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "00h0100h10h1" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "10!0!-1!0" + "'", str10, "10!0!-1!0");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test09722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09722");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.", (java.lang.CharSequence) "11.0\n72.0\n0.0\n-13.0\n101.01");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09723");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "AH4HI!4HA", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09724");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "72973932972973932972973932951950946948935949946948935949948948946948932972973932972973932972973932951950946948935949946948935949948948946948");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09725");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", (java.lang.CharSequence) "                                                                                                           -71.0a60.0a33.0a31.0a60.0", 325);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09726");
        char[] charArray9 = new char[] { ' ' };
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(charArray9, 'a');
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray9);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray9);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) (byte) 10, charArray9);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(charArray9, '-', 96, 0);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "                                 D000U\\                                 ", charArray9);
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh", (-11), charArray9);
        int int21 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "A0 0#040A0#", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + " " + "'", str11, " ");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 33 + "'", int19 == 33);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test09727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09727");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("", "                                 D000U\\                                 ", 85);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
    }

    @Test
    public void test09728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09728");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444", " \n\000\n#\n\n100");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09729");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "0000", (java.lang.CharSequence) "13.0I101.0-1.0I72.0I0.0I");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09730");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", "13.0A1.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "'", str2, "#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    @Test
    public void test09731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09731");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09732");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1", 'I');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1" + "'", str2, "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1");
    }

    @Test
    public void test09733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09733");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "CLASS [LJAVA.LANG.STRING;CLASS [FCLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09734");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449", "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09735");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "100A1A1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09736");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("\000");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("32.041.04100.0", (java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\000" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0" + "'", str4, "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0");
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "\000" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test09737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09737");
        java.lang.CharSequence charSequence4 = null;
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("HI!", "ah h#h4hah#", (-1));
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(strArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.startsWithAny(charSequence4, (java.lang.CharSequence[]) strArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.appendIfMissing("132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00", (java.lang.CharSequence) "\\!", (java.lang.CharSequence[]) strArray8);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray8);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissing("!ih444444444444444444HI!-141004100410HI!", (java.lang.CharSequence) "HI! hi!    HI!", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HI!" + "'", str9, "HI!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!" + "'", str11, "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00\\!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!ih444444444444444444HI!-141004100410HI!" + "'", str13, "!ih444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test09738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09738");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4", "                                 \\U000D                                 ");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\U005Ca\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\0004\000a\000#a\000 \000#\000HI4" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test09739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09739");
        java.lang.Object[] objArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(objArray0, 'a');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test09740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09740");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase(charSequence0, (java.lang.CharSequence) "\\u000d");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09741");
        int int3 = org.apache.commons.lang3.StringUtils.compare("", "-1-1-0-10", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-9) + "'", int3 == (-9));
    }

    @Test
    public void test09742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09742");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("a1 100 1 -1 -1 0                                   a", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-a1 100 1 -1 -1 0                                   a-" + "'", str2, "-a1 100 1 -1 -1 0                                   a-");
    }

    @Test
    public void test09743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09743");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333", 402, 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333");
    }

    @Test
    public void test09744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09744");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", "32.0#1.0#100.0HI!\\U000D                                  \\U000DHI!\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\U0034                                 \\U000DHI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" + "'", str2, "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
    }

    @Test
    public void test09745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09745");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09746");
        long[] longArray3 = new long[] { 100, 1, 1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(longArray3, 'a', (int) (byte) 1, (int) (short) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray3, 'h', 22, (-32));
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray3, '1', 91, (int) (byte) 0);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray3, '#');
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "100#1#1" + "'", str17, "100#1#1");
    }

    @Test
    public void test09747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09747");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("HI!HI!HI!.4.004.004.0I!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test09748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09748");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("\\u002d");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\\' + "'", char1 == '\\');
    }

    @Test
    public void test09749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09749");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09750");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh" + "'", str1, "hhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh1.0\00010.0\0000.0hhhhhhhhhhhhhhhhhhhhh");
    }

    @Test
    public void test09751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09751");
        int int3 = org.apache.commons.lang3.StringUtils.compare("3ava3", "1-15212100 1 -1 -1 0                                   a", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test09752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09752");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", "H-1H52H1H32", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-72) + "'", int3 == (-72));
    }

    @Test
    public void test09753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09753");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) " \n111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111\n ", (java.lang.CharSequence) "HI\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 310 + "'", int2 == 310);
    }

    @Test
    public void test09754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09754");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('6', (-300));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 6 + "'", int2 == 6);
    }

    @Test
    public void test09755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09755");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ", "1010000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            " + "'", str2, "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ");
    }

    @Test
    public void test09756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09756");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "AH H#H4HAH#\\U0020");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09757");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "104720400413041010104720400413041010");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09758");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("HI\001HI!", "HI");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HI");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09759");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("141004100410", 'I');
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "141004100410" });
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "141004100410" + "'", charSequence3, "141004100410");
    }

    @Test
    public void test09760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09760");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'H');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '3', 132, (-68));
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0H1.0H100.0" + "'", str7, "32.0H1.0H100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0a1.0a100.0" + "'", str9, "32.0a1.0a100.0");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test09761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09761");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("a \000#\n", 30, 38);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test09762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09762");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterType("...4444444...");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0HI\001HI!", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "...", "4444444", "..." });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09763");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI4", "");
        int int4 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", (java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI4" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI4" });
    }

    @Test
    public void test09764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09764");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("falseafalseafalse", (-39), 'U');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "falseafalseafalse" + "'", str3, "falseafalseafalse");
    }

    @Test
    public void test09765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09765");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "D000U\\", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09766");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "a0 0#040a0#", (java.lang.CharSequence) "\\                                                   \\");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09767");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "!ih\\U0034IH!I", (java.lang.CharSequence[]) strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test09768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09768");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("\ufffdd\001\ufffd\ufffd\000", (-67));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09769");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str1, "                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test09770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09770");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa           ", '\000', '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa           " + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa           ");
    }

    @Test
    public void test09771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09771");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("100\n1\n1100\n1\n1", "\\u0023 \r#\r4\ra\r#!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH \r#\r4\ra\r#HI\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09772");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray8, '!');
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a! !#!4!a!#" + "'", str12, "a! !#!4!a!#");
    }

    @Test
    public void test09773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09773");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "ffffffffffffffffff", "-", "1", "a", "100", "a", "1", "a", "-", "1", "a", "-", "1", "a", "0", "ffffffffffffffffff" });
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09774");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------" });
    }

    @Test
    public void test09775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09775");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\I!HI4300U\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\I!HI4300U\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\" + "'", str2, "\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\I!HI4300U\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\\ufffd\ufffd\000\\");
    }

    @Test
    public void test09776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09776");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("a \000#\na", 369);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a \000#\na" + "'", str2, "a \000#\na");
    }

    @Test
    public void test09777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09777");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA             ", "10H-1H52H1H32");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aH01hi1H01\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034H01hi1H01a" + "'", str3, "aH01hi1H01\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034H01hi1H01a");
    }

    @Test
    public void test09778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09778");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("13\\u0000", (-31));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09779");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", "                                 \\U000D                                 \001\ufffd\ufffd                                                   \r                                                   \\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09780");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("000400", "f");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "000400" + "'", str2, "000400");
    }

    @Test
    public void test09781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09781");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("\\u0023");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0023" + "'", str1, "\\u0023");
    }

    @Test
    public void test09782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09782");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "1A-1-1AAA1A-1-1AAAAA");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09783");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "", "f65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1f");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09784");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("true5false5true", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09785");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48", (java.lang.CharSequence) "FFFF\rFFF\rFFFFF", (-8));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09786");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "                                                                                            ", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09787");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'D' + "'", char1 == 'D');
    }

    @Test
    public void test09788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09788");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '\r', '\\');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09789");
        char[] charArray6 = new char[] { '#', '1', '-' };
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", 86, charArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "A\n \n#\n4\nA\n", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { '#', '1', '-' });
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 130 + "'", int7 == 130);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test09790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09790");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("", "-1 100 1 -1 -1 0003416106-16106-161");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1 100 1 -1 -1 0003416106-16106-161" + "'", str2, "-1 100 1 -1 -1 0003416106-16106-161");
    }

    @Test
    public void test09791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09791");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "32.061.06100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09792");
        char[] charArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!", charArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09793");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "iiiiiiiiiiiiiiiiiiiiiiiiiiiii\\u0034iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii", (java.lang.CharSequence) "A \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09794");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0", "D", "AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020AH H#H4HAH#\\U0020", 102);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0" + "'", str4, "hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0");
    }

    @Test
    public void test09795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09795");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "a5 5#545a5#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09796");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOf(charSequence0, 38, (-32));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09797");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\001');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'a');
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\n', (int) '#', (int) (short) 1);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'f');
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1\001100\0011\001-1\001-1\0010" + "'", str14, "-1\001100\0011\001-1\001-1\0010");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "-1a100a1a-1a-1a0" + "'", str16, "-1a100a1a-1a-1a0");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "-1f100f1f-1f-1f0" + "'", str22, "-1f100f1f-1f-1f0");
    }

    @Test
    public void test09798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09798");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n48\n32\n72\n73\n32\n72\n73\n32\n72\n73\n32\n51\n50\n46\n48\n35\n49\n46\n48\n35\n49\n48\n48\n46\n4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09799");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("\\!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\\U0034IH!I", (java.lang.CharSequence) "!ih", (java.lang.CharSequence[]) strArray3);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!ih\\U0034IH!I" + "'", str4, "!ih\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\!" + "'", str5, "\\!");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test09800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09800");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!hi4300u\\hi!", "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09801");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "1000101", (-114));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09802");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("F", "class [Ljava.lang.String;class [Ljava.lang.String;", "AHI!AAHI!AAHI!AAHI!AAH...u0034HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "F" + "'", str3, "F");
    }

    @Test
    public void test09803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09803");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '9');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'i');
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test09804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09804");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("32.0U1.0U100.0", "                          100\0011\0011");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 19 + "'", int2 == 19);
    }

    @Test
    public void test09805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09805");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("1class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;1", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1class ..." + "'", str2, "1class ...");
    }

    @Test
    public void test09806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09806");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", 'H');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.prependIfMissing("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence) "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("1 100 1 -1 -1 0                                   ", (java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!" + "'", str7, "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.01 100 1 -1 -1 0                                   " + "'", str8, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.01 100 1 -1 -1 0                                   ");
    }

    @Test
    public void test09807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09807");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (java.lang.CharSequence) "A0 0#040A0#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09808");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "hi!-1 100 1 -1 -1 00034hi!-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034-1 100 1 -1 -1 00034hi!", (java.lang.CharSequence[]) strArray2);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0" + "'", str4, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
    }

    @Test
    public void test09809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09809");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09810");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09811");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "-1.0a10.0a0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09812");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "3ava");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09813");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aH H#H4HaH#", "\000\\\ufffdd\001\ufffd\ufffd\000\\u1301\\\ufffdd\001\ufffd\ufffd\000\\u");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09814");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("\\U000D\rHI\\u0000                              ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D\rHI\\u0000                              " + "'", str1, "\\U000D\rHI\\u0000                              ");
    }

    @Test
    public void test09815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09815");
        long[] longArray1 = new long[] { 0L };
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(longArray1, 'f');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(longArray1, 'a');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(longArray1, '6');
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new long[] { 0L });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0" + "'", str3, "0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0" + "'", str5, "0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "0" + "'", str7, "0");
    }

    @Test
    public void test09816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09816");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\001HIH\001\\u0020                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "                           ", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "HI", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "HI", "\001", "HIH", "\001", "\\", "u", "0020", "                           ", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "HI", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" });
    }

    @Test
    public void test09817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09817");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097 9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\A-1-100-100-1A", 67);
// flaky "4) test09817(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str2, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test09818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09818");
        char[] charArray8 = new char[] { ' ' };
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(charArray8, 'a');
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray8);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray8);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", charArray8);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", charArray8);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "               HI               ", 45, charArray8);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray8, ' ');
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "10!0!-1!0", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + " " + "'", str10, " ");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + " " + "'", str17, " ");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test09819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09819");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '\001', ' ');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\001' + "'", char2 == '\001');
    }

    @Test
    public void test09820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09820");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-141004100410 \000#", "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-141004100410 \000#" });
    }

    @Test
    public void test09821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09821");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "I!HI4300U\\hi!", (java.lang.CharSequence) "ang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lan");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09822");
        char[] charArray1 = new char[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.valueOf(charArray1);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray1, '\n');
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1", charArray1);
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test09823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09823");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "A \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09824");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H', (-68), (int) 'h');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -68");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
// flaky "5) test09824(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452" + "'", str3, "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
    }

    @Test
    public void test09825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09825");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "1class ...");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test09826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09826");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("3ava3", "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\1050330979701040\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", "HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test09827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09827");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh" + "'", str2, "hhhhhhhhhhhhhhhhhhhhh!!!\000!!!!\000!!!hhhhhhhhhhhhhhhhhhhhh");
    }

    @Test
    public void test09828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09828");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "97! !104! !105! !33! !97", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09829");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("a\000 \000#\000HI4classa7i.ha6h.ha33.ha3i.ha6h.h", 0, '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a\000 \000#\000HI4classa7i.ha6h.ha33.ha3i.ha6h.h" + "'", str3, "a\000 \000#\000HI4classa7i.ha6h.ha33.ha3i.ha6h.h");
    }

    @Test
    public void test09830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09830");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray6);
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "               HI                              HI                              HI 32.0#1.0#100.0", (java.lang.CharSequence[]) strArray6);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "          h-1.1.0#72.0#0.0#-13.0#101.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence[]) strArray6);
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray6);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.equalsAny(charSequence0, (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test09831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09831");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "0004300000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09832");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("100h10h100h0fHI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!f", "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "\\u0068");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test09833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09833");
        char[] charArray14 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray14);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray14);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "HI", charArray14);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "1 100 1 -1 -1 0                                   ", charArray14);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (int) '!', charArray14);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "!ih!ih!ih!", charArray14);
        int int21 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a10a-1-1a0a0", charArray14);
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 1 + "'", int18 == 1);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test09834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09834");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-1\n1\n0\n10", (java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09835");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes(" -\000-#-\n", "a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: a0230024-----0.101#0.31-#0.0#0.27#0.1----4a0230023");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09836");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "1.0\00010.0\0000.0", (java.lang.CharSequence) "452\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\000...4");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09837");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("1.0h72.0h0.0h-13.0h101.0", "9701040105033097", "#a\000 \000#\0004\000a\000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0h72.0h0.0h-13.0h101.0" + "'", str3, "1.0h72.0h0.0h-13.0h101.0");
    }

    @Test
    public void test09838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09838");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", (java.lang.CharSequence) "I\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n          ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09839");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!" + "'", str1, "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!");
    }

    @Test
    public void test09840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09840");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", ' ');
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "65533H100H1H65533H65533H0", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test09841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09841");
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) " 9701040105033097 ", (java.lang.CharSequence) "aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI#aI I#I4IaI-13100313-13-130", (-51));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Threshold must not be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09842");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "HI!hi!HI!");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "-1.0610.060.0", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test09843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09843");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "HI!1aI I#I4IaI1hi!1aI I#I4IaI11aI I#I4IaI11aI I#I4IaI11aI I#I4IaI1HI!", (java.lang.CharSequence[]) strArray12);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "1.0A72.0A0.0A-13.0A101.0", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test09844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09844");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\A-1-100-100-1A", "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\" + "'", str3, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
    }

    @Test
    public void test09845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09845");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111", "HI!-hi!----HI!", "f");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
    }

    @Test
    public void test09846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09846");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\n', 3, (-44));
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, ' ');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'f');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\\', 43, 65429);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 65429");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test09847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09847");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByCharacterType("1.0\00010.0\0000.0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '#');
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "-1.0 10.0 0.0");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1", ".", "0", "\000", "10", ".", "0", "\000", "0", ".", "0" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "1#.#0#\000#10#.#0#\000#0#.#0" + "'", str5, "1#.#0#\000#10#.#0#\000#0#.#0");
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "", "", "", "\000", "", "", "", "\000", "", "", "" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "1", ".", "0", "\000", "10", ".", "0", "\000", "0", ".", "0" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066" + "'", str9, "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066\\u0066");
    }

    @Test
    public void test09848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09848");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\\u0000fu0034", "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000", (-40));
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\u", "fu" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test09849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09849");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("ac c#c4cac#", "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ac c#c4cac#" + "'", str2, "ac c#c4cac#");
    }

    @Test
    public void test09850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09850");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny(charSequence0, "\\u0061AAAAAAAAAA\\u0061");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09851");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('-');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09852");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", (java.lang.CharSequence) "iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test09853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09853");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfBlank("-1 100 1 -1 -1 00034hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1 100 1 -1 -1 00034hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh" + "'", str2, "-1 100 1 -1 -1 00034hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh");
    }

    @Test
    public void test09854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09854");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "-1-1-0-10");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09855");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("f", (int) '1', "iah4hi!4hai");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "iah4hi!4haiiah4hi!4haiiah4hi!4haiiah4hi!4haiiah4f" + "'", str3, "iah4hi!4haiiah4hi!4haiiah4hi!4haiiah4hi!4haiiah4f");
    }

    @Test
    public void test09856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09856");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!", "117A48A48A51A52A65533A100A1A65533A65533A0A92A117A48A48A51A52");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09857");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "ava", 19);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Lj", ".lang.String;class [Lj", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" });
    }

    @Test
    public void test09858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09858");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("HI!\\U000D                             -1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "00011001110" + "'", str1, "00011001110");
    }

    @Test
    public void test09859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09859");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("a \000#\na", (java.lang.CharSequence) "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "a \000#\na0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str5, "a \000#\na0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test09860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09860");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa", "a\\ \\#\\4\\a\\#", "65533i100i1i65533i65533i0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa" + "'", str3, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa");
    }

    @Test
    public void test09861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09861");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", "\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHIIH!IH!IH!!i!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" + "'", str2, "            \\u0023!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }

    @Test
    public void test09862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09862");
        long[] longArray3 = new long[] { 100, 1, 1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(longArray3, 'a', (int) (byte) 1, (int) (short) 1);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray3, '\n');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray3, ' ');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray3, 'A', (int) (byte) 10, (-27));
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray3, '\001');
        java.lang.String str21 = org.apache.commons.lang3.StringUtils.join(longArray3, '6', 56, (int) (byte) 1);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "100\n1\n1" + "'", str9, "100\n1\n1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100 1 1" + "'", str11, "100 1 1");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "100\0011\0011" + "'", str17, "100\0011\0011");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test09863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09863");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("                                                                                         aa a#a4aaa#", 1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                         aa a#a4aaa#" + "'", str2, "                                                                                         aa a#a4aaa#");
    }

    @Test
    public void test09864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09864");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", " \000#\n");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test09865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09865");
        int int3 = org.apache.commons.lang3.StringUtils.compare("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", "fHI HI HI                                     ", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-57) + "'", int3 == (-57));
    }

    @Test
    public void test09866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09866");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("11aI I#I4IaI1HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444", "false4false4false                                                                                     ", "2h117h48h48h51h529117h48h48h51h52h65533h100h1h65533h65533h0h");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "11aI I#I4IaI1HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444" + "'", str3, "11aI I#I4IaI1HI!hi!HI!444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test09867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09867");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("\ufffdD\001\ufffd\ufffd\000\\U0034", "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ", (int) '9');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdD\001\ufffd\ufffd\000\\U0034" + "'", str3, "\ufffdD\001\ufffd\ufffd\000\\U0034");
    }

    @Test
    public void test09868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09868");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("I", "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 11111111111111111111111111111111111111111111ffff?fff?fffff11111111111111111111111111111111111111111111");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09869");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "H!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09870");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '\\', (int) 'U', 87);
        org.junit.Assert.assertNotNull(intArray1);
// flaky "6) test09870(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertEquals("'" + str5 + "' != '" + "48\\51" + "'", str5, "48\\51");
    }

    @Test
    public void test09871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09871");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("48a48a51a52a65533a100a1a65533a65533a0a92a117", "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449", "97! !104! !105! !33! !97", (int) '\000');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "48a48a51a52a65533a100a1a65533a65533a0a92a117" + "'", str4, "48a48a51a52a65533a100a1a65533a65533a0a92a117");
    }

    @Test
    public void test09872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09872");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("HI------", "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI------" + "'", str2, "HI------");
    }

    @Test
    public void test09873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09873");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("", "a!300U\\hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09874");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "10.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test09875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09875");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("#\nA\n4\n#\n \nA", "97h104h105h33h97");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09876");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "HI!hi!HI!", (java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "                                                   \r                                                    ", (java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "68HI\\u0000", (java.lang.CharSequence[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test09877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09877");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "68.0I-28.0I111.0I10.0", (java.lang.CharSequence) "0 1.0 100.00132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09878");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("\\u002332.0", "a#4a#", "false4false4false                                                                                     ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u002332.0" + "'", str3, "\\u002332.0");
    }

    @Test
    public void test09879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09879");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray1, "");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" });
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" });
    }

    @Test
    public void test09880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09880");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("1.0I72.0I0.0I-13.0I101.0", "FFFF\rFFF\rFFFFF");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-53) + "'", int2 == (-53));
    }

    @Test
    public void test09881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09881");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068", (java.lang.CharSequence) "#...141-!IH#", (-69));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09882");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("49548549548548548548549557555552549548552552549548553552551551552557555");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "49548549548548548548549557555552549548552552549548553552551551552557555" + "'", str1, "49548549548548548548549557555552549548552552549548553552551551552557555");
    }

    @Test
    public void test09883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09883");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("aHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "HI!", 317);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "aHIaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09884");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "117\\48\\48\\51\\52\\65533\\100\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\52", (java.lang.CharSequence) "...4444444...", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09885");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("HI!-141004100410HI!", 11);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "00410HI!" + "'", str2, "00410HI!");
    }

    @Test
    public void test09886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09886");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1", 98, '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test09887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09887");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        boolean boolean4 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "0", (java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test09888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09888");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09889");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "13.0A1.0", (java.lang.CharSequence) "\\u0000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test09890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09890");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("hihi!\rhi!\r\r\r\rhi!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi!", "4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00314", "4hi!4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hihi!\rhi!\r\r\r\rhi!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi!" + "'", str3, "hihi!\rhi!\r\r\r\rhi!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi!");
    }

    @Test
    public void test09891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09891");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence) "HI!hi!HI!                                                               IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09892");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("aI I#I4IaI", "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (int) 'a');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "a", "#", "4", "a" });
    }

    @Test
    public void test09893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09893");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aa a#a4aaa#", "          ", (int) (byte) 1);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "#a4#a", (java.lang.CharSequence[]) strArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.prependIfMissing("----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence[]) strArray8);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "HI!HI!HI!HI!HI!H\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str11, "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test09894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09894");
        java.lang.String[] strArray12 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "");
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray14);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray14);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray14);
        int int18 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray14);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.prependIfMissing("", (java.lang.CharSequence) "65533A100A1A65533A65533A013.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I65533A100A1A65533A65533A0", (java.lang.CharSequence[]) strArray14);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray14);
        java.lang.String[] strArray31 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray33 = org.apache.commons.lang3.StringUtils.stripAll(strArray31, "");
        boolean boolean34 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray33);
        boolean boolean35 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence[]) strArray33);
        java.lang.String str36 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533-100-1-65533-65533-0", (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence[]) strArray33);
        java.lang.String[] strArray38 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str40 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray38, '\n');
        java.lang.String str41 = org.apache.commons.lang3.StringUtils.replaceEach("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", strArray33, strArray38);
        java.lang.String str42 = org.apache.commons.lang3.StringUtils.replaceEach("                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ", strArray14, strArray33);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "I!" + "'", str16, "I!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 13 + "'", int18 == 13);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "65533-100-1-65533-65533-0" + "'", str36, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertNotNull(strArray38);
        org.junit.Assert.assertArrayEquals(strArray38, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str41, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         " + "'", str42, "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ");
    }

    @Test
    public void test09895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09895");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0", (java.lang.CharSequence) "             \0010034\001              ", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09896");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI", 238);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI" + "'", str2, "ffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffffaI I#I4IaI");
    }

    @Test
    public void test09897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09897");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("97-104-105-33-97", " \n444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444\n ", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 25 + "'", int3 == 25);
    }

    @Test
    public void test09898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09898");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str1, "-1\000100\0001\000-1\000-1\0000");
    }

    @Test
    public void test09899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09899");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("340", 755, "03100\n10\n100\n030");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "34003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n030" + "'", str3, "34003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n03003100\n10\n100\n030");
    }

    @Test
    public void test09900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09900");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("13\\u0000", 'D');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "D13\\u0000D" + "'", str2, "D13\\u0000D");
    }

    @Test
    public void test09901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09901");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("100#10#100#0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100#10#100#0" + "'", str1, "100#10#100#0");
    }

    @Test
    public void test09902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09902");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09903");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1" + "'", str1, "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1");
    }

    @Test
    public void test09904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09904");
        char[] charArray4 = new char[] { 'f' };
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0h10.0h0.0", charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-1.0\\10.0\\0.0", charArray4);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             ", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { 'f' });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test09905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09905");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
    }

    @Test
    public void test09906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09906");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", 0, (-32));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09907");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("65533\000#\000#6553365533", "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003", 325, 25);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "65533\000#\000#65533655333AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003" + "'", str4, "65533\000#\000#65533655333AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
    }

    @Test
    public void test09908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09908");
        int int2 = org.apache.commons.lang3.StringUtils.compare("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [L...", "CLASS [LJAVA.LANG.STRING;CLASS [LJAVA.LANG.STRING;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 30 + "'", int2 == 30);
    }

    @Test
    public void test09909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09909");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.", 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09910");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("-71.0\r60.0\r33.0\r31.0\r60.0", "65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r", 111);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "100.1.1", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "-7", ".", ".", ".", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test09911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09911");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test09912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09912");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("h4hi!4h", 9);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h4hi!4h" + "'", str2, "h4hi!4h");
    }

    @Test
    public void test09913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09913");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("\ufffdd\001\ufffd\ufffd\000u0034hi!hi!hi!                                                                                                                                                                                                                       49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000u0034hi!hi!hi!", "49", "48", "49", "48", "48", "48", "48", "49", "57", "55", "52", "49", "48", "52", "52", "49", "48", "53", "52", "51", "51", "52", "57", "55" });
    }

    @Test
    public void test09914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09914");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    " + "'", str2, "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ");
    }

    @Test
    public void test09915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09915");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", 56, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09916");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("97i104i105i33i97", "!IH!IH!IH!IH!IH!IH!IH!IH!I\\u!!61H!IH!IH!IH!IH!IH!IH\\u!!23");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "97i104i105i33i97" + "'", str2, "97i104i105i33i97");
    }

    @Test
    public void test09917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09917");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("hi!", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.stripAll(strArray2, "-1.0\r10.0\r0.0");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray4);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "hi" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi" });
    }

    @Test
    public void test09918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09918");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '9');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '!');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "72973932972973932972973932951950946948935949946948935949948948946948932972973932972973932972973932951950946948935949946948935949948948946948" + "'", str3, "72973932972973932972973932951950946948935949946948935949948948946948932972973932972973932972973932951950946948935949946948935949948948946948");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "72!73!32!72!73!32!72!73!32!51!50!46!48!35!49!46!48!35!49!48!48!46!48!32!72!73!32!72!73!32!72!73!32!51!50!46!48!35!49!46!48!35!49!48!48!46!48" + "'", str5, "72!73!32!72!73!32!72!73!32!51!50!46!48!35!49!46!48!35!49!48!48!46!48!32!72!73!32!72!73!32!72!73!32!51!50!46!48!35!49!46!48!35!49!48!48!46!48");
    }

    @Test
    public void test09919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09919");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-62));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test09920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09920");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("  \r                                                                                        IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55             ");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
    }

    @Test
    public void test09921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09921");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "10h0h-1h", "0.001#0.1#0.21");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09922");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "-1\n1\n0\n10", (java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", 65);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09923");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "33.105.104.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.97.32.32.32.32.32.32.32.32.32.32.32.32.32.32.32.32");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09924");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(strArray2);
    }

    @Test
    public void test09925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09925");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("false4false4false                                                                                     ", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "false4false4false" + "'", str2, "false4false4false");
    }

    @Test
    public void test09926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09926");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("023002300230023002300234", (-47));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "023002300230023002300234" + "'", str2, "023002300230023002300234");
    }

    @Test
    public void test09927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09927");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'h', (-47));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-47) + "'", int2 == (-47));
    }

    @Test
    public void test09928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09928");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\\u0001");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissing("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence) "\\HI\001HI!\\", (java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) ".0h100.0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\u0001" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\HI\001HI!\\!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str5, "\\HI\001HI!\\!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test09929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09929");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray10);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!hi!HI!" + "'", str13, "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test09930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09930");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("#\000 \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", "6                                                   \r                                                    -140404104-16");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6                                                   \r                                                    -140404104-16" + "'", str2, "6                                                   \r                                                    -140404104-16");
    }

    @Test
    public void test09931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09931");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("333333333333333333333-1\0010\0010\00110\001-", "#\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "333333333333333333333-1\0010\0010\00110\001-" + "'", str2, "333333333333333333333-1\0010\0010\00110\001-");
    }

    @Test
    public void test09932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09932");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str2, "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test09933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09933");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("false4false4false                                                                                     ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "false4false4false" + "'", str1, "false4false4false");
    }

    @Test
    public void test09934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09934");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '!');
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1.0010.000.0" + "'", str13, "-1.0010.000.0");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "-1.0!10.0!0.0" + "'", str15, "-1.0!10.0!0.0");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "-1.0a10.0a0.0" + "'", str17, "-1.0a10.0a0.0");
    }

    @Test
    public void test09935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09935");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("3ava3                                                                                                          ", "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: \\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA?a?#?4?A?#");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09936");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("h", "h", 69);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", (java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!" + "'", str8, "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!");
    }

    @Test
    public void test09937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09937");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("11010");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "11010" + "'", str1, "11010");
    }

    @Test
    public void test09938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09938");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", (java.lang.CharSequence) "...\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test09939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09939");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("HI!", "ah h#h4hah#", (-1));
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI!" + "'", str5, "HI!");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test09940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09940");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("32.0\r1.0\r100.0", "32.0#1.0#100.0", (int) (byte) 100);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "!ih\\U0034IH!I", (java.lang.CharSequence[]) strArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, 'f');
        boolean boolean9 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray5);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("1.0\n72.0\n0.0\n-13.0\n101.0", (java.lang.Object[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "", "", "", "", "\r", "", "", "\r", "", "", "", "", "" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ffff\rfff\rfffff" + "'", str8, "ffff\rfff\rfffff");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0" + "'", str10, "1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0");
    }

    @Test
    public void test09941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09941");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains(charSequence0, (int) 'A');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09942");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("-110101101-1", "\\U0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034-110101101-1\\U0034" + "'", str2, "\\U0034-110101101-1\\U0034");
    }

    @Test
    public void test09943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09943");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("           ", (-32), "HI!\rhi!\r\r\r\rHI!HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "           " + "'", str3, "           ");
    }

    @Test
    public void test09944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09944");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("lang.String;class [Ljava.lang.String;", (-25));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "lang.String;class [Ljava.lang.String;" + "'", str2, "lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test09945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09945");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "13", (-43));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 3");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09946");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("97-104-105-33-97");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "97-104-105-33-97" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test09947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09947");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("a3 3#343a3#", "hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihi");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihia3 3#343a3#hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihi" + "'", str2, "hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihia3 3#343a3#hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihih10 0 -1 0hihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihihi");
    }

    @Test
    public void test09948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09948");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09949");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa-----------------------------------------------------------------ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   -                       hi               ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09950");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000\000", "0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0", "-13100313-13-130");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 33??0.0IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\U0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0.0??                                 ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09951");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("1.0472.040.04-13.04101.0");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int10 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray9);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\ufffdd\001\ufffd\ufffd\000", strArray6, strArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray9);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034ah h#h4hah#\\u0020", (java.lang.CharSequence[]) strArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase(" \n\000\n#\n", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence[]) strArray9);
        int int15 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "1.0472.040.04-13.04101.0" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str11, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih \n\000\n#\n" + "'", str14, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih \n\000\n#\n");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test09952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09952");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('1', (int) '\\');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test09953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09953");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("ac c#c4cac#", (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ac c#c4cac#" + "'", str2, "ac c#c4cac#");
    }

    @Test
    public void test09954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09954");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "a\\ \\#\\4\\a\\#", (java.lang.CharSequence) "00340034003400340034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 19 + "'", int2 == 19);
    }

    @Test
    public void test09955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09955");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("a \000#\na", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A \000#\nA" + "'", str2, "A \000#\nA");
    }

    @Test
    public void test09956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09956");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue('9');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 9 + "'", int1 == 9);
    }

    @Test
    public void test09957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09957");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09958");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("-1\0011\0010\00110", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\0011\0010\00110" + "'", str2, "-1\0011\0010\00110");
    }

    @Test
    public void test09959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09959");
        int int2 = org.apache.commons.lang3.StringUtils.compare("                          100\0011\0011", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 33 + "'", int2 == 33);
    }

    @Test
    public void test09960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09960");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "A \000#\n132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 295 + "'", int1 == 295);
    }

    @Test
    public void test09961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09961");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray9);
        int int11 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray9);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence[]) strArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissing("\\u0023", (java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray9);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "        ...", (java.lang.CharSequence[]) strArray9);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-141004100410" + "'", str10, "-141004100410");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\\u002332.0\r1.0\r100.0" + "'", str13, "\\u002332.0\r1.0\r100.0");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test09962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09962");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("\\HI\001HI!\\false\001false\001false");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\\' + "'", char1 == '\\');
    }

    @Test
    public void test09963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09963");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034", "-1\001100\0011\001-1\001-1\0010");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034" + "'", str2, "\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034AHI!A!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHI!A U0034 HI\\U0034");
    }

    @Test
    public void test09964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09964");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("65533\r \000#\n\r \000#\n\r65533\r65533\r", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "65533\r \000#\n\r \000#\n\r65533\r65533\r" + "'", str4, "65533\r \000#\n\r \000#\n\r65533\r65533\r");
    }

    @Test
    public void test09965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09965");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test09966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09966");
        java.lang.CharSequence charSequence2 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("HI!", "ah h#h4hah#", (-1));
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(strArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.startsWithAny(charSequence2, (java.lang.CharSequence[]) strArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissing("-", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI!" + "'", str7, "HI!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#" + "'", str9, "-class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
    }

    @Test
    public void test09967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09967");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("1.0\n72.0\n0.0\n-13.0\n101.0", "65533\r100\r1\r65533\r65533\r0", (int) 'i');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0\n72.0\n0.0\n-13.0\n101.0" + "'", str3, "1.0\n72.0\n0.0\n-13.0\n101.0");
    }

    @Test
    public void test09968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09968");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("                                                                                            ", "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh", (int) 'i', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09969");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains(charSequence0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09970");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\000', 82, (-12));
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '-');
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
    public void test09971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09971");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("65533446553365533", "10\n0\n-1\n0", (-51), (-50));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09972");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", "65533\r100\r1\r65533\r65533\r0a \000#\n!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test09973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09973");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("\ufffdD\001\ufffd\ufffd\000\\U0034                                                                                         AA A#A4AAA#", (-20));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "         AA A#A4AAA#" + "'", str2, "         AA A#A4AAA#");
    }

    @Test
    public void test09974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09974");
        char[] charArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "A\n \n#\n4\nA\n", charArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test09975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09975");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", '6');
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09976");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u004", "                                                   \r                                                   ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u004" });
    }

    @Test
    public void test09977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09977");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "333333333333333333333-1\0010\0010\00110\001-", (-18), (-84));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09978");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '\000');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str3, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "57H55H52H49H48H52H52H49H48H53H52H51H51H52H57H55H45H49H52H48H52H48H52H49H48H52H45H49H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H92H117H48H48H48H100H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H45H49H52H48H52H48H52H49H48H52H45H49H45H49H52H48H52H48H52H49H48H52H45H49" + "'", str5, "57H55H52H49H48H52H52H49H48H53H52H51H51H52H57H55H45H49H52H48H52H48H52H49H48H52H45H49H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H92H117H48H48H48H100H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H32H45H49H52H48H52H48H52H49H48H52H45H49H45H49H52H48H52H48H52H49H48H52H45H49");
    }

    @Test
    public void test09979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09979");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r-1.0910.090.0\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 24, 88);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test09980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09980");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0\r1.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.01.0\n72.0\n0.0\n-13.0\n101.0", "-1.0-10.0-0.0", 306);
        org.junit.Assert.assertNotNull(strArray3);
    }

    @Test
    public void test09981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09981");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("\\U0034\\U0034\\U032.0\\1.0\\100.0\\U0034\\U0034\\U00", "          49 48 49 48 48 48 48 49 5\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034          49 48 49 48 48 48 48 49 5");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test09982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09982");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) " \n\000\n#\n\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09983");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "44444444444444444444444444444444444444444444444444444444444444444" + "'", str1, "44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test09984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09984");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("", "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;a\000 \000#\0004\000a\000#hi!aaaaaaaaaah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
    }

    @Test
    public void test09985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09985");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "-140404104-1                     \\u000d                     -140404104-1", (java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09986");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441", (java.lang.CharSequence) "41004100410hi!-141004100410-141004100410-141004100410-141004100410HI!", (java.lang.CharSequence[]) strArray8);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIhi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIHI!" + "'", str12, "HI!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIhi!ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HIHI!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441" + "'", str13, "1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441");
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "HI!", "!", "", "", "", "HI!" });
    }

    @Test
    public void test09987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09987");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\U000D \001\ufffd\ufffd\000\\u0034 \\U000D", "\\U002332.0\r1.0\r100.");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09988");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", "HI!\\U!!!D                                  \\U!!!DHI!\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!D\\U!!!D                                 \001\ufffd\ufffd\000\\U!!34                                 \\U!!!DHI!", 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034" + "'", str3, "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034");
    }

    @Test
    public void test09989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09989");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "-1!100!100!10");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test09990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09990");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) '\\');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test09991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09991");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("3av", 'f');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '3' + "'", char2 == '3');
    }

    @Test
    public void test09992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09992");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test09993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09993");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("\r-1.0\\10.0\\0.0\r", "1010000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r-1.0\\10.0\\0.0\r" + "'", str2, "\r-1.0\\10.0\\0.0\r");
    }

    @Test
    public void test09994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09994");
        java.lang.CharSequence charSequence2 = null;
        java.lang.CharSequence charSequence3 = null;
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsAny(charSequence3, (java.lang.CharSequence[]) strArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("-140404104-1                     \\u000d                     -140404104-1", charSequence2, (java.lang.CharSequence[]) strArray7);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\001", (java.lang.CharSequence[]) strArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, "-1.0010.000.0");
        java.lang.CharSequence charSequence13 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str9, "-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0." + "'", str12, "-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.-1.0010.000.0-1.-1.0010.000.01-1.0010.000.0.-1.0010.000.0.");
        org.junit.Assert.assertEquals("'" + charSequence13 + "' != '" + "-1." + "'", charSequence13, "-1.");
    }

    @Test
    public void test09995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09995");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) " ", (java.lang.CharSequence) "\\!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test09996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09996");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00001\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test09997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09997");
        char[] charArray4 = new char[] {};
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray4);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1f100f1f-1f-1f0", charArray4);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] {});
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test09998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09998");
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
        java.lang.String str26 = org.apache.commons.lang3.StringUtils.join((java.lang.reflect.AnnotatedElement[]) wildcardClassArray20);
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
    }

    @Test
    public void test09999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test09999");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd\ufffdd\001\ufffd.HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", true);
// flaky "7) test09999(org.apache.commons.lang3.StringUtilsRandoopTest19)":         org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-52) + "'", int3 == (-52));
    }

    @Test
    public void test10000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest19.test10000");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }
}
