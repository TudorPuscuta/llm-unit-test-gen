package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest10 {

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
    public void test05001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05001");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '1');
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "false1false1false" + "'", str7, "false1false1false");
    }

    @Test
    public void test05002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05002");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", "9701040105033097AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!9701040105033097", (int) '3');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissing("1HI!\001hi!\001\001\001\001HI!1", (java.lang.CharSequence) "-140404104-1                     \\u000d                     -140...", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "1HI!\001hi!\001\001\001\001HI!1" + "'", str6, "1HI!\001hi!\001\001\001\001HI!1");
    }

    @Test
    public void test05003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05003");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("4----11010000", "IH!IH!IH!!i!");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "65533", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "4----11010000" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test05004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05004");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('\001');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001" + "'", str1, "\001");
    }

    @Test
    public void test05005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05005");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("                                                   U0034                                                    ", "\n");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "                                                   U0034                                                    " });
    }

    @Test
    public void test05006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05006");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("6                                                   \r                                                    -140404104-16", "i");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "i6                                                   \r                                                    -140404104-16i" + "'", str2, "i6                                                   \r                                                    -140404104-16i");
    }

    @Test
    public void test05007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05007");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;", "10\\-1\\52\\1\\32");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 50 + "'", int2 == 50);
    }

    @Test
    public void test05008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05008");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissing("4hi!4", (java.lang.CharSequence) "\\!", (java.lang.CharSequence[]) strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.prependIfMissing("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", (java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "4hi!4" + "'", str13, "4hi!4");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str15, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test05009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05009");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", (int) 'H', (-44));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05010");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("#", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "\\u0061");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 105?????????????????????????????????????????????????????HI???????????????????????????????????????????????????\\U000D                                 ????\\u0034                                 \\U000D???????????????????????????????????????????????????HI?????????????????????????????????????????????????????                                                                                                         ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05011");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("HI\001HIH\001\\u0020", (int) 'H', '3');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333" + "'", str3, "33333333333333333333333333333HI\001HIH\001\\u0020333333333333333333333333333333");
    }

    @Test
    public void test05012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05012");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1\0010\0010\00110\001-1", "                                                   u0034                       HI               ", (int) (short) 10);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissing("00000340000000034000000003400000000340000000034000", (java.lang.CharSequence) "class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "-1\0010\0010\00110\001-1" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "00000340000000034000000003400000000340000000034000class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;" + "'", str6, "00000340000000034000000003400000000340000000034000class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;");
    }

    @Test
    public void test05013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05013");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("#a\000 \000#\0004\000a\000", 79, (int) '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "#a\000 \000#\0004\000a\000" + "'", str3, "#a\000 \000#\0004\000a\000");
    }

    @Test
    public void test05014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05014");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (-91));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05015");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\u0068", "hi!", 0);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "1 1");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\u0068" + "'", str5, "\\u0068");
    }

    @Test
    public void test05016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05016");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "\\u0034", (java.lang.CharSequence) "0.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05017");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("32.0I1.0I100.0", "6");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0I1.0I100.0" + "'", str2, "32.0I1.0I100.0");
    }

    @Test
    public void test05018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05018");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center(" \000#", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " \000#" + "'", str2, " \000#");
    }

    @Test
    public void test05019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05019");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("                                                   \r                                                   ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                   \r                                                   " + "'", str2, "                                                   \r                                                   ");
    }

    @Test
    public void test05020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05020");
        char[] charArray3 = new char[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.valueOf(charArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray3);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(charArray3, '0');
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;class[Ljava.lang.String;class[Fclass[Ljava.lang.String;class[Ljava.lang.String;", (-18), charArray3);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
    }

    @Test
    public void test05021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05021");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", (java.lang.CharSequence) "034\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05022");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.appendIfMissing("ahi!a", charSequence1, (java.lang.CharSequence[]) strArray12);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "ahi!a" + "'", str17, "ahi!a");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test05023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05023");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\u0000                                                   u0034", "57\00155\00152\00149\00148\00152\00152\00149\00148\00153\00152\00151\00151\00152\00157\00155\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00192\001117\00148\00148\00148\001100\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00132\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149\00145\00149\00152\00148\00152\00148\00152\00149\00148\00152\00145\00149");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u", "                                                   u" });
    }

    @Test
    public void test05024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05024");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "  \r                                                                                                     ", (java.lang.CharSequence) "HI!-141004100410HI!-141004100410-141004100410-141004100410-141004100410HI!", 42);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05025");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '3', (-72), 18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -72");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
    }

    @Test
    public void test05026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05026");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("1ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444441", "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999", "\\U003");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 26??9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999??                          ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05027");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05028");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("class-71.0a60.0a33.0a31.0a60.0", "340100910910090", "hi", 48);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "class-71.0a60.0a33.0a31.0a60.0" + "'", str4, "class-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test05029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05029");
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.valueOf(charArray11);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray11);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-1 100 1 -1 -1 0", charArray11);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.valueOf(charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a #4a#" + "'", str14, "a #4a#");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a #4a#" + "'", str17, "a #4a#");
    }

    @Test
    public void test05030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05030");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000", (java.lang.CharSequence) "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a" + "'", str3, "52\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\0004957\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\000aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
    }

    @Test
    public void test05031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05031");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('5');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '5' + "'", char1 == '5');
    }

    @Test
    public void test05032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05032");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("                                                   u0034                       HI               ", "IIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "                                                   ", "                       H", "               " });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test05033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05033");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1", "034", "34IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u", 9);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1" + "'", str4, "65533I100I1I65533I65533I065533H100H1H65533H65533H0                                                   \r                                                    -140404104-1");
    }

    @Test
    public void test05034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05034");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("9", 2);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9" + "'", str2, "9");
    }

    @Test
    public void test05035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05035");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05036");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("HI\001HI!\001", "", "-1-100-100-10");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI\001HI!\001" + "'", str3, "HI\001HI!\001");
    }

    @Test
    public void test05037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05037");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap(" \000#", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "- \000#-" + "'", str2, "- \000#-");
    }

    @Test
    public void test05038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05038");
        short[] shortArray4 = new short[] { (short) 100, (byte) 10, (byte) 100, (byte) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '#');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\\', 91, (int) '\n');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 10");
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
    public void test05039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05039");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("class [Ljava.lang.String;class [Ljava.lang.String;", (int) '\r');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "lang.String;class [Ljava.lang.String;" + "'", str2, "lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test05040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05040");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("\\u0000", "I!HI4300U\\hi!I!HI4300U\\hi!HI!\000h4hi!4hi!\000\000\000\000HI!I!HI4300U\\hi!I!HI4300U\\hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0000" + "'", str2, "\\u0000");
    }

    @Test
    public void test05041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05041");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "F32.0i1.0i100.0\000AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\000F", charSequence1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05042");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'H' + "'", char1 == 'H');
    }

    @Test
    public void test05043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05043");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("65533100165533655330");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "65533100165533655330" });
    }

    @Test
    public void test05044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05044");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("\\u004", "", 71);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u004" + "'", str3, "\\u004");
    }

    @Test
    public void test05045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05045");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("9", "\\u002332.0 1.0 100.0", " ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9" + "'", str3, "9");
    }

    @Test
    public void test05046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05046");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "10!-1!52!1!32");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05047");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aa a#a4aaa#", "          ", (int) (byte) 1);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray6);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "65533\001100\0011\00165533\00165533\0010", (java.lang.CharSequence[]) strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "-1-100-100-10", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test05048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05048");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (java.lang.CharSequence) "class-71.0a60.0a33.0a31.0a60.0", (-18));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05049");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\001", (-578));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05050");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("1.0\00010.0\0000.0", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0\00010.0\0000.0" + "'", str2, "1.0\00010.0\0000.0");
    }

    @Test
    public void test05051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05051");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("#HI!-141...#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#...141-!IH#" + "'", str1, "#...141-!IH#");
    }

    @Test
    public void test05052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05052");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "AHI!AAHI!AAHI!AAHI!AAH...                                                   u0034                       HI               ", "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05053");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("HI! hi! HI!", "1.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI! hi! HI!" + "'", str2, "HI! hi! HI!");
    }

    @Test
    public void test05054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05054");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("          ", "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (-50), (-17));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -50");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "          " });
    }

    @Test
    public void test05055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05055");
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray8, strArray10);
        int int13 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissing("32.0I1.0I100.0", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence[]) strArray10);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.joinWith("-140404104-1", (java.lang.Object[]) strArray10);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "141004100410                                                   u0034                                                    141004100410", (java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str14, "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!" + "'", str15, "HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test05056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05056");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\r\r", (java.lang.CharSequence) "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05057");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("1.0I72.0I0.0I-13.0I101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0i72.0i0.0i-13.0i101.0" + "'", str1, "1.0i72.0i0.0i-13.0i101.0");
    }

    @Test
    public void test05058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05058");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("32.0 1.0 100.0", "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097HI!9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", "AAAAAAAAAA");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test05059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05059");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999", (int) '4', 52);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "...999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999" + "'", str3, "...999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999");
    }

    @Test
    public void test05060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05060");
        int int2 = org.apache.commons.lang3.CharUtils.compare('I', '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 21 + "'", int2 == 21);
    }

    @Test
    public void test05061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05061");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", (java.lang.CharSequence) "AAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", charSequence2, "i!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test05062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05062");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'I');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'h');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(byteArray6, 'f', 0, (int) 'A');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 65");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1 100 1 -1 -1 0" + "'", str10, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1I100I1I-1I-1I0" + "'", str12, "-1I100I1I-1I-1I0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1h100h1h-1h-1h0" + "'", str14, "-1h100h1h-1h-1h0");
    }

    @Test
    public void test05063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05063");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               " + "'", str2, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ");
    }

    @Test
    public void test05064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05064");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("-141004100410", "\\u0023");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-141004100410" + "'", str2, "-141004100410");
    }

    @Test
    public void test05065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05065");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("13.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I", "65533A100A1A65533A65533A0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533A100A1A65533A65533A013.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I65533A100A1A65533A65533A0" + "'", str2, "65533A100A1A65533A65533A013.0I101.0-1.0I72.0I0.0IaHI!hi!HI!\\u003413.0I101.0-1.0I72.0I0.0I65533A100A1A65533A65533A0");
    }

    @Test
    public void test05066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05066");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452" + "'", str1, "9749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749749241174484484514524655334100414655334655334049241174484484514524974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974974924117448448451452465533410041465533465533404924117448448451452");
    }

    @Test
    public void test05067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05067");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "-------------------------------140404104-1------------------------------", (java.lang.CharSequence) "\\u0061");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05068");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("-130303103-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-130303103-1" + "'", str1, "-130303103-1");
    }

    @Test
    public void test05069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05069");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class", 4, "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class" + "'", str3, "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
    }

    @Test
    public void test05070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05070");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("HI!", "100910910090", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 55 + "'", int3 == 55);
    }

    @Test
    public void test05071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05071");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D" + "'", str1, "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D");
    }

    @Test
    public void test05072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05072");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("340");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "340" + "'", str1, "340");
    }

    @Test
    public void test05073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05073");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test05074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05074");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", "100\n1\n1");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test05075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05075");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("65533\r65533\r4\r4\r65533\r", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533\r65533\r4\r4\r65533\r" + "'", str2, "65533\r65533\r4\r4\r65533\r");
    }

    @Test
    public void test05076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05076");
        double[] doubleArray5 = new double[] { 1.0d, 72, 0, (-13), 101 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray5, 'a');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 1.0d, 72.0d, 0.0d, (-13.0d), 101.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str7, "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str9, "1.0a72.0a0.0a-13.0a101.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str11, "1.0472.040.04-13.04101.0");
    }

    @Test
    public void test05077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05077");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (-31), 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05078");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("0000                                                   u0034                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0000                                                   u0034                                                    " + "'", str1, "0000                                                   u0034                                                    ");
    }

    @Test
    public void test05079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05079");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "3100\n10\n100\n03", (java.lang.CharSequence) "class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05080");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("a \000#\na");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a \000#\n" + "'", str1, "a \000#\n");
    }

    @Test
    public void test05081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05081");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("a\r \r#\r4\ra\r#", (-18), '3');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str3, "a\r \r#\r4\ra\r#");
    }

    @Test
    public void test05082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05082");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('6');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05083");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "aI I#I4IaI#", (java.lang.CharSequence) "0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05084");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "0\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", (int) '6');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05085");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("65533\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533", "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4655HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4h");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533" + "'", str3, "65533\r4\r4\r65533\r\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\00065533\r4\r4\r65533\r65533");
    }

    @Test
    public void test05086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05086");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("                                                   U0034                                                    ", (int) '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4                                                    " + "'", str2, "4                                                    ");
    }

    @Test
    public void test05087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05087");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "034                                                    ", '5');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test05088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05088");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "65533-100-1-65533-65533-0", (java.lang.CharSequence) "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05089");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.nio.charset.Charset charset3 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4');
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray2, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray2, ' ');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray2, 'a', 87, (-96));
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ahi!a" + "'", str4, "ahi!a");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "9741044105433497" + "'", str6, "9741044105433497");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ahi!a" + "'", str8, "ahi!a");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "97 104 105 33 97" + "'", str10, "97 104 105 33 97");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test05090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05090");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("HI!                                 \\U000D                                 hi!              ", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\001\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!                                 \\U000D                                 hi!              " + "'", str2, "HI!                                 \\U000D                                 hi!              ");
    }

    @Test
    public void test05091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05091");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '!');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'A', (-91), (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -91");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test05092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05092");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test05093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05093");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "#a\000 \000#\0004\000a\000", (java.lang.CharSequence) "A          ...A");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05094");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray8, 'I');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray8, 'I');
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "aI I#I4IaI#" + "'", str12, "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "aI I#I4IaI#" + "'", str14, "aI I#I4IaI#");
    }

    @Test
    public void test05095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05095");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("\\U0049", "1 1", (int) '0', (-4));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05096");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'H' + "'", char2 == 'H');
    }

    @Test
    public void test05097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05097");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\ufffd\ufffd\000\\u0034", "101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u0034" + "'", str2, "\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05098");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str1, "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test05099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05099");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("10H0H-1H0", "lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10H0H-1H0" + "'", str2, "10H0H-1H0");
    }

    @Test
    public void test05100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05100");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("\\u000a", "\r-1\001100\0011\001-1\001-1\0010\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u000a" + "'", str2, "\\u000a");
    }

    @Test
    public void test05101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05101");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray12);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray12);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("hhhhhhhh", (java.lang.CharSequence) "6553331003136553336553330", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!hi!HI!" + "'", str15, "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hhhhhhhh" + "'", str17, "hhhhhhhh");
    }

    @Test
    public void test05102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05102");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("\ufffdD\001\ufffd\ufffd\000\\U0034");
        org.junit.Assert.assertNotNull(strArray1);
