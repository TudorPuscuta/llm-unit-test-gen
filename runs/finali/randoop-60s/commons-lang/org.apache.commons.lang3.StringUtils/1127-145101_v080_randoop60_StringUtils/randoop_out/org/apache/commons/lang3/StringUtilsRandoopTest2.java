package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest2 {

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
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1001");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) '#', '#');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1002");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray4);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.joinWith("\001HI!\001", (java.lang.Object[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + charSequence5 + "' != '" + "HI" + "'", charSequence5, "HI");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI\001HI!\001" + "'", str6, "HI\001HI!\001");
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1003");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("                     \\u000d                     ", "-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-140404104-1                     \\u000d                     -140404104-1" + "'", str2, "-140404104-1                     \\u000d                     -140404104-1");
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1004");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('\000');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0000" + "'", str1, "\\u0000");
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1005");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "65533-100-1-65533-65533-0");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1006");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("ahi!a", "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!a" + "'", str2, "ahi!a");
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1007");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("aaaaaaaaaa", "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1008");
        float[] floatArray2 = new float[] { '#', (short) 0 };
        float[] floatArray5 = new float[] { '#', (short) 0 };
        float[][] floatArray6 = new float[][] { floatArray2, floatArray5 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray6);
        org.junit.Assert.assertNotNull(floatArray2);
        org.junit.Assert.assertArrayEquals(floatArray2, new float[] { 35.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 35.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray6);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1009");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", "HI\001HI!\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1010");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("               HI               ", 306, (int) '#');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1011");
        char[] charArray2 = new char[] {};
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.valueOf(charArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray2);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray2);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.valueOf(charArray2);
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] {});
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1012");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1013");
        int int2 = org.apache.commons.lang3.CharUtils.compare('4', 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-45) + "'", int2 == (-45));
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1014");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase(charSequence0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1015");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("                                                   \r                                                    ", '\000', '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                   \r                                                    " + "'", str3, "                                                   \r                                                    ");
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1016");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-1a0a0a10a-1", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1017");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str1, "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1018");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("\r\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1019");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1020");
        double[] doubleArray0 = new double[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '-', (-71), 72);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -71");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1021");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1022");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "\\u0034");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '4');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI\\u0034" + "'", str5, "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HI4" + "'", str9, "HI4");
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1023");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase(" \000#\n", "                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-32) + "'", int2 == (-32));
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1024");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('\n', 99);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 99 + "'", int2 == 99);
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1025");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0" });
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1026");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1027");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("\\u0000", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 92, (byte) 117, (byte) 48, (byte) 48, (byte) 48, (byte) 48 });
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1028");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray20 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.stripAll(strArray20);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray11, strArray20);
        java.lang.Class<?> wildcardClass23 = strArray20.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1029");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" + "'", str3, "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1030");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                 D000U\\                                 " + "'", str1, "                                 D000U\\                                 ");
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1031");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D", (java.lang.CharSequence) "\ufffd\ufffd\000\\u0034", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1032");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", 5, "a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1033");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray10);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", (java.lang.CharSequence[]) strArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray10, "32.0I1.0I100.0", (-13), 306);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: -13");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str13, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str14, "\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1034");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1035");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "#", (-59));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str4, "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1036");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("", "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1037");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\0010034\001", (int) '\\', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1038");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'a' + "'", char1 == 'a');
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1039");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "#", "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1040");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str1, "\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1041");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("32.0\r1.0\r100.0", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0\r1.0\r100.0" + "'", str2, "32.0\r1.0\r100.0");
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1042");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '\\');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u005c" + "'", str1, "\\u005c");
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1043");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("32.0I1.0I100.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "32.0I1.0I100.0" + "'", str1, "32.0I1.0I100.0");
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1044");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1045");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1046");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "aI I#I4IaI#", (java.lang.CharSequence) "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1047");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "0034");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" });
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1048");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1049");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1050");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray9);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1051");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", (java.lang.CharSequence) "-1\n1\n0\n10", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1052");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("32.0#1.0#100.0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1053");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1054");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\\!", "\ufffd\ufffd\000\\u0034", "               HI               ");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1055");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1056");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D" + "'", str1, "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1057");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('-');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1058");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("9741044105433497", 100, "-140404104-1                     \\u000d                     -140404104-1");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str3, "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1059");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "9741044105433497", (java.lang.CharSequence) " ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1060");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("!IH!IH!IH!", 30, '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1061");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.Class<?> wildcardClass16 = strArray15.getClass();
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
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1062");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
// flaky "1) test1062(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1063");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str1, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1064");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.Class<?> wildcardClass10 = floatArray3.getClass();
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1065");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertNotNull(strArray1);
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1066");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("                                 D000U\\                                 ", "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                 D000U\\                                 " + "'", str2, "                                 D000U\\                                 ");
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1067");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "-1 100 1 -1 -1 00034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1068");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "ahi!a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1069");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1070");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\\u005c", (-32), '\\');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u005c" + "'", str3, "\\u005c");
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1071");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("0034", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497" + "'", str2, "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1072");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("aa a#a4aaa#", "\000\000\000\000\000\000\000\000\000\000", (int) '\000');
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.joinWith("\\u0023", (java.lang.Object[]) strArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = org.apache.commons.lang3.StringUtils.replaceEach("#", strArray4, strArray9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 2");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "HI\\u0023" + "'", str10, "HI\\u0023");
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1073");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("-1I100I1I-1I-1I0", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1074");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI!", "hi!", "HI!" });
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1075");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("!ih", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1076");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("\r\r");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\r' + "'", char1 == '\r');
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1077");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "9741044105433497", (java.lang.CharSequence) "-140404104-1                     \\u000d                     -140404104-1", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1078");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'H');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a', 60, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 6");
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
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1079");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 30 + "'", int1 == 30);
    }

    @Test
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1080");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "- -", (java.lang.CharSequence) "\000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1081");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("                                                                                         aa a#a4aaa#", 100, '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                                                         aa a#a4aaa#" + "'", str3, "                                                                                         aa a#a4aaa#");
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1082");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1083");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("I!", '\r');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "I!" });
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1084");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("-1\n1\n0\n10", 33);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\n1\n0\n10" + "'", str2, "-1\n1\n0\n10");
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1085");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1086");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace(charSequence0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1087");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("ahi!aahi!aahi!aahi!aah...", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 313??IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIu0034?d????\\u0034??????????HI\\u0034u0034?d????\\u0034??????????va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII??                                                                                                                                                                                                                                                                                                                         ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1088");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\001\001\001\001\001\001\001\001\001\001", 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1089");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "\\u0048", "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str3, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1090");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("                     \\u000d                     ");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "                     ", "\\", "u", "000", "d", "                     " });
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1091");
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "h-1.0\00010.0\0000.0", (-12));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Threshold must not be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1092");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "#", (java.lang.CharSequence[]) strArray9);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray9, '\001');
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str13, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!\001hi!\001\001\001\001HI!" + "'", str15, "HI!\001hi!\001\001\001\001HI!");
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1093");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '-', (int) '\\', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1094");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("-------------------------------140404104-1------------------------------", (-13), (int) '-');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1095");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("ahi!aahi!aahi!aahi!aah...");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH..." + "'", str1, "AHI!AAHI!AAHI!AAHI!AAH...");
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1096");
        short[] shortArray0 = new short[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '\001');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray0, ' ', 99, (int) '\\');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 92");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1097");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('\r');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1098");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1099");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", "-1\000100\0001\000-1\000-1\0000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a" + "'", str2, "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1100");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "10h0h-1h0", '\r');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1101");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" + "'", str2, "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1102");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("#HI!-141...#", "-1.0a10.0a0.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#HI!-141...#" + "'", str2, "#HI!-141...#");
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1103");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1104");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        int int9 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray8);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("", strArray6, strArray8);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray8);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("                                                   u0034                       HI               ", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.CharSequence[]) strArray8);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "I!" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               " + "'", str12, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1105");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "HI", '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1106");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "32.0#1.0#100.0", "\\u0020");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1107");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "\000", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1108");
        java.lang.CharSequence[] charSequenceArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNoneEmpty(charSequenceArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1109");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aa a#a4aaa#", "          ", (int) (byte) 1);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1110");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1111");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1112");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("1.0a72.0a0.0a-13.0a101.0", "97!104!105!33!97", (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "1.0a72.0a0.0a-13.0a101.0" + "'", str3, "1.0a72.0a0.0a-13.0a101.0");
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1113");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray4, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray4, '!');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.toString(byteArray4, "HI\\u0023");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: HI\\u0023");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1!100!100!10" + "'", str8, "-1!100!100!10");
    }

    @Test
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1114");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1115");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\\u000d");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u000d" + "'", str1, "\\u000d");
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1116");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("", '\001');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\001' + "'", char2 == '\001');
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1117");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1118");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\001\ufffd\ufffd\000\\u003", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u003" + "'", str2, "\001\ufffd\ufffd\000\\u003");
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1119");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "100 1 1", (java.lang.CharSequence) "               HI                              HI                              HI 32.0#1.0#100.0", (int) '\n');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1120");
        long[] longArray5 = new long[] { '\n', (-1), '4', '\001', 32 };
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(longArray5, 'h', (int) '\n', (int) '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(longArray5, '0');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L, (-1L), 52L, 1L, 32L });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "100-105201032" + "'", str11, "100-105201032");
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1121");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex((int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1122");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("             \0010034\001              ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0034" + "'", str1, "0034");
    }

    @Test
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1123");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "-140404104-1", (java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1124");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("               HI                              HI                              HI 32.0#1.0#100.0", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1125");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray7);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray7);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.joinWith("                                 \\U000D                                 ", (java.lang.Object[]) strArray7);
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!" + "'", str12, "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!");
    }

    @Test
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1126");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'H');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1127");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("HI!\rhi!\r\r\r\rHI!", "             \0010034\001              ", "                                 \\U000D                                 ", (int) 'H');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str4, "HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1128");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('h', (int) '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h" + "'", str2, "h");
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1129");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'a');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '-');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, '4', (int) '\001', 306);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 306");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533a100a1a65533a65533a0" + "'", str3, "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533-100-1-65533-65533-0" + "'", str5, "65533-100-1-65533-65533-0");
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1130");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('\000');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1131");
        char[] charArray6 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray6);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.valueOf(charArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "101000019741044105433497", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " \000#\n" + "'", str8, " \000#\n");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1132");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("!ih\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "I!HI4300U\\hi!" + "'", str1, "I!HI4300U\\hi!");
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1133");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "#HI!-141...#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1134");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("65533a100a1a65533a65533a0", '\r');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissing("65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "\\u0034", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "65533a100a1a65533a65533a0" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533\r100\r1\r65533\r65533\r0\\u0034" + "'", str5, "65533\r100\r1\r65533\r65533\r0\\u0034");
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1135");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        boolean boolean13 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray12);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray12);
        boolean boolean16 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray12);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "0034", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "I!" + "'", str14, "I!");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HI!hi!HI!" + "'", str15, "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1136");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1137");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1138");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1139");
        char[] charArray13 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray13);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray13);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray13);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray13);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray13);
        int int20 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!-141...", charArray13);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 5 + "'", int20 == 5);
    }

    @Test
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1140");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('\r');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1141");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference(charSequence0, (java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1142");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '3');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '3' + "'", char1 == '3');
    }

    @Test
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1143");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1144");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-1a0a0a10a-1");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1145");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("\\\ufffdd\001\ufffd\ufffd\000\\u0034", "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1146");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) " \000#\n", (java.lang.CharSequence) "\\u000d");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1147");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1148");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "\\!", (java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "\\!" + "'", charSequence2, "\\!");
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1149");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("HI!\nhi!\n\n\n\nHI!", (-72), '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!\nhi!\n\n\n\nHI!" + "'", str3, "HI!\nhi!\n\n\n\nHI!");
    }

    @Test
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1150");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray7, '\r');
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean16 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray15);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray15);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.replaceEach(" \000#\n", strArray7, strArray15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 6 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str11, "HI!\rhi!\r\r\r\rHI!");
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1151");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", '3');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003" + "'", str2, "3aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\0003");
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1152");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1153");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("HI", "a #4a#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#HIa #4a#" + "'", str2, "a #4a#HIa #4a#");
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1154");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1155");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", "10 0 -1 0");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 10 0 -1 0");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1156");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1157");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('\\');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1158");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", "!IH!IH!IH!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1159");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, '\\', 0, (int) (short) 1);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str5, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1160");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "a#4a#");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1161");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertNotNull(intArray1);
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1162");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "hi!\000\000\000\000HI!", (java.lang.CharSequence) "                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1163");
        char[] charArray5 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(charArray5, '\n');
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " \n\000\n#\n\n" + "'", str8, " \n\000\n#\n\n");
    }

    @Test
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1164");
        char[] charArray2 = new char[] { ' ' };
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(charArray2, 'a');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.valueOf(charArray2);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ih", charArray2);
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + " " + "'", str4, " ");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + " " + "'", str5, " ");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1165");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!hi!HI!" + "'", str1, "HI!hi!HI!");
    }

    @Test
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1166");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("!ih\\U0034IH!I");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.joinWith("a", (java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "!ih\\U0034IH!I" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ih\\U0034IH!I" + "'", str3, "!ih\\U0034IH!I");
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1167");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               " });
    }

    @Test
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1168");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance(charSequence0, (java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003", (-40));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1169");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("\001\n\ufffd\n\ufffd\001", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) (short) -1, 96);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str4, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1170");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('0');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1171");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "HI\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1172");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '3', 72, (int) '\\');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 92");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
    }

    @Test
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1173");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", "\\!", (int) '0');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "HI", "" });
    }

    @Test
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1174");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("655", "AHI!AAHI!AAHI!AAHI!AAH...");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "655" + "'", str2, "655");
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1175");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("AHI!AAHI!AAHI!AAHI!AAH...", (int) '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH..." + "'", str2, "AHI!AAHI!AAHI!AAHI!AAH...");
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1176");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1177");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String[] strArray15 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray10);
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
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1178");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "\\u0034");
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAnyBlank((java.lang.CharSequence[]) strArray3);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray3);
        boolean boolean8 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI\\u0034" + "'", str5, "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1179");
        char[] charArray3 = new char[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.valueOf(charArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray3);
        int int6 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "I!", charArray3);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!", charArray3);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1180");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("", 60, (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1181");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", 60);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1182");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("a#4a#", 'a');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "", "#4", "#" });
    }

    @Test
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1183");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "-140404104-1", (java.lang.CharSequence) "-1.0\00010.0\0000.0-1.97410441054334970034-1.0\00010.0\0000.0-1.9741044105433497", (int) 'h');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1184");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd(" \n\000\n#\n\n", "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " \n\000\n#\n\n" + "'", str2, " \n\000\n#\n\n");
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1185");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.truncate("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", (int) '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str2, "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1186");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '\001');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001" + "'", str1, "\001");
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1187");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("aa a#a4aaa#", "HI\\u0023");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aa a#a4aaa#" + "'", str2, "aa a#a4aaa#");
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1188");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("-1I100I1I-1I-1I0", "\\u002332.0\r1.0\r100.0", "IH!IH!IH!!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1I100I1I-1I-1I0" + "'", str3, "-1I100I1I-1I-1I0");
    }

    @Test
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1189");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1190");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "HI!\000hi!\000\000\000\000HI!", (java.lang.CharSequence) "h-1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1191");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("HI!");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'H' + "'", char1 == 'H');
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1192");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str3, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1193");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("-1!100!100!10", '4');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "-1!100!100!10" });
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1194");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("-1.0a10.0a0.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0a10.0a0.0" + "'", str1, "-1.0a10.0a0.0");
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1195");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, '#', 0, (-69));
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1196");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1197");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWithIgnoreCase((java.lang.CharSequence) "-1.0a10.0a0.0", (java.lang.CharSequence) "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1198");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\\u0023", (int) '\001', (-72));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1199");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 10, (int) '\r');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aaaaaaaaaaaaa" + "'", str3, "aaaaaaaaaaaaa");
    }

    @Test
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1200");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'h', 72);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 72 + "'", int2 == 72);
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1201");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("I!", "");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "10 0 -1 0", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1202");
        short[] shortArray4 = new short[] { (byte) -1, (byte) 1, (short) 0, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\n');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '3', (-52), (-13));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -52");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) -1, (short) 1, (short) 0, (short) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-1\n1\n0\n10" + "'", str6, "-1\n1\n0\n10");
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1203");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('\001');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0001" + "'", str1, "\\u0001");
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1204");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "-1.0a10.0a0.0", (java.lang.CharSequence) "!ih\\U0034IH!I");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1205");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\000', (int) (short) -1, 11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1206");
        java.lang.String[] strArray12 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray14 = org.apache.commons.lang3.StringUtils.stripAll(strArray12, "");
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray12);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.prependIfMissing("          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray12);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.appendIfMissing("I!", (java.lang.CharSequence) "32.0#1.0#100.0", (java.lang.CharSequence[]) strArray12);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str15, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str16, "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "I!" + "'", str17, "I!");
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1207");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\0010034\001", (int) '0');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "034\001" + "'", str2, "034\001");
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1208");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("\\U003", "hi!\000\000\000\000HI!", "HI4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U003" + "'", str3, "\\U003");
    }

    @Test
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1209");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray10);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray10);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "I!" + "'", str12, "I!");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!" + "'", str13, "HI!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!" + "'", str16, "HI!");
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1210");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase(" \000#\n");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { " ", "\000", "#", "\n" });
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1211");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray4, "HI!hi!HI!");
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.appendIfMissing("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str7, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1212");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\ufffdd\001\ufffd\ufffd\000", '0', '\\');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1213");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("65533\r100\r1\r65533\r65533\r0", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII" + "'", str2, "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII65533\r100\r1\r65533\r65533\r0IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1214");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "HI", (-71));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" });
    }

    @Test
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1215");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1216");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1217");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", '#');
// flaky "2) test1217(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#");
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1218");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!", (-72), 99);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: offset cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1219");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aaaaaaaaaaaaa", (int) (byte) 1, (int) '\001');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1220");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#" + "'", str2, "\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\U0023\\UA\000 \000#\0004\000A\000#");
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1221");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) ' ');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0020" + "'", str1, "\\u0020");
    }

    @Test
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1222");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1223");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r" + "'", str2, "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1224");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class" + "'", str2, "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1225");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("-1.0\00010.0\0000.0", "-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0\00010.0\0000.0" + "'", str2, "-1.0\00010.0\0000.0");
    }

    @Test
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1226");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1227");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("a #4a#", '\n');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#" + "'", str2, "a #4a#");
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1228");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray14 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.stripAll(strArray14, "");
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray14);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\ufffdd\001\ufffd\ufffd\000", strArray5, strArray14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 1 vs 6");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1229");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1230");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("32.0#1.0#100.0", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 306);
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, '4');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "32.0#1.0#100.0" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "32.0#1.0#100.0" + "'", str5, "32.0#1.0#100.0");
    }

    @Test
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1231");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u002332.0\r1.0\r100.0", "HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u002332.0\r1.0\r100.0" });
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1232");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '0', 'H');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '0' + "'", char2 == '0');
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1233");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray11);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\000');
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) " \000#\n", (java.lang.CharSequence[]) strArray11);
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!hi!HI!" + "'", str14, "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HI!\000hi!\000\000\000\000HI!" + "'", str16, "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1234");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("a\000 \000#\0004\000a\000#", (int) (short) 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#a\000 \000#\0004\000a\000" + "'", str2, "#a\000 \000#\0004\000a\000");
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1235");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ", (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               " + "'", str6, "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
    }

    @Test
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1236");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", "aa a#a4aaa#", (int) (short) -1);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "100 1 1", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\000", "\000\000HI\\u" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1237");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1238");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("10h0h-1h0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "10h0h-1h0" + "'", str1, "10h0h-1h0");
    }

    @Test
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1239");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue('4', 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1240");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("hi!", "", (int) '4');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.isAllEmpty((java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1241");
        char[] charArray13 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean14 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray13);
        int int15 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.valueOf(charArray13);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray13);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray13);
        int int19 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray13);
        boolean boolean20 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-1\000100\0001\000-1\000-1\0000", charArray13);
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "a #4a#" + "'", str16, "a #4a#");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1242");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "aclass", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;class", "[Ljava.lang.String;a" });
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1243");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("          ", "");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "          " });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          " + "'", str3, "          ");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1244");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", "65533\r100\r1\r65533\r65533\r0\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str2, "32.0I1.0I100.0\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1245");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', (int) (byte) 100, (int) (byte) 1);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, '!', 30, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 100");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1246");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = org.apache.commons.lang3.StringUtils.join(floatArray3, ' ', (int) (byte) 0, (int) '\\');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 92");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0a10.0a0.0" + "'", str11, "-1.0a10.0a0.0");
    }

    @Test
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1247");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray3);
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.stripAll(strArray3, "                     \\u000d                     ");
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str4, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!" });
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1248");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("9701040105033097", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " 9701040105033097 " + "'", str2, " 9701040105033097 ");
    }

    @Test
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1249");
        java.lang.String[] strArray6 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "");
        java.lang.Class<?> wildcardClass9 = strArray8.getClass();
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray11);
        java.lang.Class<?> wildcardClass13 = strArray11.getClass();
        java.lang.String[] strArray20 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.stripAll(strArray20, "");
        java.lang.Class<?> wildcardClass23 = strArray22.getClass();
        java.lang.String[] strArray31 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray33 = org.apache.commons.lang3.StringUtils.stripAll(strArray31, "");
        boolean boolean34 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray31);
        java.lang.Class<?> wildcardClass35 = strArray31.getClass();
        java.lang.String[] strArray43 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray45 = org.apache.commons.lang3.StringUtils.stripAll(strArray43, "");
        boolean boolean46 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray43);
        java.lang.Class<?> wildcardClass47 = strArray43.getClass();
        java.lang.String[] strArray49 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str50 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray49);
        java.lang.Class<?> wildcardClass51 = strArray49.getClass();
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray52 = new java.lang.reflect.GenericDeclaration[] { wildcardClass9, wildcardClass13, wildcardClass23, wildcardClass35, wildcardClass47, wildcardClass51 };
        java.lang.String str53 = org.apache.commons.lang3.StringUtils.join(genericDeclarationArray52);
        java.lang.String str54 = org.apache.commons.lang3.StringUtils.join(genericDeclarationArray52);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(wildcardClass23);
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(wildcardClass35);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(wildcardClass47);
        org.junit.Assert.assertNotNull(strArray49);
        org.junit.Assert.assertArrayEquals(strArray49, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertNotNull(wildcardClass51);
        org.junit.Assert.assertNotNull(genericDeclarationArray52);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str53, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str54, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1250");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "!IH!IH!IH!", 27, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1251");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class", 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class" + "'", str2, "[LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII [Ljava.lang.String;class IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class");
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1252");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", 2);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1253");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "ahi!a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1254");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1255");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h');
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1.0h10.0h0.0" + "'", str11, "-1.0h10.0h0.0");
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1256");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("\\u0001");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "\\u0001" });
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1257");
        double[] doubleArray0 = new double[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a', 1, (int) (short) 0);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\n');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '\001', 31, 104);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 104");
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
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1258");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("034\001", "-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------" + "'", str2, "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------");
    }

    @Test
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1259");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("100\0011\0011");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "100\0011\0011" + "'", str1, "100\0011\0011");
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1260");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "               HI                              HI                              HI 32.0#1.0#100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1261");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D" + "'", str1, "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1262");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("\\U000D", (-1));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1263");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("a #4a#HIa #4a#", "                                 \\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D                                 ", (int) '-');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 155");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1264");
        int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '3');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 3 + "'", int1 == 3);
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1265");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!", (java.lang.CharSequence) "-1\0010\0010\00110\001-1", (int) '!');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1266");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("HI!hi!HI!", (int) 'H');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!                                                               " + "'", str2, "HI!hi!HI!                                                               ");
    }

    @Test
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1267");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "100 1 1", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1268");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray9);
        boolean boolean11 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "IH!IH!IH!!", (java.lang.CharSequence[]) strArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray9, "-141004100410");
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!" + "'", str13, "HI!-141004100410hi!-141004100410-141004100410-141004100410-141004100410HI!");
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1269");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("HI!", "", (int) 'H');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str6, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1270");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\\!", "101000019741044105433497");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\!" + "'", str2, "\\!");
    }

    @Test
    public void test1271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1271");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "\001HI!\001", (java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1272");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 69, 72);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1273");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#" + "'", str2, "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#");
    }

    @Test
    public void test1274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1274");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "#a\000 \000#\0004\000a\000", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1275");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.split("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", "\001", 0);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" });
    }

    @Test
    public void test1276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1276");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("HI\\u0034", "!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihHI\\u0034!ih" + "'", str2, "!ihHI\\u0034!ih");
    }

    @Test
    public void test1277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1277");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("HI!-141004100410HI!", '\r');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141004100410HI!" + "'", str2, "HI!-141004100410HI!");
    }

    @Test
    public void test1278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1278");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '0');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0030" + "'", str1, "\\u0030");
    }

    @Test
    public void test1279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1279");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1280");
        byte[] byteArray6 = new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray6, ' ');
        java.nio.charset.Charset charset11 = null;
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.toString(byteArray6, "\\u0000");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: \\u0000");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) -1, (byte) 100, (byte) 1, (byte) -1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str8, "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "-1 100 1 -1 -1 0" + "'", str10, "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str12, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test1281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1281");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeIgnoreCase("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!", "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
    }

    @Test
    public void test1282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1282");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("\001");
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test1283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1283");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("HI\\u0034", "\\u0034", "HI!hi!HI!");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test1284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1284");
        java.lang.String[] strArray8 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray10 = org.apache.commons.lang3.StringUtils.stripAll(strArray8, "");
        boolean boolean11 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray10);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray10);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray10);
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray10);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray10);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
        int int17 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray10);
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
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test1285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1285");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "-1.0\00010.0\0000.0-1.9741044105433497", charSequence1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1286");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\000", (java.lang.CharSequence) "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1287");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('H');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1288");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("I!", "HI", (int) (short) 10);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray3);
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.stripAll(strArray3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "I!" + "'", str4, "I!");
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "I!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "I!" + "'", str6, "I!");
    }

    @Test
    public void test1289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1289");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (-52), '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1290");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("034\001", "10h0h-1h0", "#a\000 \000#\0004\000a\000");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "034\001" + "'", str3, "034\001");
    }

    @Test
    public void test1291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1291");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("\\u0034", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0034" + "'", str2, "\\u0034");
    }

    @Test
    public void test1292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1292");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("                     \\u000d                     ", "\\u002332.0\r1.0\r100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                     \\u000d                     " + "'", str2, "                     \\u000d                     ");
    }

    @Test
    public void test1293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1293");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "HI!                                 \\U000D                                 hi!                                 \\U000D                                                                  \\U000D                                                                  \\U000D                                                                  \\U000D                                 HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1294");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("0034", "HI\\u0034");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "0034" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0034" + "'", str3, "0034");
    }

    @Test
    public void test1295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1295");
        double[] doubleArray0 = new double[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(doubleArray0, '0');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(doubleArray0, 'a');
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test1296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1296");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1297");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "655");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1298");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('I');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1299");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("HI!hi!HI!                                                               ", "\\U0034IH!I", (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 11");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1300");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" + "'", str3, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
    }

    @Test
    public void test1301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1301");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1302");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("!ihHI\\u0034!ih", (-52));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1303");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\\u002332.0\r1.0\r100.0", 11, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1304");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("100\0011\0011", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "100\0011\0011" + "'", str2, "100\0011\0011");
    }

    @Test
    public void test1305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1305");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a', 'H');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test1306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1306");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1307");
        char[] charArray3 = new char[] {};
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.valueOf(charArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray3);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray3);
        int int7 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", charArray3);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] {});
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test1308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1308");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", 104, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1309");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "-140404104-1                     \\u000d                     -140404104-1", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1310");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "hi!\000\000\000\000HI!", (java.lang.CharSequence) "                                                                                         aa a#a4aaa#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!\000\000\000\000HI!" + "'", charSequence2, "hi!\000\000\000\000HI!");
    }

    @Test
    public void test1311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1311");
        char[] charArray7 = new char[] { ' ', '\000', '#', '\n' };
        boolean boolean8 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "          ", charArray7);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.valueOf(charArray7);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "ahi!aahi!aahi!aahi!aah...", (int) (byte) 100, charArray7);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.valueOf(charArray7);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { ' ', '\000', '#', '\n' });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + " \000#\n" + "'", str9, " \000#\n");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + " \000#\n" + "'", str11, " \000#\n");
    }

    @Test
    public void test1312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1312");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1313");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1314");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\\u000d", (java.lang.CharSequence) "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1315");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\000", '#');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\000" });
    }

    @Test
    public void test1316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1316");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("                                 D000U\\                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "D000U\\" + "'", str1, "D000U\\");
    }

    @Test
    public void test1317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1317");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str1, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test1318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1318");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("\001\001\001\001\001\001\001\001\001\001", "HI!");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("0034", (java.lang.CharSequence) "\001", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "\0010034" + "'", str5, "\0010034");
    }

    @Test
    public void test1319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1319");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray4, '4');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(byteArray4, '-');
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "-1-100-100-10" + "'", str8, "-1-100-100-10");
    }

    @Test
    public void test1320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1320");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "-1.0\00010.0\0000.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1321");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("ahi!a", charset1);
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(byteArray2, '0');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = org.apache.commons.lang3.StringUtils.toString(byteArray2, "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 97, (byte) 104, (byte) 105, (byte) 33, (byte) 97 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "9701040105033097" + "'", str4, "9701040105033097");
    }

    @Test
    public void test1322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1322");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1323");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("", "I!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1324");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "ahi!a", 12);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\\u0068" });
    }

    @Test
    public void test1325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1325");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + ' ' + "'", char1 == ' ');
    }

    @Test
    public void test1326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1326");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("ahi!a", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII", (int) '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ahi!a" + "'", str3, "ahi!a");
    }

    @Test
    public void test1327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1327");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterType("");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] {});
    }

    @Test
    public void test1328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1328");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-------------------------------140404104-1------------------------------" + "'", str1, "-------------------------------140404104-1------------------------------");
    }

    @Test
    public void test1329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1329");
        double[] doubleArray5 = new double[] { 1.0d, 72, 0, (-13), 101 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(doubleArray5, ' ');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(doubleArray5, '#');
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 1.0d, 72.0d, 0.0d, (-13.0d), 101.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "1.0472.040.04-13.04101.0" + "'", str7, "1.0472.040.04-13.04101.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str9, "1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "1.0#72.0#0.0#-13.0#101.0" + "'", str11, "1.0#72.0#0.0#-13.0#101.0");
    }

    @Test
    public void test1330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1330");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava" + "'", str1, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava");
    }

    @Test
    public void test1331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1331");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("101000019741044105433497", (-13));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1332");
        char[] charArray12 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean13 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray12);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray12);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\\U003", (int) (short) 10, charArray12);
        boolean boolean17 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charArray12);
        boolean boolean18 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-141004100410", charArray12);
        java.lang.String str19 = org.apache.commons.lang3.StringUtils.valueOf(charArray12);
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "a #4a#" + "'", str15, "a #4a#");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "a #4a#" + "'", str19, "a #4a#");
    }

    @Test
    public void test1333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1333");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\r", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\r" + "'", str2, "\r");
    }

    @Test
    public void test1334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1334");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "101000019741044105433497");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1335");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty((java.lang.CharSequence) "aI I#I4IaI#", (java.lang.CharSequence) "D000U\\");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aI I#I4IaI#" + "'", charSequence2, "aI I#I4IaI#");
    }

    @Test
    public void test1336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1336");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str1, "9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test1337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1337");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "0034", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1338");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\001\ufffd\ufffd\000\\u0034", "D000U\\");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str2, "\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1339");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, ' ', (int) (byte) 100, (-52));
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(intArray1, 'I');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533I100I1I65533I65533I0" + "'", str7, "65533I100I1I65533I65533I0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "65533H100H1H65533H65533H0" + "'", str9, "65533H100H1H65533H65533H0");
    }

    @Test
    public void test1340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1340");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray3);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, 'I');
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str4, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HI!" + "'", str6, "HI!");
    }

    @Test
    public void test1341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1341");
        org.apache.commons.lang3.CharUtils charUtils0 = new org.apache.commons.lang3.CharUtils();
    }

    @Test
    public void test1342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1342");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "-1\n1\n0\n10", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1343");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1344");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, 'h');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!" + "'", str3, "HI!");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI!" + "'", str5, "HI!");
    }

    @Test
    public void test1345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1345");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (-72), "                                 D000U\\                                 ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!");
    }

    @Test
    public void test1346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1346");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, '3');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "6553331003136553336553330" + "'", str3, "6553331003136553336553330");
    }

    @Test
    public void test1347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1347");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", 72);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1348");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("65533\r100\r1\r65533\r65533\r0", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa444444444444444444HI!-141004100410HI!");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("65533\r100\r1\r65533\r65533\r0", (java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence[]) strArray4);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, '4');
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "65533\r", "\r", "\r65533\r65533\r" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str5, "65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "65533\r4\r4\r65533\r65533\r" + "'", str7, "65533\r4\r4\r65533\r65533\r");
    }

    @Test
    public void test1349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1349");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("6553331003136553336553330", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "6553331003136553336553330" + "'", str2, "6553331003136553336553330");
    }

    @Test
    public void test1350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1350");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("I!HI4300U\\hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "I!HI4300U\\hi!" + "'", str1, "I!HI4300U\\hi!");
    }

    @Test
    public void test1351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1351");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("ah h#h4hah#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ah h#h4hah#" + "'", str1, "ah h#h4hah#");
    }

    @Test
    public void test1352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1352");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                                                         aa a#a4aaa#", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1353");
        boolean[] booleanArray0 = new boolean[] {};
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.join(booleanArray0, '\001');
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(booleanArray0, 'h', (int) '0', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 1");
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
    public void test1354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1354");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!\000hi!\000\000\000\000HI!", 'h');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray3, "h4hi!4h");
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray9);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("          ", strArray3, strArray9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 2 vs 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!\000", "i!\000\000\000\000HI!" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HI!\000h4hi!4hi!\000\000\000\000HI!" + "'", str5, "HI!\000h4hi!4hi!\000\000\000\000HI!");
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str10, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HI!" + "'", str11, "HI!");
    }

    @Test
    public void test1355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1355");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", 'a');
        org.junit.Assert.assertNotNull(strArray2);
    }

    @Test
    public void test1356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1356");
        java.lang.CharSequence charSequence1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", charSequence1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1357");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "HI!\000h4hi!4hi!\000\000\000\000HI!", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1358");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("a#4a#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a#4a#" + "'", str1, "a#4a#");
    }

    @Test
    public void test1359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1359");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("aa a#a4aaa#", "          ", (int) (byte) 1);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray4);
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray4, 'I', 12, (int) '\r');
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test1360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1360");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('\\');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u005c" + "'", str1, "\\u005c");
    }

    @Test
    public void test1361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1361");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("HI!\nhi!\n\n\n\nHI!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!\nhi!\n\n\n\nHI!" + "'", str1, "HI!\nhi!\n\n\n\nHI!");
    }

    @Test
    public void test1362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1362");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1363");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("-1-100-100-10");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1-100-100-10" + "'", str1, "-1-100-100-10");
    }

    @Test
    public void test1364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1364");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("65533a100a1a65533a65533a0", "\\u0048");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "65533a100a1a65533a65533a0" + "'", str2, "65533a100a1a65533a65533a0");
    }

    @Test
    public void test1365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1365");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "HI!\nhi!\n\n\n\nHI!", (java.lang.CharSequence) "1.0472.040.04-13.04101.0", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1366");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1367");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ", 5, "\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          " + "'", str3, "          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          h-1.0\00010.0\0000.0          ");
    }

    @Test
    public void test1368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1368");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\0010034", (java.lang.CharSequence) "\\u0000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test1369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1369");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("\r", "          ");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\r" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test1370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1370");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("-1.0a10.0a0.0", "HI!", "aaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0a10.0a0.0" + "'", str3, "-1.0a10.0a0.0");
    }

    @Test
    public void test1371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1371");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("\000", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000" + "'", str2, "\000");
    }

    @Test
    public void test1372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1372");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1373");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "32.0\r1.0\r100.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1374");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("a\000 \000#\0004\000a\000#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "A\000 \000#\0004\000A\000#" + "'", str1, "A\000 \000#\0004\000A\000#");
    }

    @Test
    public void test1375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1375");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("", (int) '!', '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str3, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test1376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1376");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("-1\000100\0001\000-1\000-1\0000", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1\000100\0001\000-1\000-1\0000" + "'", str2, "-1\000100\0001\000-1\000-1\0000");
    }

    @Test
    public void test1377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1377");
        char[] charArray9 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray9);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", charArray9);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.valueOf(charArray9);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\\U003", charArray9);
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "a #4a#" + "'", str12, "a #4a#");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "a #4a#" + "'", str13, "a #4a#");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "a #4a#" + "'", str14, "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test1378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1378");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!32.0#1.0#100.0", '0');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 5 + "'", int2 == 5);
    }

    @Test
    public void test1379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1379");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("65533\r100\r1\r65533\r65533\r0!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "1.0#72.0#0.0#-13.0#101.0", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 5 + "'", int3 == 5);
    }

    @Test
    public void test1380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1380");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "-140404104-1                     \\u000d                     -140404104-1", 99);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" });
    }

    @Test
    public void test1381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1381");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "HI");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1382");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("ahi!aahi!aahi!aahi!aah...", "a#4a#", "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test1383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1383");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("HI\\u0023", "97!104!105!33!97");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test1384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1384");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "                                                                                         aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1385");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1386");
        java.lang.String[] strArray10 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray12 = org.apache.commons.lang3.StringUtils.stripAll(strArray10, "");
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence[]) strArray10);
        int int14 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence[]) strArray10);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "0", (java.lang.CharSequence[]) strArray10);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str13, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