// flaky "1) test05102(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "U", "0034", "\ufffd", "D", "\001", "\ufffd\ufffd", "\000", "\\", "U", "0034" });
    }

    @Test
    public void test05103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05103");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "4hi!4", (java.lang.CharSequence) "\r\r                                                   U0034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05104");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05105");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "-1 100 1 -1 -1 0", (-18));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05106");
        char[] charArray12 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray12);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray12);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a", charArray12);
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test05107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05107");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "79-33-501-401-79");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05108");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-1!100!100!10", "-1 100 1 -1 -1 00034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05109");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test05110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05110");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str1, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test05111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05111");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("0001", "65533-100-1-65533-65533-0", "ffffffffffffffffff-1a100a1a-1a-1a0ffffffffffffffffff");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0001" + "'", str3, "0001");
    }

    @Test
    public void test05112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05112");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "6a#4a#aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa6", (java.lang.CharSequence) "104-145241432");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05113");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\\u000a", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 92, (byte) 117, (byte) 48, (byte) 48, (byte) 48, (byte) 97 });
    }

    @Test
    public void test05114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05114");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ", "A          ...A", "00h0100h10h165533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih00h0100h10h1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               " + "'", str3, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       hi               ");
    }

    @Test
    public void test05115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05115");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("----------------------HIHIHIHIHIHIHIHIHIHI", "ah h#h4hah#\\u0020");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "----------------------HIHIHIHIHIHIHIHIHIHI" + "'", str2, "----------------------HIHIHIHIHIHIHIHIHIHI");
    }

    @Test
    public void test05116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05116");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\\U0023", 35, '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test05117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05117");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("A\n \n#\n4\nA\n#", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "A\n \n#\n", "\nA\n#" });
    }

    @Test
    public void test05118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05118");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("1.0a72.0a0.0a-13.0a101.0", "65533\r4\r4\r65533\r65533");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str2, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test05119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05119");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI", 402);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI" + "'", str2, "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
    }

    @Test
    public void test05120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05120");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("1.0a72.0a0.0a-13.0a101.0");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.joinWith("32.0 1.0 100.0", (java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1", ".", "0", "a", "72", ".", "0", "a", "0", ".", "0", "a", "-", "13", ".", "0", "a", "101", ".", "0" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00" + "'", str3, "132.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.07232.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0032.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.0-32.0 1.0 100.01332.0 1.0 100.0.32.0 1.0 100.0032.0 1.0 100.0a32.0 1.0 100.010132.0 1.0 100.0.32.0 1.0 100.00");
    }

    @Test
    public void test05121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05121");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!", "41004");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + "'", str2, "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Test
    public void test05122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05122");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "ah h#h4hah#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test05123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05123");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("", "10a-1a52a1a32", "ava");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05124");
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator(" ", "4hi!4");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("ah h#h4hah#", (java.lang.CharSequence) "\\u0020", (java.lang.CharSequence[]) strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "0001", (java.lang.CharSequence[]) strArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.prependIfMissing("HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", (java.lang.CharSequence) "65533\r4\r4\r65533\r65533\r", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { " " });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "ah h#h4hah#\\u0020" + "'", str8, "ah h#h4hah#\\u0020");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!" + "'", str10, "65533\r4\r4\r65533\r65533\rHI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!");
    }

    @Test
    public void test05125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05125");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) " \r#\r4\ra\r#", (int) '#');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05126");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\001');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = org.apache.commons.lang3.StringUtils.toString(byteArray6, " 034 ");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message:  034 ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-1\001100\0011\001-1\001-1\0010" + "'", str14, "-1\001100\0011\001-1\001-1\0010");
    }

    @Test
    public void test05127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05127");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, 'a', (int) '0', (-9));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '1', (int) '3', (-12));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001', 33, 104);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 104");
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
    public void test05128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05128");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449", '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '5' + "'", char2 == '5');
    }

    @Test
    public void test05129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05129");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\\u0031", (int) (short) 100, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031");
    }

    @Test
    public void test05130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05130");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("-1a100a1a-1a-1a0", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1a100a1a-1a-1a0" + "'", str2, "-1a100a1a-1a-1a0");
    }

    @Test
    public void test05131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05131");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "65533h100h1h65533h65533h0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05132");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("", " \n\000\n#\n\n100");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05133");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad(" \r#\r4\ra\r#", (-91), "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + " \r#\r4\ra\r#" + "'", str3, " \r#\r4\ra\r#");
    }

    @Test
    public void test05134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05134");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "                                                   U0034                                                    ", (java.lang.CharSequence) "4.2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05135");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "0\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05136");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray4);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "I!", (java.lang.CharSequence[]) strArray4);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "I!" + "'", str5, "I!");
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "I!" });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "I!" + "'", str10, "I!");
    }

    @Test
    public void test05137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05137");
        byte[] byteArray1 = new byte[] { (byte) 10 };
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(byteArray1, '-');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.toString(byteArray1, "HI!#hi!####HI!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: HI!#hi!####HI!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 10 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "10" + "'", str3, "10");
    }

    @Test
    public void test05138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05138");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("101000019741044105433497", charset1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray2, '4', (-13), 30);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -13");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 49, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 57, (byte) 55, (byte) 52, (byte) 49, (byte) 48, (byte) 52, (byte) 52, (byte) 49, (byte) 48, (byte) 53, (byte) 52, (byte) 51, (byte) 51, (byte) 52, (byte) 57, (byte) 55 });
    }

    @Test
    public void test05139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05139");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "0\0014AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\\U00\001\ufffdD\001\ufffd\ufffd\000\\U00\0014\001", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034");
// flaky "2) test05139(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.47d + "'", double2 == 0.47d);
    }

    @Test
    public void test05140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05140");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("ahi0000a", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001ahi0000a\001" + "'", str2, "\001ahi0000a\001");
    }

    @Test
    public void test05141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05141");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003" + "'", str1, "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003");
    }

    @Test
    public void test05142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05142");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("0034", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0034" + "'", str2, "0034");
    }

    @Test
    public void test05143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05143");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '#', (int) '3');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 51 + "'", int2 == 51);
    }

    @Test
    public void test05144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05144");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('5');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05145");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 1, (short) 0, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h', (-48), 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -48");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 1, (short) 0, (short) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1\n1\n0\n10" + "'", str6, "-1\n1\n0\n10");
    }

    @Test
    public void test05146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05146");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("-1f1f0f10");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '-' + "'", char1 == '-');
    }

    @Test
    public void test05147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05147");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000255u", (java.lang.CharSequence) "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05148");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "HI!\001hi!\001\001\001\001HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test05149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05149");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '5');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test05150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05150");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '\r', 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test05151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05151");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("-1.0#10.0#0.0", (-43), "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0#10.0#0.0" + "'", str3, "-1.0#10.0#0.0");
    }

    @Test
    public void test05152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05152");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "I!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05153");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", "D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05154");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "I!-1.0\00010.0\0000.0-1.974101054334970034-1.0\00010.0\0000.0-1.9741044105433497", (int) '6');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05155");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'i' + "'", char1 == 'i');
    }

    @Test
    public void test05156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05156");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "                                 D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 369);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05157");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ", 0, "hhhhhhhh");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                " + "'", str3, "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                ");
    }

    @Test
    public void test05158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05158");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0" + "'", str1, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
    }

    @Test
    public void test05159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05159");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!", "-1.0#10.0#0.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!" + "'", str2, "AHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAHI!AAH\\!");
    }

    @Test
    public void test05160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05160");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("4979741044105433", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#4979741044105433#" + "'", str2, "#4979741044105433#");
    }

    @Test
    public void test05161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05161");
        double[] doubleArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'i');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test05162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05162");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("ah4hi!4ha", "HI! hi!    HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ah4hi!4ha" + "'", str2, "ah4hi!4ha");
    }

    @Test
    public void test05163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05163");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a", "class [Ljava.lang.String;class [I", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) ' ');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a" + "'", str4, "a023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    a");
    }

    @Test
    public void test05164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05164");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "1.0472.040.04");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05165");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(longArray5, '9', (int) (short) 10, (-32));
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(longArray5, '!');
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.join(longArray5, 'a');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "10!-1!52!1!32" + "'", str17, "10!-1!52!1!32");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "10a-1a52a1a32" + "'", str19, "10a-1a52a1a32");
    }

    @Test
    public void test05166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05166");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", (java.lang.CharSequence) "3ava3");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05167");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001", '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001" + "'", str2, "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001");
    }

    @Test
    public void test05168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05168");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("1.0072.000.00-13.00101.0", "-1.0I10.0I0.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0072.000.00-13.00101.0" + "'", str2, "1.0072.000.00-13.00101.0");
    }

    @Test
    public void test05169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05169");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "100\n1\n1100\n1\n1", (java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", 295);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 238 + "'", int3 == 238);
    }

    @Test
    public void test05170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05170");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0", "92\n85\n48\n48\n48\n68\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n1\n-17\n-65\n-67\n-17\n-65\n-67\n0\n92\n117\n48\n48\n51\n52\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n32\n92\n85\n48\n48\n48\n68");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0" + "'", str2, "\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0-52-110101101-1\\u002332.0 1.0 100.0");
    }

    @Test
    public void test05171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05171");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("\\U0034IH!I", "hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0034IH!I" + "'", str2, "\\U0034IH!I");
    }

    @Test
    public void test05172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05172");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0#72.0#0.0#-13.0#101.0");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.prependIfMissing("i6                                                   \r                                                    -140404104-16i", (java.lang.CharSequence) "-52-110101101-1", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "1.0#72.0#0.0#-13.0#101.0" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-52-110101101-1i6                                                   \r                                                    -140404104-16i" + "'", str4, "-52-110101101-1i6                                                   \r                                                    -140404104-16i");
    }

    @Test
    public void test05173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05173");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("-1\0010\0010\00110\001-", 59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05174");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "6                                                   u0034                                                    6");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\u-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05175");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!" + "'", str1, "HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test05176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05176");
        int int2 = org.apache.commons.lang3.CharUtils.compare('a', '6');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 43 + "'", int2 == 43);
    }

    @Test
    public void test05177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05177");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\r-1.0\\10.0\\0.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "", "-1.0\\10.0\\0.0" });
    }

    @Test
    public void test05178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05178");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097", 99, "-1 100 1 -1 -1 0003416106-16106-161");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097" + "'", str3, "9701040105033097970104010503309797010401050330979701040105033097\r970104010503309797010401050330979701040105033097\r97010401050330979701040105033097970104010503309797010401050330979701040105033097");
    }

    @Test
    public void test05179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05179");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((-18));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05180");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05181");
        int int2 = org.apache.commons.lang3.CharUtils.compare('#', 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-62) + "'", int2 == (-62));
    }

    @Test
    public void test05182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05182");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n", (-3), 'H');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n" + "'", str3, "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
    }

    @Test
    public void test05183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05183");
        int int2 = org.apache.commons.lang3.CharUtils.compare('i', 'h');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test05184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05184");
        int int3 = org.apache.commons.lang3.StringUtils.compare("6                                                   \r                                                    -140404104-16", "65533#100#1#65533#65533#0", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-21) + "'", int3 == (-21));
    }

    @Test
    public void test05185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05185");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "                                                   \r                                                    -140404104-1", (java.lang.CharSequence) "1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05186");
        char[] charArray7 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(charArray7, 'H', (int) (short) 10, (-22));
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test05187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05187");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("32.0#1.0#100.0", 'H', 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "32.0#1.0#100.0" + "'", str3, "32.0#1.0#100.0");
    }

    @Test
    public void test05188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05188");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0a72.0a0.0a-13.0a101.0", '\r');
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0", "32.0I1.0I100.0");
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.replaceEach("01001", strArray5, strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("", (java.lang.CharSequence) "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "1.0a72.0a0.0a-13.0a101.0" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "-1 100 1 -1 -1 0" });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "01001" + "'", str9, "01001");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034" + "'", str10, "\\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034");
    }

    @Test
    public void test05189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05189");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5", "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5" + "'", str2, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5");
    }

    @Test
    public void test05190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05190");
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
        boolean boolean24 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "97!104!105!33!97", charArray14);
        boolean boolean25 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa             ", charArray14);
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test05191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05191");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("101000019741044105433497", "hi!\\U0000                                                   U0034                                                    HI!\\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    \\U0000                                                   U0034                                                    hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "101000019741044105433497" + "'", str2, "101000019741044105433497");
    }

    @Test
    public void test05192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05192");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("65533\r65533\r4\r4\r65533\r", "");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533\r65533\r4\r4\r65533\r" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test05193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05193");
        double[] doubleArray3 = new double[] { ' ', 1L, (short) 100 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'H');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'a');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray3, '\\');
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 32.0d, 1.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "32.0H1.0H100.0" + "'", str7, "32.0H1.0H100.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "32.0a1.0a100.0" + "'", str9, "32.0a1.0a100.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "32.0\\1.0\\100.0" + "'", str11, "32.0\\1.0\\100.0");
    }

    @Test
    public void test05194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05194");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("a #4a#HIa #4a#", "4979741044105433");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#HIa #4a#" + "'", str2, "a #4a#HIa #4a#");
    }

    @Test
    public void test05195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05195");
        float[] floatArray0 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(floatArray0, 'i');
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test05196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05196");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('a', 266);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test05197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05197");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", 85);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;" + "'", str2, "g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test05198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05198");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("aI I#I4IaI");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aI I#I4IaI" + "'", str1, "aI I#I4IaI");
    }

    @Test
    public void test05199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05199");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("48a48a51a52a65533a100a1a65533a65533a0a92a117", 'i');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "48a48a51a52a65533a100a1a65533a65533a0a92a117" + "'", str2, "48a48a51a52a65533a100a1a65533a65533a0a92a117");
    }

    @Test
    public void test05200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05200");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "65533H100H1H65533H655");
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 54, 53, 53, 51, 51, 72, 49, 48, 48, 72, 49, 72, 54, 53, 53, 51, 51, 72, 54, 53, 53 });
    }

    @Test
    public void test05201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05201");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("117\\48\\48\\51\\52\\65533\\100\\1\\65533\\65533\\0\\92\\117\\48\\48\\51\\52", 111);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05202");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.toString(byteArray6, "1h10h-1h10h-1h1");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 1h10h-1h10h-1h1");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test05203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05203");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", " 105033097  9701040 ", 306);