// flaky "3) test1386(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test1387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1387");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("1.0 72.0 0.0 -13.0 101.0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "1.0 72.0 0.0 -13.0 101.0" + "'", str1, "1.0 72.0 0.0 -13.0 101.0");
    }

    @Test
    public void test1388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1388");
        java.lang.String[] strArray11 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray13 = org.apache.commons.lang3.StringUtils.stripAll(strArray11, "");
        boolean boolean14 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray13);
        java.lang.String str15 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray13);
        java.lang.String str16 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray13);
        java.lang.String str20 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray13, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray22 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray23 = org.apache.commons.lang3.StringUtils.stripAll(strArray22);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray13, strArray22);
        java.lang.String str25 = org.apache.commons.lang3.StringUtils.prependIfMissing("9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1", (java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray22);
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
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1" + "'", str25, "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r9741044105433497-140404104-1                     \\u000d                     -140404104-1-140404104-1");
    }

    @Test
    public void test1389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1389");
        java.nio.charset.Charset charset1 = null;
        byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("", charset1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
    }

    @Test
    public void test1390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1390");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("\\U003");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U003" + "'", str1, "\\U003");
    }

    @Test
    public void test1391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1391");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "034\001", (java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 204 + "'", int2 == 204);
    }

    @Test
    public void test1392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1392");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "-1.0\00010.0\0000.0", (java.lang.CharSequence) "HI\\u0034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1393");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", '3', '\001');