// flaky "3) test05203(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034" + "'", str3, "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034");
    }

    @Test
    public void test05204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05204");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, '\\', 0, (int) (short) 1);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray2);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str6, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str9, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05205");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", 12);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ihaaaaaaa..." + "'", str2, "ihaaaaaaa...");
    }

    @Test
    public void test05206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05206");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("13.0I101.0-1.0I72.0I0.0I");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "13.0I101.0-1.0I72.0I0.0I" });
    }

    @Test
    public void test05207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05207");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "32.0h1.0h100.0", (java.lang.CharSequence) "A");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05208");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi", (-32));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05209");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49" + "'", str1, "57\r55\r52\r49\r48\r52\r52\r49\r48\r53\r52\r51\r51\r52\r57\r55\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r92\r117\r48\r48\r48\r100\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r32\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49\r45\r49\r52\r48\r52\r48\r52\r49\r48\r52\r45\r49");
    }

    @Test
    public void test05210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05210");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("1004141", "\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1004141" + "'", str2, "1004141");
    }

    @Test
    public void test05211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05211");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("g;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", "-1.0 10.0 0.0");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test05212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05212");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("HI\001HIH\001", "", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4I-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4\001-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4I-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4\001-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4" + "'", str3, "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4I-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4\001-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4I-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4H-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4\001-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4");
    }

    @Test
    public void test05213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05213");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05214");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '1' + "'", char2 == '1');
    }

    @Test
    public void test05215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05215");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("-71.0a60.0a33.0a31.0a60.0", "", "class-71.0a60.0a33.0a31.0a60.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-71.0a60.0a33.0a31.0a60.0" + "'", str3, "-71.0a60.0a33.0a31.0a60.0");
    }

    @Test
    public void test05216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05216");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001" + "'", str1, "\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001");
    }

    @Test
    public void test05217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05217");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "\\u0000                                                   u0034", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str3, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test05218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05218");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("HI\001HI!\001", (int) '1');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001" + "'", str2, "HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001HI\001HI!\001");
    }

    @Test
    public void test05219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05219");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0" });
    }

    @Test
    public void test05220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05220");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", charArray9);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(charArray9, 'f', 92, (-91));
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test05221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05221");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "3ava3", "HI!                                 \\U000D                                 hi!              ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05222");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rhi\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("                                                   \r                                                    -140404104-1", strArray2, strArray4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 2 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\001\ufffd\ufffd\000\\u3", "hi" });
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\000" });
    }

    @Test
    public void test05223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05223");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!", "\\u0000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!" + "'", str2, "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!");
    }

    @Test
    public void test05224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05224");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("        ...", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "        ..." + "'", str2, "        ...");
    }

    @Test
    public void test05225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05225");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase(" -\000-#-\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " -\000-#-\n" + "'", str1, " -\000-#-\n");
    }

    @Test
    public void test05226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05226");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05227");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdD\001\ufffd\ufffd\000\\U0034\000\000\000\000\000\000\000\000\000\000VA.LANG.sTRING;CLASS [lJAVA.LANG.sTRING;CLASS [lJAVA#", "\\u0066");
// flaky "4) test05227(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test05228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05228");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0\r1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.01.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", 11);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0#72.0#0." + "'", str2, "1.0#72.0#0.");
    }

    @Test
    public void test05229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05229");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("#...141-!IH#", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#...141-!IH#" + "'", str2, "#...141-!IH#");
    }

    @Test
    public void test05230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05230");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\0010034", (-40));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05231");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\\!", "aa a#a4aaa#");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray2);
        java.lang.Class<?> wildcardClass4 = strArray2.getClass();
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\!" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test05232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05232");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("1.0 72.0 0.0 -13.0 101.0", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str2, "1.0 72.0 0.0 -13.0 101.0");
    }

    @Test
    public void test05233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05233");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!HI", 325);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05234");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111" + "'", str2, "11111111111111111111111111111111111111111111ffff\rfff\rfffff11111111111111111111111111111111111111111111");
    }

    @Test
    public void test05235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05235");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("105033097  9701040", 204);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "105033097  9701040" + "'", str2, "105033097  9701040");
    }

    @Test
    public void test05236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05236");
        char[] charArray10 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray10);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray10);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", charArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "65533-100-1-65533-65533-0", charArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.join(charArray10, '\r', (int) 'h', (int) '5');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 53");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test05237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05237");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", '\\');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-" });
    }

    @Test
    public void test05238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05238");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (-578), 755);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05239");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("\\U005C", "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-7) + "'", int2 == (-7));
    }

    @Test
    public void test05240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05240");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("9");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9" + "'", str1, "9");
    }

    @Test
    public void test05241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05241");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", (java.lang.CharSequence) "hi");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test05242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05242");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str2, "10.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test05243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05243");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("", "   \0010034\001    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05244");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("6", "          141004100410           ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "6" });
    }

    @Test
    public void test05245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05245");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05246");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "ss [L...ang.String;cla.lavass [Ljang.String;cla.lavass [Ljang.String;cla.lavass [Ljacl");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "32", "0I1", "0I100", "0\000", "\000\000" });
    }

    @Test
    public void test05247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05247");
        java.lang.CharSequence charSequence3 = null;
        char[] charArray11 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(charArray11, '\000');
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence3, charArray11);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join(charArray11, '\r');
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ih!ih!ih!", (-578), charArray11);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", charArray11);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a\000 \000#\0004\000a\000#" + "'", str14, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "a\r \r#\r4\ra\r#" + "'", str17, "a\r \r#\r4\ra\r#");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test05248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05248");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u" + "'", str2, "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
    }

    @Test
    public void test05249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05249");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05250");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "100\0011\0011", 60);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05251");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", 27);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test05252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05252");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", 325, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