// flaky "4) test1393(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014" + "'", str3, "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014");
    }

    @Test
    public void test1394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1394");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava", "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!IH!IH!IH!", "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava" + "'", str3, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000hi\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.string;class [ljava.lang.string;class [ljava");
    }

    @Test
    public void test1395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1395");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence) "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1396");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'h');
        org.junit.Assert.assertNotNull(intArray1);
// flaky "5) test1396(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertArrayEquals(intArray1, new int[] { 117, 48, 48, 51, 52, 65533, 100, 1, 65533, 65533, 0, 92, 117, 48, 48, 51, 52 });
// flaky "1) test1396(org.apache.commons.lang3.StringUtilsRandoopTest2)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52" + "'", str3, "117h48h48h51h52h65533h100h1h65533h65533h0h92h117h48h48h51h52");
    }

    @Test
    public void test1397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1397");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rightPad("aaaaaaaaaa", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1398");
        short[] shortArray5 = new short[] { (byte) -1, (short) 0, (byte) 0, (byte) 10, (short) -1 };
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(shortArray5, '4');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\001');
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.join(shortArray5, 'a');
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(shortArray5, '\\');
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) 0, (short) 0, (short) 10, (short) -1 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "-140404104-1" + "'", str7, "-140404104-1");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "-1\0010\0010\00110\001-1" + "'", str9, "-1\0010\0010\00110\001-1");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "-1a0a0a10a-1" + "'", str11, "-1a0a0a10a-1");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "-1\\0\\0\\10\\-1" + "'", str13, "-1\\0\\0\\10\\-1");
    }

    @Test
    public void test1399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1399");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsAnyIgnoreCase((java.lang.CharSequence) "a", (java.lang.CharSequence[]) strArray9);
        boolean boolean13 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (java.lang.CharSequence[]) strArray9);
        java.lang.String[] strArray16 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("IH!IH!IH!!", "HI!\rhi!\r\r\r\rHI!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("\001\001\001\001\001\001\001\001\001\001", strArray9, strArray16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Search and Replace array lengths don't match: 6 vs 11");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "", "", "", "", "", "", "", "", "", "", "" });
    }

    @Test
    public void test1400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1400");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.firstNonBlank(strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\000', (int) (short) 1, (int) '4');
        java.lang.String[] strArray20 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.stripAll(strArray20);
        java.lang.String str22 = org.apache.commons.lang3.StringUtils.replaceEach("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", strArray11, strArray20);
        java.lang.String str24 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray20, "HI!-141004100410HI!");
        int int25 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray20);
        java.lang.Class<?> wildcardClass26 = strArray20.getClass();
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
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + (-1) + "'", int25 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass26);
    }

    @Test
    public void test1401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1401");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test1402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1402");
        java.lang.CharSequence charSequence1 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray5);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.firstNonEmpty(strArray5);
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("aI I#I4IaI#", charSequence1, (java.lang.CharSequence[]) strArray5);
        java.lang.String str12 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray5, 'H', (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str6, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI!" + "'", str7, "HI!");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "aI I#I4IaI#" + "'", str8, "aI I#I4IaI#");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test1403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1403");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("-1.0\00010.0\0000.0-1.9741044105433497");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-1.0\00010.0\0000.0-1.9741044105433497" + "'", str1, "-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test1404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1404");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "-1.0h10.0h0.0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1405");
        char[] charArray2 = new char[] {};
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.valueOf(charArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "                                                   \r                                                    ", charArray2);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!", charArray2);
        java.lang.Class<?> wildcardClass6 = charArray2.getClass();
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] {});
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1406");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001", "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [LjavaIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\\u0034IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test1407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1407");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1408");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiControl('3');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1409");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("I!", (-40), 96);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!" + "'", str3, "I!");
    }

    @Test
    public void test1410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1410");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("\0010034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\0010034" + "'", str1, "\0010034");
    }

    @Test
    public void test1411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1411");
        int int2 = org.apache.commons.lang3.CharUtils.compare('\\', '\001');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 91 + "'", int2 == 91);
    }

    @Test
    public void test1412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1412");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\001\ufffd\ufffd\000\\u003\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r", (int) '-', 31);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test1413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1413");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "               HI                              HI                              HI 32.0#1.0#100.0", (java.lang.CharSequence) "                                                                                         aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.88d + "'", double2 == 0.88d);
    }

    @Test
    public void test1414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1414");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "65533\r4\r4\r65533\r65533\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1415");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("1.0a72.0a0.0a-13.0a101.0", '\r');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "1.0a72.0a0.0a-13.0a101.0" });
    }

    @Test
    public void test1416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1416");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001\001!ih!ih!ih!", (java.lang.CharSequence) "65533I100I1I65533I65533I0", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1417");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\u0023\\ua\000 \000#\0004\000a\000#", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1418");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'a');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0061" + "'", str1, "\\u0061");
    }

    @Test
    public void test1419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1419");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("-1-100-100-10", "aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a", "HI!-141004100410HI!");
            org.junit.Assert.fail("Expected exception of type java.util.regex.PatternSyntaxException; message: Unclosed character class near index 151??aclass [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;a??                                                                                                                                                       ^");
        } catch (java.util.regex.PatternSyntaxException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1420");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("-1-100-100-10", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "HI!\000hi!\000\000\000\000HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1-100-100-10" + "'", str3, "-1-100-100-10");
    }

    @Test
    public void test1421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1421");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst("                                                   u0034                       HI               ", "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", "65533I100I1I65533I65533I0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                   u0034                       HI               " + "'", str3, "                                                   u0034                       HI               ");
    }

    @Test
    public void test1422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1422");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains(charSequence0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1423");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("a#4a#", "-1\000100\0001\000-1\000-1\0000", (-44));
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "a#4a#" });
    }

    @Test
    public void test1424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1424");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("a #4a#HIa #4a#", "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#HIa #4a#" + "'", str2, "a #4a#HIa #4a#");
    }

    @Test
    public void test1425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1425");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
        boolean boolean3 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u", (java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "I!HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1426");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 45 + "'", int1 == 45);
    }

    @Test
    public void test1427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1427");
        short[] shortArray4 = new short[] { (short) 10, (short) 0, (short) -1, (short) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, ' ');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'a');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray4, '3', 32, (-13));
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 10, (short) 0, (short) -1, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "10 0 -1 0" + "'", str6, "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "10h0h-1h0" + "'", str8, "10h0h-1h0");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "10a0a-1a0" + "'", str10, "10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test1428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1428");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("-1-100-100-10", "\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1-100-100-1" + "'", str2, "-1-100-100-1");
    }

    @Test
    public void test1429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1429");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("aaaaaaaaaa", ' ');
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "aaaaaaaaaa" });
    }

    @Test
    public void test1430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1430");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test1431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1431");
        byte[] byteArray6 = new byte[] { (byte) 1, (byte) 10, (byte) -1, (byte) 10, (byte) -1, (byte) 1 };
        java.nio.charset.Charset charset7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset7);
        java.nio.charset.Charset charset9 = null;
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.toEncodedString(byteArray6, charset9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(byteArray6, '0', 32, 33);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 33");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 1, (byte) 10, (byte) -1, (byte) 10, (byte) -1, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str8, "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str10, "\001\n\ufffd\n\ufffd\001");
    }

    @Test
    public void test1432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1432");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1433");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        boolean boolean5 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "32.0I1.0I100.0", (java.lang.CharSequence[]) strArray4);
        boolean boolean6 = org.apache.commons.lang3.StringUtils.isAllBlank((java.lang.CharSequence[]) strArray4);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "A\000 \000#\0004\000A\000#", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test1434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1434");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\u00\001\ufffdd\001\ufffd\ufffd\000\\u00\0014", (java.lang.CharSequence) "                                                   u0034                                                    ", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1435");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1436");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("#", "", (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1437");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) 'H');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0048" + "'", str1, "\\u0048");
    }

    @Test
    public void test1438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1438");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "- -", (java.lang.CharSequence) "-1.0\r10.0\r0.0");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "- -" + "'", charSequence2, "- -");
    }

    @Test
    public void test1439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1439");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#", "             \0010034\001              ");
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava#" });
    }

    @Test
    public void test1440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1440");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("\0010034", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\0010034" + "'", str2, "\0010034");
    }

    @Test
    public void test1441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1441");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\\u0001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0001" + "'", str1, "0001");
    }

    @Test
    public void test1442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1442");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("", (int) (short) 10, (-12));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1443");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("I!HI4300U\\hi!", "32.0\0011.0\001100.0", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 54 + "'", int3 == 54);
    }

    @Test
    public void test1444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1444");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("-1\0010\0010\00110\001-1", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) 'h', 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str4, "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test1445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1445");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "-1 100 1 -1 -1 00034", (java.lang.CharSequence) "a", 13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1446");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("ah h#h4hah#", " 9701040105033097 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ah h#h4hah#" + "'", str2, "ah h#h4hah#");
    }

    @Test
    public void test1447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1447");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1448");
        java.lang.Object[] objArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(objArray0, "aaaaaaaaaa", (int) '3', (-49));
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test1449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1449");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("aI I#I4IaI#", "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aI I#I4IaI#" + "'", str2, "aI I#I4IaI#");
    }

    @Test
    public void test1450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1450");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substringBetween("\001HI!\001", "a #4a#HIa #4a#", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertNull(str3);
    }

    @Test
    public void test1451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1451");
        short[] shortArray4 = new short[] { (short) 10, (short) 0, (short) -1, (short) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, ' ');
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h');
        java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'a');
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join(shortArray4, 'h', (int) '4', (-5));
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 10, (short) 0, (short) -1, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "10 0 -1 0" + "'", str6, "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "10h0h-1h0" + "'", str8, "10h0h-1h0");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "10a0a-1a0" + "'", str10, "10a0a-1a0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test1452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1452");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\rHI\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r\r");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1453");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("", "a #4a#HIa #4a#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1454");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) 'a', '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'a' + "'", char2 == 'a');
    }

    @Test
    public void test1455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1455");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("\0010034\001", (-45));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1456");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test1457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1457");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "32.0\0011.0\001100.0", "h-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1458");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("", "!IHAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1459");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "                                 D000U\\                                 ", (java.lang.CharSequence) "                                                   u0034                       HI               ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1460");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("\\u0068", "");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] { "\\u0068" });
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1461");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "\ufffdd\001\ufffd\ufffd\000\\u0034", "aI I#I4IaI#");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test1462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1462");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("HI HI HI 32.0#1.0#100.0", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI HI HI 32.0#1.0#100.0" + "'", str2, "HI HI HI 32.0#1.0#100.0");
    }

    @Test
    public void test1463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1463");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.splitByWholeSeparator("aa a#a4aaa#", "\000\000\000\000\000\000\000\000\000\000", (int) '\000');
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "aa a#a4aaa#" });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test1464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1464");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("                                 \\U000D                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                 \\U000D                                 " + "'", str1, "                                 \\U000D                                 ");
    }

    @Test
    public void test1465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1465");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) " 9701040105033097 ", 87, (-71));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1466");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\0010034", (-13), '-');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\0010034" + "'", str3, "\0010034");
    }

    @Test
    public void test1467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1467");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("A\000 \000#\0004\000A\000#", (int) 'H');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A\000 \000#\0004\000A\000#" + "'", str2, "A\000 \000#\0004\000A\000#");
    }

    @Test
    public void test1468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1468");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "1.0472.040.04-13.04101.0", (java.lang.CharSequence) "65533\r100\r1\r65533\r65533\r0\\u0034", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1469");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("AHI!AAHI!AAHI!AAHI!AAH...", "65533I100I1I65533I65533I0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "AHI!AAHI!AAHI!AAHI!AAH..." + "'", str2, "AHI!AAHI!AAHI!AAHI!AAH...");
    }

    @Test
    public void test1470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1470");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test1471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1471");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("97!104!105!33!97", "\\u0034", "\\u0048");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "97!104!105!33!97" + "'", str3, "97!104!105!33!97");
    }

    @Test
    public void test1472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1472");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "HI HI HI 32.0#1.0#100.0", 11);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1473");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "#HI!-141...#", (java.lang.CharSequence) "HI4", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test1474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1474");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripEnd("- -", "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "- -" + "'", str2, "- -");
    }

    @Test
    public void test1475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1475");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "-------------------------------140404104-1------------------------------034\001-------------------------------140404104-1------------------------------", "-1a0a0a10a-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test1476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1476");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("-1.0h10.0h0.0", "65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1.0h10.0h0.0" + "'", str2, "-1.0h10.0h0.0");
    }

    @Test
    public void test1477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1477");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "-aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1478");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("a #4a#HIa #4a#", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#HIa #4a#" + "'", str2, "a #4a#HIa #4a#");
    }

    @Test
    public void test1479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1479");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject(' ');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + ' ' + "'", char1 == ' ');
    }

    @Test
    public void test1480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1480");
        char[] charArray6 = new char[] { ' ' };
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.join(charArray6, 'a');
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "-1.0\00010.0\0000.0", charArray6);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "4hi!4", charArray6);
        int int11 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) (byte) 10, charArray6);
        boolean boolean12 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih", charArray6);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ' });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + " " + "'", str8, " ");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test1481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1481");
        char[] charArray8 = new char[] { 'a', ' ', '#', '4', 'a', '#' };
        boolean boolean9 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", charArray8);
        boolean boolean10 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "HI!", charArray8);
        java.lang.String str11 = org.apache.commons.lang3.StringUtils.valueOf(charArray8);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { 'a', ' ', '#', '4', 'a', '#' });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "a #4a#" + "'", str11, "a #4a#");
    }

    @Test
    public void test1482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1482");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "-------------------------------140404104-1------------------------------");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test1483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1483");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        int int14 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray11);
        int int15 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "aaaaaaaaaaaaa", (java.lang.CharSequence[]) strArray11);
        java.lang.String str17 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, "\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D");
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 13 + "'", int15 == 13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!" + "'", str17, "HI!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000Dhi!\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000D\\U000D                                 \001\ufffd\ufffd\000\\u0034                                 \\U000DHI!");
    }

    @Test
    public void test1484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1484");
        java.lang.String[] strArray6 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!", "hi!", 0);
        java.lang.String str7 = org.apache.commons.lang3.StringUtils.joinWith("\\u0023", (java.lang.Object[]) strArray6);
        int int8 = org.apache.commons.lang3.StringUtils.lastIndexOfAny((java.lang.CharSequence) "HI", (java.lang.CharSequence[]) strArray6);
        boolean boolean9 = org.apache.commons.lang3.StringUtils.endsWithAny((java.lang.CharSequence) "034\001", (java.lang.CharSequence[]) strArray6);
        int int10 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray6);
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI", "" });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "HI\\u0023" + "'", str7, "HI\\u0023");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test1485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1485");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("-1-100-100-1", 6);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1486");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1487");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("\001HI!\001", 54, (-44));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1488");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("", "-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0-1 100 1 -1 -1 0               HI               ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test1489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1489");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("-1-100-100-10", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '-' + "'", char2 == '-');
    }

    @Test
    public void test1490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1490");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1491");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "I!", '\n');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1492");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "                                 \\U000D                                 ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test1493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1493");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("          ", "\\!");
        int int4 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "32.0\r1.0\r100.0", (java.lang.CharSequence[]) strArray3);
        java.lang.CharSequence charSequence5 = org.apache.commons.lang3.StringUtils.firstNonEmpty((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "          " });
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertEquals("'" + charSequence5 + "' != '" + "          " + "'", charSequence5, "          ");
    }

    @Test
    public void test1494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1494");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("                                 D000U\\                                 ", (int) '\001', '\n');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                 D000U\\                                 " + "'", str3, "                                 D000U\\                                 ");
    }

    @Test
    public void test1495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1495");
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.join(intArray1, 'a');
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(intArray1, '-');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(intArray1, 'H', (int) '\n', (-40));
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 65533, 100, 1, 65533, 65533, 0 });
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "65533a100a1a65533a65533a0" + "'", str3, "65533a100a1a65533a65533a0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "65533-100-1-65533-65533-0" + "'", str5, "65533-100-1-65533-65533-0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test1496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1496");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "HI\001HI!\001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test1497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1497");
        float[] floatArray3 = new float[] { (byte) -1, '\n', (short) 0 };
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\000');
        java.lang.String str9 = org.apache.commons.lang3.StringUtils.join(floatArray3, '\n', 0, (-52));
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'h', 101, (int) (byte) 0);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { (-1.0f), 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "-1.0\00010.0\0000.0" + "'", str5, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test1498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1498");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.split("-1!100!100!10");
        java.lang.String str5 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray1, "\\u0023", 100, 0);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "-1!100!100!10" });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test1499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1499");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("\\U000D");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U000D" + "'", str1, "\\U000D");
    }

    @Test
    public void test1500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest2.test1500");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviateMiddle("", "!ih\\U0034IH!I", 306);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }
}