// flaky "5) test05252(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0" + "'", str3, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0");
    }

    @Test
    public void test05253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05253");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023", "A\000 \000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000#" + "'", str2, "A\000 \000#\0004\000A\000#HI!AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\\u0023A\000 \000#\0004\000A\000#");
    }

    @Test
    public void test05254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05254");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("aa a#a4aaa#", "65533\000#\000#6553365533");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aa a#a4aaa#" + "'", str2, "aa a#a4aaa#");
    }

    @Test
    public void test05255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05255");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray11);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray11);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray11);
        java.lang.String[] strArray17 = org.apache.commons.lang3.StringUtils.stripAll(strArray11);
        int int18 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (java.lang.CharSequence[]) strArray17);
        java.lang.CharSequence charSequence19 = org.apache.commons.lang3.StringUtils.firstNonBlank((java.lang.CharSequence[]) strArray17);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!" + "'", str14, "HI!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + charSequence19 + "' != '" + "HI!" + "'", charSequence19, "HI!");
    }

    @Test
    public void test05256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05256");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a', '\\');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test05257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05257");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("1.0a72.0a0.0a-13.0a101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str1, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test05258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05258");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1", 302);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         " + "'", str2, "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ");
    }

    @Test
    public void test05259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05259");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("9I!hi!9I!                                                               ", "               HI               ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "9I!hi!9I!                                                               " + "'", str2, "9I!hi!9I!                                                               ");
    }

    @Test
    public void test05260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05260");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence) "65533\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\rAAAAAAAAAAAA\\U005CAAAAAAAAAAAA\r65533\r65533\r");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", charSequence2, "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
    }

    @Test
    public void test05261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05261");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "!IH!IH!IH!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05262");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("a0 0#040a0#", (int) '0', "\rHI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\rHI\\u0000         a0 0#040a0#\rHI\\u0000          " + "'", str3, "\rHI\\u0000         a0 0#040a0#\rHI\\u0000          ");
    }

    @Test
    public void test05263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05263");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", 27, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05264");
        char[] charArray8 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.valueOf(charArray8);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "101000019741044105433497", charArray8);
        int int12 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", charArray8);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "1.0 72.0 0.0 -13.0 101.0", charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + " \000#\n" + "'", str10, " \000#\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test05265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05265");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("\n\n\n\n\n\n\n\n\n\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test05266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05266");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-1.0 10.0 0.0", (java.lang.CharSequence) "hi", (-578));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05267");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\\u0030", (java.lang.CharSequence) "                                                                     ", (-55));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05268");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", '\n', 'H');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str3, "65533\r100\r1\r65533\r65533\r0----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test05269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05269");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "034", (java.lang.CharSequence) "class [Ljava.lang.String;class [I");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05270");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("10h0h-1h", (-2));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05271");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05272");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(56);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05273");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "a\n \n#\n4\na\n#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05274");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05275");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48", "#-1\001100\0011\001-1\001-1\0010#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48" + "'", str2, "45a49a32a49a48a48a32a49a32a45a49a32a45a49a32a48");
    }

    @Test
    public void test05276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05276");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52", "false4false4false                                                                                     ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52" + "'", str2, "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I52");
    }

    @Test
    public void test05277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05277");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray7 = org.apache.commons.lang3.StringUtils.stripAll(strArray5, "HI!hi!HI!");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissing("\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray7);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence[]) strArray7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray7);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str8, "\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNull(str10);
    }

    @Test
    public void test05278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05278");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('\\');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05279");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '-');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '-' + "'", char1 == '-');
    }

    @Test
    public void test05280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05280");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("AHI!AAHI!AAHI!AAHI!AAH...", "aaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH..." + "'", str2, "AHI!AAHI!AAHI!AAHI!AAH...");
    }

    @Test
    public void test05281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05281");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("13.0A1.0", "HI!HI!HI!HI!HI!H\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-55) + "'", int2 == (-55));
    }

    @Test
    public void test05282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05282");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", (java.lang.CharSequence) "false4false4false                                                                                     ", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05283");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("1010000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1010000" + "'", str1, "1010000");
    }

    @Test
    public void test05284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05284");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("\000\000\000\000\000\000\000\000\000\000", "h4hi!4h");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "-1\0010\0010\00110\001-1", (java.lang.CharSequence[]) strArray4);
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\000\000\000\000\000\000\000\000\000\000" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test05285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05285");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "...4444444...");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05286");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\\u0023");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray2);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray6, 'h');
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "a0 0#040a0#", (java.lang.CharSequence[]) strArray6);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEach("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", strArray2, strArray6);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u0023" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "HI!" + "'", str8, "HI!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava" + "'", str10, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava");
    }

    @Test
    public void test05287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05287");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str1, "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test05288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05288");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05289");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("100\n1\n1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100\n1\n" + "'", str1, "100\n1\n");
    }

    @Test
    public void test05290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05290");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\HI\001HI!\\false\001false\001false", "92085048048048068032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032010-170-650-670-170-650-67000920117048048051052032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032032092085048048048068");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05291");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-1-100-100-10", (java.lang.CharSequence) "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05292");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-52), (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r..." + "'", str3, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r...");
    }

    @Test
    public void test05293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05293");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 57);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05294");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str1, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
    }

    @Test
    public void test05295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05295");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("HI!-141...\\u0000", "\\HI\001HI!\\false\001false\001false", "-");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!-141...\\u0000" + "'", str3, "HI!-141...\\u0000");
    }

    @Test
    public void test05296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05296");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.prependIfMissing("HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa", (java.lang.CharSequence) "1.0472.040.04", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0472.040.04HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa" + "'", str3, "1.0472.040.04HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\raaaaaaaaa");
    }

    @Test
    public void test05297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05297");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-48));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05298");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA1.0472.040.04-13.04101.0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa1.0472.040.04-13.04101.0");
    }

    @Test
    public void test05299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05299");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-------------------------------140404104-1------------------------------", "6                                                   u0034                                                    6");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05300");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("", 69, (int) '\\');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05301");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("11aI I#I4IaI1", "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", 47, (-62));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05302");
        int int3 = org.apache.commons.lang3.StringUtils.compare("HI HI HI 32.0#1.0#100.0", "13010", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 23 + "'", int3 == 23);
    }

    @Test
    public void test05303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05303");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("-1\001100\0011\001-1\001-1\0010", "\\U0034", "0.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1\001100\0011\001-1\001-1\0010" + "'", str3, "-1\001100\0011\001-1\001-1\0010");
    }

    @Test
    public void test05304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05304");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("A\n \n#\n4\nA\n#", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A\n \n#\n4\nA\n#" + "'", str2, "A\n \n#\n4\nA\n#");
    }

    @Test
    public void test05305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05305");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("                                       \001\ufffd\ufffd\000\\u003");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                       \001\ufffd\ufffd\000\\u003" + "'", str1, "                                       \001\ufffd\ufffd\000\\u003");
    }

    @Test
    public void test05306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05306");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("65533100165533655330");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533100165533655330" + "'", str1, "65533100165533655330");
    }

    @Test
    public void test05307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05307");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-52-110101101-1i6                                                   \r                                                    -140404104-16i", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (int) (short) 1);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "-52-110101101-1i6                                                   \r                                                    -140404104-16i" });
    }

    @Test
    public void test05308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05308");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("fHI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.f", (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "fHI HI HI " + "'", str2, "fHI HI HI ");
    }

    @Test
    public void test05309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05309");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue('3');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 3 + "'", int1 == 3);
    }

    @Test
    public void test05310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05310");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('I');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05311");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("-52", "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-59) + "'", int3 == (-59));
    }

    @Test
    public void test05312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05312");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("0000000000000000000000000000000000000000000000000000000000000000000000000000000", "AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str2, "0000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test05313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05313");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '\000');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '4');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, '6');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str3, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449" + "'", str5, "5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649" + "'", str7, "5765565264964865265264964865365265165165265765564564965264865264865264964865264564963263263263263263263263263263263263263263263263263263263263263269261176486486486100632632632632632632632632632632632632632632632632632632632632632645649652648652648652649648652645649645649652648652648652649648652645649");
    }

    @Test
    public void test05314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05314");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("0001");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '0' + "'", char1 == '0');
    }

    @Test
    public void test05315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05315");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '5');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "5" + "'", str1, "5");
    }

    @Test
    public void test05316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05316");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1", '\\');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, '#');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "1" + "'", str4, "1");
    }

    @Test
    public void test05317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05317");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("100\0011\0011", (int) '!');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                          100\0011\0011" + "'", str2, "                          100\0011\0011");
    }

    @Test
    public void test05318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05318");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", "\\u0000                                                   u0034                                                    ", 204);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test05319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05319");
        char[] charArray4 = new char[] {};
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray4);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1f100f1f-1f-1f0", charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "\rHI\\u0000         a0 0#040a0#\rHI\\u0000          ", charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] {});
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test05320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05320");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "HI! hi! HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05321");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "10h0h-1h0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '-');
        int int6 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\r\r                                                   U0034                                                    ", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str5, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test05322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05322");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (java.lang.CharSequence) "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05323");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\001-10010-1\00110\001-", "A\000 \000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05324");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("                                 D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str1, "D000U\\                                 IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test05325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05325");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "10a0a-1a099", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-", 48);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05326");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05327");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!4HI!\000\000\000\000HI!HI!\000H4HI!\rHI!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05328");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("41004", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "41004" + "'", str2, "41004");
    }

    @Test
    public void test05329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05329");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "                                        A\000 \000#\0004\000A\000#                                         ", (java.lang.CharSequence) "\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\nahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!\nAAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!\n");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05330");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(92);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05331");
        java.lang.CharSequence[] charSequenceArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllEmpty(charSequenceArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05332");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u" + "'", str1, "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u");
    }

    @Test
    public void test05333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05333");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\\u0000", (java.lang.CharSequence) "                                                   u0034                                                    ", (java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "65533\r \000#\n\r \000#\n\r65533\r65533\r", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               " });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\\u0000                                                   u0034                                                    " + "'", str6, "\\u0000                                                   u0034                                                    ");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test05334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05334");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003", (java.lang.CharSequence) "                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05335");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\r', 'A');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-52) + "'", int2 == (-52));
    }

    @Test
    public void test05336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05336");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("                                 \\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D                                 ", (int) 'f', 4);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "    " + "'", str3, "    ");
    }

    @Test
    public void test05337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05337");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad(" 105033097  9701040 ", 31);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 105033097  9701040            " + "'", str2, " 105033097  9701040            ");
    }

    @Test
    public void test05338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05338");
        int int3 = org.apache.commons.lang3.StringUtils.compare("HI4!!!!!!!!!!", "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 23 + "'", int3 == 23);
    }

    @Test
    public void test05339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05339");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ", (int) ' ', '0');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    " + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.S023002300230023002300234    #a\000 \000#\0004\000a\000023002300230023002300234    ");
    }

    @Test
    public void test05340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05340");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "65533446553365533", (java.lang.CharSequence) "class [Ljava.lang.String;class [Fclass [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05341");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05342");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str1, "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test05343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05343");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 205??aclassAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;classAAAAAAAAAA[Ljava.lang.String;a??                                                                                                                                                                                                             ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05344");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533" + "'", str1, "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
    }

    @Test
    public void test05345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05345");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "-190909109-1", (java.lang.CharSequence) "hI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4hi!4hi!\000\000\000\000HI!HI!\000h4HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.0d + "'", double2 == 0.0d);
    }

    @Test
    public void test05346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05346");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0", "aH H#H4HaH#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0" + "'", str2, "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ufffd-1.0\\10.0\\0.0-1.0\\10.10-1.0\\10.0\\0.0-1.0\\10.0");
    }

    @Test
    public void test05347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05347");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII32.041.04100.0", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (-9));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05348");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray8);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray8, '\r');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray8);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\r-1\001100\0011\001-1\001-1\0010\r", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str13, "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test05349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05349");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "#", (java.lang.CharSequence) "-1\r100\r1\r-1\r-1\r0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05350");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n", "10", "                                                                                         AA A#A4AAA#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n" + "'", str3, "\naHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a\n");
    }

    @Test
    public void test05351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05351");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("141004100410                                                   u0034                                                    141004100410", "          ", "1!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410" + "'", str3, "1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410");
    }

    @Test
    public void test05352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05352");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test05353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05353");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05354");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "HI4!!!!!!!!!!", (-47));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05355");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("\\u002332.0\r1.0\r100.0     ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u002332.0\r1.0\r100.0" + "'", str1, "\\u002332.0\r1.0\r100.0");
    }

    @Test
    public void test05356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05356");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, '4');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'H', 42, 0);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray0, 'h');
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test05357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05357");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0", " \n\000\n#\n\n");
        org.junit.Assert.assertNotNull(strArray2);
    }

    @Test
    public void test05358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05358");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1!100!100!10", (java.lang.CharSequence) "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test05359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05359");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [C\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [I\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014class [Ljava.lang.String;");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'c' + "'", char1 == 'c');
    }

    @Test
    public void test05360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05360");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-190909109-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05361");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("1.0072.000.00-13.00101.0", (int) '\000', 302);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0072.000.00-13.00101.0" + "'", str3, "1.0072.000.00-13.00101.0");
    }

    @Test
    public void test05362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05362");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("141004100410", 32, "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "141004100410--------------------" + "'", str3, "141004100410--------------------");
    }

    @Test
    public void test05363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05363");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "hi!HI!", (java.lang.CharSequence) "9711041105133197", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05364");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\0000 \\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034" + "'", str2, "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034");
    }

    @Test
    public void test05365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05365");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u002");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi" + "'", str2, "Ah4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi");
    }

    @Test
    public void test05366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05366");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-55));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05367");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;\rclass [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Fclass [Ljava.lang.String;class [Ljava.lang.String;", "HI!#hi!####HI!", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-5) + "'", int3 == (-5));
    }

    @Test
    public void test05368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05368");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\\u000d", 'H');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test05369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05369");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("!IH!IH!IH!", "-1.0910.090.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!" + "'", str2, "!IH!IH!IH!");
    }

    @Test
    public void test05370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05370");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "f66666666666666666666661.0 72.0 0.0 -13.0 101.066666666666666666666666f", (java.lang.CharSequence) "-1\n100\n1\n-1\n-1\n0");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test05371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05371");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("", 266, 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05372");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("", "HI\\u0000                                                   u0034                                                    hi\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05373");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "HI");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05374");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("65533a100a1a65533a65533a0", '\r');
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "65533a100a1a65533a65533a0" });
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "65533a100a1a65533a65533a0" });
    }

    @Test
    public void test05375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05375");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("                                                   \r                                                    ", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (int) '#');
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "                                                   \r                                                    " });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test05376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05376");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049" + "'", str1, "57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049");
    }

    @Test
    public void test05377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05377");
        boolean[] booleanArray3 = new boolean[] { false, false, false };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\001');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(booleanArray3, '\r', 18, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 52");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { false, false, false });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "false\001false\001false" + "'", str5, "false\001false\001false");
    }

    @Test
    public void test05378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05378");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\001", "D000U\\ 4300u\\\000\ufffd\ufffd\001 D000U\\", "97 104 105 33 97", (-71));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\001" + "'", str4, "\001");
    }

    @Test
    public void test05379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05379");
        int int3 = org.apache.commons.lang3.StringUtils.compare("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a10a-1-1a0a0a4hi!4", true);
// flaky "6) test05379(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + int3 + "' != '" + 72 + "'", int3 == 72);
    }

    @Test
    public void test05380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05380");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '6');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'i', (int) (byte) -1, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-1.0h10.0h0.0" + "'", str7, "-1.0h10.0h0.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1.0610.060.0" + "'", str9, "-1.0610.060.0");
    }

    @Test
    public void test05381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05381");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533", 21, 'i');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533" + "'", str3, "65533aaaaaaaaaaaa\\u005caaaaaaaaaaaaaaaaaaaaaaaa\\u005caaaaaaaaaaaa6553365533");
    }

    @Test
    public void test05382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05382");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str1, "-140404104-1                     \\u000d                     -140404104-1");
    }

    @Test
    public void test05383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05383");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", (java.lang.CharSequence) "HIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 63);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05384");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\\u0030", " \n\000\n#\n\n100");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0030" + "'", str2, "\\u0030");
    }

    @Test
    public void test05385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05385");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\n', 3, (-44));
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001', 91, 579);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 579");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test05386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05386");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "\001HI!\001", "\\u0023\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH! 105033097  9701040 IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\001\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014\001HI\\u0034", (-62));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str4, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\\U0023\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test05387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05387");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("\\U0068", '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0068" + "'", str2, "\\U0068");
    }

    @Test
    public void test05388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05388");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("a#4a#", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a#4a#" + "'", str2, "a#4a#");
    }

    @Test
    public void test05389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05389");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05390");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\\", "U", "000", "D", "                                 ", "\001", "\ufffd\ufffd", "\000", "\\", "u", "0034", "                                 ", "\\", "U", "000", "D" });
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test05391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05391");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031", "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", 30);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u0031");
    }

    @Test
    public void test05392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05392");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("!hi4300u\\hi!", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", "-1a100a1a-1a-1a0");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test05393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05393");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("48a48a51a52a65533a100a1a65533a65533a0a92a117");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "48a48a51a52a65533a100a1a65533a65533a0a92a117" + "'", str1, "48a48a51a52a65533a100a1a65533a65533a0a92a117");
    }

    @Test
    public void test05394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05394");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("HI!\rhi!\r\r\r\rHI!", (-578), "1.0072.000.00-13.00101.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str3, "HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test05395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05395");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("\001ahi0000a\001", "hi");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001ahi0000a\001" + "'", str2, "\001ahi0000a\001");
    }

    @Test
    public void test05396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05396");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n                     \\u000d                     ", (int) 'i');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05397");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "HI!\\u0000                                                   u0034                                                    hi!\\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    \\u0000                                                   u0034                                                    HI!", 'H');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test05398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05398");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "6                                                   \r                                                    -140404104-16", 92);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05399");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("                                 \\U000D                                 ", "6                                                   \r                                                    -140404104-16", "\\u0068");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test05400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05400");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n          ");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] {});
    }

    @Test
    public void test05401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05401");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0", "HI HI HI 32.0#1.0#100.0 HI HI HI 32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
    }

    @Test
    public void test05402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05402");
        int int2 = org.apache.commons.lang3.StringUtils.compare("10 0 -1 0", "32 32 32 32 32 32 32 32 32 32 32 32 32 1 48 48 51 52 1 32 32 32 32 32 32 32 32 32 32 32 32 32 32");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-2) + "'", int2 == (-2));
    }

    @Test
    public void test05403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05403");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('H', (int) '!');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH" + "'", str2, "HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
    }

    @Test
    public void test05404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05404");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase(" \n\000\n#\n");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " \n\000\n#\n" + "'", str1, " \n\000\n#\n");
    }

    @Test
    public void test05405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05405");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\000', 50);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 50 + "'", int2 == 50);
    }

    @Test
    public void test05406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05406");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (-45), 'I');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str3, "\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test05407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05407");
        char[] charArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray0, 'i', 23, 64);
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test05408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05408");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("68.0I-28.0I111.0I10.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "68.0I-28.0I111.0I10.0" + "'", str1, "68.0I-28.0I111.0I10.0");
    }

    @Test
    public void test05409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05409");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00", "-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00" + "'", str2, "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00");
    }

    @Test
    public void test05410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05410");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('5', (int) '0');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 5 + "'", int2 == 5);
    }

    @Test
    public void test05411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05411");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '9', (int) 'H');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 9 + "'", int2 == 9);
    }

    @Test
    public void test05412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05412");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII          49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55           ", "\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal/unsupported escape sequence near index 1??\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a u0034 HI\\U0034?? ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05413");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000', 87, (-25));
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'I');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\r');
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 31, (-11));
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test05414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05414");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#" + "'", str1, "class [Ljava.lang.String;class [Cclass [Iclass [Ljava.lang.String;class [Ljava.lang.String;ah h#h4hah#");
    }

    @Test
    public void test05415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05415");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("1.0i72.0i0.0i-13.0i101.0", "U002332.0\r1.0\r100.                                                   \r                                                   \\u00236!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH6HI\\u0034", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-68) + "'", int3 == (-68));
    }

    @Test
    public void test05416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05416");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance(charSequence0, (java.lang.CharSequence) "10f0f-1f0");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05417");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = null;
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "HI!\\U000D                                  \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u004                                 \\U000DHI!", 45);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAny(charSequence2, (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("-140404104-1                     \\u000d                     -140404104-1", charSequence1, (java.lang.CharSequence[]) strArray6);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", ".", "-1.", "1", ".", "." });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str8, "-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1." + "'", str9, "-1.");
    }

    @Test
    public void test05418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05418");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "  \r                                                                                                     ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05419");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "105033097  9701040", (java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05420");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "          141004100410           ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05421");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("65533a100a1a65533a65533a0", "h#9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", "\ufffd\ufffd\000\\u00a4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533a100a1a65533a65533a0" + "'", str3, "65533a100a1a65533a65533a0");
    }

    @Test
    public void test05422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05422");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterType("\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray13);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '\000');
        boolean boolean19 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = org.apache.commons.lang3.StringUtils.replaceEach("!ah h#h4hah#", strArray2, strArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 16 vs 6");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\", "U", "000", "D", "                                 ", "\001", "\ufffd\ufffd", "\000", "\\", "u", "0034", "                                 ", "\\", "U", "000", "D" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!hi!HI!" + "'", str16, "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "HI!\000hi!\000\000\000\000HI!" + "'", str18, "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test05423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05423");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "100#10#100#0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05424");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "\001IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\001", (java.lang.CharSequence) "49 48 49 48 48 48 48 49 57 55 52 49 48 52 52 49 48 53 52 51 51 52 57 55", 30);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05425");
        java.lang.CharSequence charSequence2 = null;
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray13);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.appendIfMissing("ahi!a", charSequence2, (java.lang.CharSequence[]) strArray13);
        boolean boolean19 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "1010000", (java.lang.CharSequence[]) strArray13);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "I!" + "'", str15, "I!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!" + "'", str16, "HI!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "ahi!a" + "'", str18, "ahi!a");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test05426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05426");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\\u002332.0\r1.0\r100.0     ", (int) (byte) 0, (int) 'h');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05427");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", '\000', '1');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\ufffdd\001\ufffd\ufffd1\\u00341111111111");
    }

    @Test
    public void test05428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05428");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "\r-1\001100\0011\001-1\001-1\0010\r", (java.lang.CharSequence) "\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05429");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("               HI                              HI                              HI 32.0#1.0#100.", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\U0023\000\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", 41, (-9));
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "               HI                              HI                              HI 32.0#1.0#100." });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test05430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05430");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "             u0034                       HI", (java.lang.CharSequence) "\ufffd\ufffd\000\\u0034\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 105033097  9701040 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\", (-39));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05431");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ", (java.lang.CharSequence) "1.0#72.0#0.0#-13.0#101.0", 64);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05432");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "\ufffdD\001\ufffd\ufffd\000\\U0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05433");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05434");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test05435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05435");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "9999999999999AAAAAAAAAAAA\\U005CAAAAAAAAAAAA9999999999999");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test05436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05436");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("a0 0#040a0#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a0 0#040a0#" + "'", str1, "a0 0#040a0#");
    }

    @Test
    public void test05437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05437");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("a#4a#", 3);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a#4a#a#4a#a#4a#" + "'", str2, "a#4a#a#4a#a#4a#");
    }

    @Test
    public void test05438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05438");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05439");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014", 70, 7);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05440");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("1.0#72.0#0.0#-13.0#101.01.0072.000.00-13.00101.0", 579);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test05441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05441");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("\\u004", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u004" + "'", str2, "\\u004");
    }

    @Test
    public void test05442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05442");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("HI!h-1.0\00010.0\0000.0hi!h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0h-1.0\00010.0\0000.0HI!", "\r-1.0\\10.0\\0.0!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\r-1.0\\10.0\\0.0");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("0000000000000000000000000000000000000000000000000000000000000000000000000000000", (java.lang.CharSequence) "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\0003", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "h", "\000", "\000", "hi", "h", "\000", "\000", "h", "\000", "\000", "h", "\000", "\000", "h", "\000", "\000" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str5, "3AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA\000\00030000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test05443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05443");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "-141004100410", (java.lang.CharSequence[]) strArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.joinWith("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.Object[]) strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "010a0a-1a", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "!" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-141004100410" + "'", str7, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "!" + "'", str8, "!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test05444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05444");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-52-110101101-1i6                                                   \r                                                    -140404104-16i", 70);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05445");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020", "\ufffdd\001\ufffd\ufffd\000\\u0034", "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020" + "'", str3, "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ah h#h4hah#\\u0020");
    }

    @Test
    public void test05446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05446");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (java.lang.CharSequence) "IH!IH!IH!!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05447");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens(" ", " ");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray2, "\ufffdd\001\ufffd\ufffd\000\\u0034", 27, (-44));
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test05448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05448");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("57\00055\00052\00049\00048\00052\00052\00049\00048\00053\00052\00051\00051\00052\00057\00055\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00092\000117\00048\00048\00048\000100\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00032\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049\00045\00049\00052\00048\00052\00048\00052\00049\00048\00052\00045\00049", "32.0h1.0h100.0");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 32.0h1.0h100.0");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05449");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("1410041004101!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01 u00341!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.011!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.01  141004100410", "\r-1.0\\10.0\\0.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r-1.0\\10.0\\0.0" + "'", str2, "\r-1.0\\10.0\\0.0");
    }

    @Test
    public void test05450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05450");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!65533100165533655330!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!", "\001\ufffd\ufffd\000\\U003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\ufffd\ufffd\000\\u0034", 280);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!65533100165533655330!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + "'", str3, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!65533100165533655330!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Test
    public void test05451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05451");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!10a0a-1a0", "9!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444444444444444444444444444444444444444444444444449");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10a0a-1a0" + "'", str2, "10a0a-1a0");
    }

    @Test
    public void test05452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05452");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("aHI!hi!HI!\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!hi!hi!\\u0034" + "'", str1, "ahi!hi!hi!\\u0034");
    }

    @Test
    public void test05453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05453");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "\\U0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05454");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U0068", "...4444444...");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05455");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterType("               HI               ");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "97\000104\000105\00033\00097", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "               ", "HI", "               " });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test05456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05456");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("----1.0#72.0#0.0#-13.0#101.0-----", "3ava3");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "----1.0#72.0#0.0#-13.0#101.0-----" + "'", str2, "----1.0#72.0#0.0#-13.0#101.0-----");
    }

    @Test
    public void test05457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05457");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\r');
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join(byteArray6, '5', 85, (-96));
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\r100\r1\r-1\r-1\r0" + "'", str12, "-1\r100\r1\r-1\r-1\r0");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
    }

    @Test
    public void test05458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05458");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("\ufffdd\001\ufffd\ufffd\000-1 100 1 -1 -1 00034", 60, (-578));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05459");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-aa--a");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!", "-", "aa", "--", "a" });
    }

    @Test
    public void test05460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05460");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(byteArray6, '\000');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '5');
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str10, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str12, "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "-15100515-15-150" + "'", str14, "-15100515-15-150");
    }

    @Test
    public void test05461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05461");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("-130303103-1", "\\U000D                                 \001\ufffd\ufffd\\U0034                                 \\U000D", 30);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-130303103-1" + "'", str3, "-130303103-1");
    }

    @Test
    public void test05462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05462");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ", "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000a\000#\0004\000A\000#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         " + "'", str2, "                                                                                                                         AAAAAAAAAAh4hi!4hh4hi!4hh4hi!4hh4hi!4hh4hi!4h-52-110101101-1                                                                                                                         ");
    }

    @Test
    public void test05463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05463");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank(charSequence0, (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!" + "'", charSequence2, "HI!\rhi!\r\r\r\rHI!\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r!300U\\hi!");
    }

    @Test
    public void test05464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05464");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "\n", (java.lang.CharSequence) "\\U005C");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "\n" + "'", charSequence2, "\n");
    }

    @Test
    public void test05465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05465");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "hi!hi!hi!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034hi!hi!hi!", (java.lang.CharSequence) "97-104-105-33-97                                                                                                                                                                                                                                                                                                                            ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test05466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05466");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '4', 111);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test05467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05467");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "                           IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05468");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "!ih");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05469");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByCharacterType("-1\001100\0011\001-1\001-1\0010");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase(charSequence0, (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-", "1", "\001", "100", "\001", "1", "\001", "-", "1", "\001", "-", "1", "\001", "0" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test05470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05470");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "111111111111111111111111111111111D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000U\\D000", (java.lang.CharSequence) "65533-1.0I10.0I0.0--1.0I10.0I0.0100-1.0I10.0I0.0--1.0I10.0I0.01-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.065533-1.0I10.0I0.0--1.0I10.0I0.00", (-13));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05471");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "ahi!aHI!\rhi!\r\r\r\rHI!ahi!a", "----------------------HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test05472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05472");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", '4');
        org.junit.Assert.assertNotNull(strArray2);
// flaky "7) test05472(org.apache.commons.lang3.StringUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII003", "\ufffdd\001\ufffd\ufffd\000\\u003", "\000\000\000\000\000\000\000\000\000\000" });
    }

    @Test
    public void test05473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05473");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("141004100410I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "32 32 32 32 32 32 32 32 32 32 32 32 32 1 48 48 51 52 1 32 32 32 32 32 32 32 32 32 32 32 32 32 32", (-5));
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-1");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "00", "00", "0I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "00HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-100HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-10I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str5, "00HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-100HI9741044105433497-140404104-1\\u000d-140404104-1-140404104-10I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test05474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05474");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("-1.0\n10.0\n0.0", '\n');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.010.00.0" + "'", str2, "-1.010.00.0");
    }

    @Test
    public void test05475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05475");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("65533a100a1a65533a65533a0", 68);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533a100a1a65533a65533a0" + "'", str2, "65533a100a1a65533a65533a0");
    }

    @Test
    public void test05476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05476");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("  \n\000\n#\n\n  ", 4);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n\n    \n\000\n#" + "'", str2, "\n\n    \n\000\n#");
    }

    @Test
    public void test05477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05477");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("                                 \\U000D                                 \001\ufffd\ufffd\\u0034                                 \\U000D                                 ", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "32.041.04100.0");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Illegal Unicode escape sequence near index 104???aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa??HI\\u");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05478");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\U0034IH!I", "                     \\u000d                     ");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("1.0#72.0#0.0#-13.0#101.0", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (java.lang.CharSequence[]) strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\U0034IH!I" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str5, "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\\U0034IH!I" + "'", str6, "\\U0034IH!I");
    }

    @Test
    public void test05479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05479");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '9');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'A', 33, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 35");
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
    public void test05480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05480");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("100\0011\0011", (int) 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100\0011\0011" + "'", str2, "100\0011\0011");
    }

    @Test
    public void test05481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05481");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("-1.0I10.0I0.0", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0I10.0I0.0" + "'", str2, "-1.0I10.0I0.0");
    }

    @Test
    public void test05482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05482");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!" + "'", str1, "!");
    }

    @Test
    public void test05483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05483");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "\\u002332.0\r1.0\r100.0     !IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test05484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05484");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\\u0021");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0021" + "'", str1, "\\u0021");
    }

    @Test
    public void test05485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05485");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "ava");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test05486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05486");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", "-140404104-1", "65533H100H1H65533H655!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str3, "1.0#72.0#0.0#-13.0#101.0\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test05487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05487");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((-44));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05488");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05489");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("ahi!hi!hi!\\u0034", 266, 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test05490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05490");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOf(charSequence0, 70);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test05491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05491");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("-140404104-1                     \\u000d                     -140...", (int) '5');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-140404104-1                     \\u000d           ..." + "'", str2, "-140404104-1                     \\u000d           ...");
    }

    @Test
    public void test05492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05492");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray4 = new char[] {};
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray4);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray4);
        int int8 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1f100f1f-1f-1f0", charArray4);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence0, charArray4);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] {});
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test05493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05493");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("5745545244944845245244944845345245145145245745544544945244845244845244944845244544943243243243243243243243243243243243243243243243243243243243243249241174484484484100432432432432432432432432432432432432432432432432432432432432432445449452448452448452449448452445449445449452448452448452449448452445449");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475" + "'", str1, "9445442548449442548442548442549445449445442548449442548442548442549445442342342342342342342342342342342342342342342342342342342342342340014844844844711429423423423423423423423423423423423423423423423423423423423423423494454425484494425484425484425494454455475425415415425435484494425425484494425455475");
    }

    @Test
    public void test05494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05494");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("\\u002332.0\r1.0\r100.0     ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u002332.0\r1.0\r100.0     " + "'", str1, "\\u002332.0\r1.0\r100.0     ");
    }

    @Test
    public void test05495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05495");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0", "13.0A1.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0" + "'", str2, "hi hi hi 32.0#1.0#100.0 hi hi hi 32.0#1.0#100.0");
    }

    @Test
    public void test05496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05496");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "4979741044105433");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05497");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("HI4!!!!!!!!!!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI4!!!!!!!!!!" + "'", str1, "HI4!!!!!!!!!!");
    }

    @Test
    public void test05498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05498");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!-1\0010\0010\00110\001-\001\ufffd\ufffd\000\\u3\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\001' + "'", char1 == '\001');
    }

    @Test
    public void test05499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05499");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "117I48I48I51I52I65533I100I1I65533I65533I0I92I117I48I48I51I5");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test05500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest10.test05500");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex(38);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }
}
