package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StringUtilsRandoopTest0 {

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
    public void test00001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00001");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00002");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + double2 + "' != '" + 1.0d + "'", double2 == 1.0d);
    }

    @Test
    public void test00003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00003");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 3 + "'", int2 == 3);
    }

    @Test
    public void test00004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00004");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('4');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '4' + "'", char1 == '4');
    }

    @Test
    public void test00005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00005");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test00006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00006");
        byte[] byteArray0 = new byte[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.toString(byteArray0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hi!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] {});
    }

    @Test
    public void test00007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00007");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI!" + "'", str1, "HI!");
    }

    @Test
    public void test00008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00008");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("hi!", "HI!", (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00009");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("", (int) (short) 10, "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          " + "'", str3, "          ");
    }

    @Test
    public void test00010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00010");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test00011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00011");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test00012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00012");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("          ", 3);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00013");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00014");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00015");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("hi!", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!a" + "'", str2, "ahi!a");
    }

    @Test
    public void test00016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00016");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("HI!", (int) (short) 1, (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!" + "'", str3, "I!");
    }

    @Test
    public void test00017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00017");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "I!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00018");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00019");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("ahi!a", (int) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00020");
        java.lang.String[] strArray6 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray8 = org.apache.commons.lang3.StringUtils.stripAll(strArray6, "");
        java.lang.Class<?> wildcardClass9 = strArray8.getClass();
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test00021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00021");
        java.lang.CharSequence[] charSequenceArray2 = null;
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("hi!", (java.lang.CharSequence) "HI!", charSequenceArray2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test00022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00022");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.reverse("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih" + "'", str1, "!ih");
    }

    @Test
    public void test00023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00023");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00024");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "I!", (java.lang.CharSequence) "HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00025");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00026");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "I!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00027");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "!ih", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00028");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("          ", "I!", (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00029");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("          ");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + ' ' + "'", char1 == ' ');
    }

    @Test
    public void test00030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00030");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("hi!", "hi!", "hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test00031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00031");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("          ", (int) (byte) -1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test00032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00032");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character   is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00033");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00034");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "", (java.lang.CharSequence[]) strArray7);
        java.lang.Class<?> wildcardClass11 = strArray7.getClass();
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test00035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00035");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("I!", "", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!" + "'", str4, "!");
    }

    @Test
    public void test00036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00036");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!ih", (int) '#', 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00037");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "HI!", (java.lang.CharSequence) "", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test00038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00038");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("", "!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00039");
        float[] floatArray0 = new float[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(floatArray0, '4', (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 10");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test00040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00040");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("HI!", (int) ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00041");
        int int0 = org.apache.commons.lang3.StringUtils.INDEX_NOT_FOUND;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-1) + "'", int0 == (-1));
    }

    @Test
    public void test00042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00042");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0023" + "'", str1, "\\u0023");
    }

    @Test
    public void test00043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00043");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00044");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("!ih", 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str2, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test00045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00045");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.swapCase(" ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " " + "'", str1, " ");
    }

    @Test
    public void test00046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00046");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '4');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0034" + "'", str1, "\\u0034");
    }

    @Test
    public void test00047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00047");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("!ih", (int) (short) -1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00048");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00049");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast(" ", "\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00050");
        java.lang.String[] strArray7 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray9 = org.apache.commons.lang3.StringUtils.stripAll(strArray7, "");
        boolean boolean10 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray9);
        java.lang.String[] strArray19 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray21 = org.apache.commons.lang3.StringUtils.stripAll(strArray19, "");
        boolean boolean22 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray21);
        java.lang.String str23 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = org.apache.commons.lang3.StringUtils.replaceEachRepeatedly("ahi!a", strArray9, strArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalStateException; message: Aborting to protect against StackOverflowError - output of one loop is the input of another");
        } catch (java.lang.IllegalStateException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "I!" + "'", str23, "I!");
    }

    @Test
    public void test00051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00051");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "          " + "'", str1, "          ");
    }

    @Test
    public void test00052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00052");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00053");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00054");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeFirst("\001\n\ufffd\n\ufffd\001", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str2, "\001\n\ufffd\n\ufffd\001");
    }

    @Test
    public void test00055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00055");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "", "\\u0023");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str3, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test00056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00056");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str2, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test00057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00057");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '#', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test00058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00058");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) "          ", (java.lang.CharSequence) "\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00059");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "", "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00060");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("", "", (int) (byte) 0, 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
    }

    @Test
    public void test00061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00061");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\001' + "'", char1 == '\001');
    }

    @Test
    public void test00062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00062");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\001\n\ufffd\n\ufffd\001", (int) (byte) 1, '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\n\ufffd\n\ufffd\001" + "'", str3, "\001\n\ufffd\n\ufffd\001");
    }

    @Test
    public void test00063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00063");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih" + "'", str1, "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
    }

    @Test
    public void test00064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00064");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "", (java.lang.CharSequence) "HI\\u0034", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00065");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) " ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00066");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.upperCase("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str1, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test00067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00067");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "ahi!a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00068");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("\\u0023", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0023" + "'", str2, "\\u0023");
    }

    @Test
    public void test00069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00069");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.endsWith((java.lang.CharSequence) "!ih", (java.lang.CharSequence) "");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00070");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("I!", "          ", (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 11");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00071");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00072");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", "hi!");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test00073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00073");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("hi!", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!" + "'", str2, "HI!");
    }

    @Test
    public void test00074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00074");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "\\u0023", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00075");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("          ", "ahi!a", "ahi!a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "          " + "'", str3, "          ");
    }

    @Test
    public void test00076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00076");
        char[] charArray0 = new char[] {};
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.valueOf(charArray0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = org.apache.commons.lang3.StringUtils.join(charArray0, 'a', 10, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[] {});
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00077");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("          ", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test00078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00078");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("\ufffdd\001\ufffd\ufffd\000", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00079");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "!", (java.lang.CharSequence) "\\u0023", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00080");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00081");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "I!", (java.lang.CharSequence) "          ", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00082");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "HI\\u0034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00083");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('\001', (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test00084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00084");
        java.lang.String[] strArray1 = org.apache.commons.lang3.StringUtils.splitByCharacterTypeCamelCase("");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray1);
        java.lang.Class<?> wildcardClass3 = strArray1.getClass();
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test00085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00085");
        java.lang.String str0 = org.apache.commons.lang3.StringUtils.NULL;
        org.junit.Assert.assertNull(str0);
    }

    @Test
    public void test00086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00086");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\001\001\001\001\001\001\001\001\001\001", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "I!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", str3, "\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test00087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00087");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '4', '4');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '4' + "'", char2 == '4');
    }

    @Test
    public void test00088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00088");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (java.lang.CharSequence) "ahi!a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00089");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00090");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("\\u0023");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0023" + "'", str1, "\\u0023");
    }

    @Test
    public void test00091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00091");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "          ", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00092");
        java.lang.Object[] objArray0 = null;
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(objArray0, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", 10, (int) '4');
        org.junit.Assert.assertNull(str4);
    }

    @Test
    public void test00093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00093");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replace("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "\\u0034", "\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test00094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00094");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.capitalize("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00095");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\\u0034", "I!", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '4');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\u0034" + "'", str4, "\\u0034");
    }

    @Test
    public void test00096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00096");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("!", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00097");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("!", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!" + "'", str2, "!");
    }

    @Test
    public void test00098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00098");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 100, '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str3, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test00099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00099");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00100");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("\\u0034", "!", (int) (byte) 1, (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\\!" + "'", str4, "\\!");
    }

    @Test
    public void test00101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00101");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject('a');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'a' + "'", char1 == 'a');
    }

    @Test
    public void test00102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00102");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", 0, (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!" + "'", str3, "!IH!IH!IH!");
    }

    @Test
    public void test00103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00103");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("HI!", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001HI!\001" + "'", str2, "\001HI!\001");
    }

    @Test
    public void test00104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00104");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes(" ", "\\u0034");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: \\u0034");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00105");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "!IH!IH!IH!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00106");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("HI\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI\\u0034" + "'", str1, "HI\\u0034");
    }

    @Test
    public void test00107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00107");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\001\001\001\001\001\001\001\001\001\001", "!ih");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-32) + "'", int2 == (-32));
    }

    @Test
    public void test00108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00108");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart(" ", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test00109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00109");
        java.lang.String str0 = org.apache.commons.lang3.StringUtils.CR;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "\r" + "'", str0, "\r");
    }

    @Test
    public void test00110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00110");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00111");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00112");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00113");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "I!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test00114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00114");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00115");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.left("HI!", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00116");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 10);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00117");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '\001', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00118");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\!" + "'", str1, "\\!");
    }

    @Test
    public void test00119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00119");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("!", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00120");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "          ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00121");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00122");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("\\u0034", "ahi!a", "");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0034" + "'", str3, "\\u0034");
    }

    @Test
    public void test00123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00123");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00124");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test00125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00125");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\r", "HI\\u0034", 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r" + "'", str3, "\r");
    }

    @Test
    public void test00126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00126");
        java.lang.String str0 = org.apache.commons.lang3.StringUtils.EMPTY;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "" + "'", str0, "");
    }

    @Test
    public void test00127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00127");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("!ih", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ih" + "'", str2, "!ih");
    }

    @Test
    public void test00128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00128");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("HI!");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.isNoneBlank((java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "HI!" });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str4, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test00129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00129");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("\ufffdd\001\ufffd\ufffd\000", "\\u0034");
// flaky "1) test00129(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00130");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("\ufffdd\001\ufffd\ufffd\000", "\r");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00131");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\\u0023", (int) (short) -1, '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0023" + "'", str3, "\\u0023");
    }

    @Test
    public void test00132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00132");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str1, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test00133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00133");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace(charSequence0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00134");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("", (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00135");
        char[] charArray2 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", 32, charArray2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00136");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\\!", "\\u0023");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00137");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.chomp("\001HI!\001", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001HI!\001" + "'", str2, "\001HI!\001");
    }

    @Test
    public void test00138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00138");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00139");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "-141004100410");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00140");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceFirst(" ", "\001\n\ufffd\n\ufffd\001", "ahi!a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + " " + "'", str3, " ");
    }

    @Test
    public void test00141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00141");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih" + "'", str1, "!ih");
    }

    @Test
    public void test00142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00142");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\ufffdd\001\ufffd\ufffd\000", (int) (short) 10, "");
// flaky "2) test00142(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00143");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removePattern("!ih", "HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ih" + "'", str2, "!ih");
    }

    @Test
    public void test00144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00144");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", (-32));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00145");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00146");
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.split("", 'a');
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.getCommonPrefix(strArray2);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00147");
        char char0 = org.apache.commons.lang3.CharUtils.NUL;
        org.junit.Assert.assertTrue("'" + char0 + "' != '" + '\000' + "'", char0 == '\000');
    }

    @Test
    public void test00148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00148");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0034" + "'", str1, "\\u0034");
    }

    @Test
    public void test00149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00149");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '\000');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character ? is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00150");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("!ih", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00151");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotBlank((java.lang.CharSequence) "!ih");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00152");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.right("\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) (byte) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str2, "\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00153");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("ahi!a", 0, (int) '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a" + "'", str3, "a");
    }

    @Test
    public void test00154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00154");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test00155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00155");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00156");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih" + "'", str1, "!ih");
    }

    @Test
    public void test00157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00157");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("HI\\u0034", "!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\\u0034" + "'", str2, "HI\\u0034");
    }

    @Test
    public void test00158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00158");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("", "\\u0023", "!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00159");
        char char0 = org.apache.commons.lang3.CharUtils.LF;
        org.junit.Assert.assertTrue("'" + char0 + "' != '" + '\n' + "'", char0 == '\n');
    }

    @Test
    public void test00160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00160");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("-141004100410", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-141004100410" + "'", str2, "-141004100410");
    }

    @Test
    public void test00161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00161");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\u0023", (java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) '\000');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00162");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.reverseDelimited("I!", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!" + "'", str2, "I!");
    }

    @Test
    public void test00163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00163");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("HI\\u0034", "HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI\\u0034" + "'", str2, "HI\\u0034");
    }

    @Test
    public void test00164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00164");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "\\u0023", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 100);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str4, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test00165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00165");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllUpperCase((java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00166");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00167");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("\r", "HI!hi!HI!", "          ", (int) ' ');
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\r" + "'", str4, "\r");
    }

    @Test
    public void test00168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00168");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("hi!", '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4hi!4" + "'", str2, "4hi!4");
    }

    @Test
    public void test00169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00169");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToNull("\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\!" + "'", str1, "\\!");
    }

    @Test
    public void test00170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00170");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "HI\\u0034", (java.lang.CharSequence) "\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00171");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\001HI!\001", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-32) + "'", int2 == (-32));
    }

    @Test
    public void test00172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00172");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStartIgnoreCase("", "HI\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00173");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripAccents("\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", str1, "\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test00174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00174");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "!ih");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00175");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceAll("!", "hi!", "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!" + "'", str3, "!");
    }

    @Test
    public void test00176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00176");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00177");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "", (java.lang.CharSequence) "-141004100410");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00178");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("hi!");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'h' + "'", char1 == 'h');
    }

    @Test
    public void test00179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00179");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00180");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00181");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00182");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.countMatches(charSequence0, '\n');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00183");
        java.lang.String[] strArray4 = org.apache.commons.lang3.StringUtils.split("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "HI!", 32);
        int int5 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "a", (java.lang.CharSequence[]) strArray4);
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertArrayEquals(strArray4, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test00184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00184");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "!", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00185");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("10 0 -1 0", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10 0 -1 0" + "'", str2, "10 0 -1 0");
    }

    @Test
    public void test00186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00186");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.normalizeSpace("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str1, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test00187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00187");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) ' ');
// flaky "3) test00187(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00188");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('\000', (int) (byte) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00189");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\r", "I!", "ahi!a", (int) (short) 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\r" + "'", str4, "\r");
    }

    @Test
    public void test00190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00190");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiPrintable('\000');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00191");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut(charSequence0, (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00192");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("\r");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00193");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("a", "\001\001\001\001\001\001\001\001\001\001", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 96 + "'", int3 == 96);
    }

    @Test
    public void test00194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00194");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("-141004100410", (int) (short) 1, '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-141004100410" + "'", str3, "-141004100410");
    }

    @Test
    public void test00195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00195");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('h');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "h" + "'", str1, "h");
    }

    @Test
    public void test00196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00196");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("4hi!4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4hi!4" + "'", str1, "4hi!4");
    }

    @Test
    public void test00197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00197");
        java.lang.CharSequence charSequence1 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001", charSequence1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00198");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00199");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.rotate("!IH!IH!IH!", (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IH!IH!IH!!" + "'", str2, "IH!IH!IH!!");
    }

    @Test
    public void test00200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00200");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!" + "'", str2, "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
    }

    @Test
    public void test00201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00201");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("\ufffdd\001\ufffd\ufffd\000", "\ufffdd\001\ufffd\ufffd\000", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!" + "'", str3, "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
    }

    @Test
    public void test00202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00202");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("10 0 -1 0", (int) ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test00203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00203");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", charSequence1, (int) '\n');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00204");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("\\!", (int) 'h', "ahi!a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" + "'", str3, "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
    }

    @Test
    public void test00205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00205");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.difference("\\!", "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00206");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.splitByWholeSeparatorPreserveAllTokens("!", "ahi!a");
        boolean boolean4 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) " ", (java.lang.CharSequence[]) strArray3);
        java.lang.Class<?> wildcardClass5 = strArray3.getClass();
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "!" });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test00207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00207");
        java.lang.CharSequence[] charSequenceArray5 = new java.lang.CharSequence[] { "\\u0023", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "HI\\u0034" };
        boolean boolean6 = org.apache.commons.lang3.StringUtils.equalsAny((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", charSequenceArray5);
        boolean boolean7 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\u0023", charSequenceArray5);
        org.junit.Assert.assertNotNull(charSequenceArray5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test00208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00208");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00209");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) ' ', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test00210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00210");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("          ", "-141004100410");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: -141004100410");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00211");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00212");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("\ufffdd\001\ufffd\ufffd\000\\u0034", 32, (int) (short) -1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00213");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("a", (-1), "\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "a" + "'", str3, "a");
    }

    @Test
    public void test00214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00214");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "ahi!a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a" + "'", str2, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
    }

    @Test
    public void test00215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00215");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("I!", (int) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str2, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test00216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00216");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.split("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "HI!", 32);
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.prependIfMissingIgnoreCase("\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence[]) strArray5);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444" });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str6, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00217");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '4');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '4' + "'", char1 == '4');
    }

    @Test
    public void test00218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00218");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\\\ufffdd\001\ufffd\ufffd\000\\u0034", "hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-12) + "'", int2 == (-12));
    }

    @Test
    public void test00219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00219");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00220");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.getDigits("\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0034" + "'", str1, "0034");
    }

    @Test
    public void test00221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00221");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00222");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substring("!", 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00223");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\r", "\\u0034", "-141004100410");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\r" + "'", str3, "\r");
    }

    @Test
    public void test00224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00224");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", 32);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00225");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00226");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("\001HI!\001", (-12));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001HI!\001" + "'", str2, "\001HI!\001");
    }

    @Test
    public void test00227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00227");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "a", 1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00228");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "!", (java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00229");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00230");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", (java.lang.CharSequence) "IH!IH!IH!!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00231");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("a", (int) 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00232");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00233");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlpha((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00234");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumeric((java.lang.CharSequence) "0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00235");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("HI", 32, ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "               HI               " + "'", str3, "               HI               ");
    }

    @Test
    public void test00236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00236");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", (int) (short) 100, "a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test00237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00237");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", "!", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 99 + "'", int3 == 99);
    }

    @Test
    public void test00238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00238");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "10 0 -1 0", (java.lang.CharSequence) "HI\\u0034", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00239");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('\n');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00240");
        java.lang.CharSequence[] charSequenceArray1 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "0034", charSequenceArray1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00241");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "               HI               ", "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00242");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", "\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-59) + "'", int2 == (-59));
    }

    @Test
    public void test00243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00243");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equals((java.lang.CharSequence) " ", (java.lang.CharSequence) "0");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00244");
        char char0 = org.apache.commons.lang3.CharUtils.CR;
        org.junit.Assert.assertTrue("'" + char0 + "' != '" + '\r' + "'", char0 == '\r');
    }

    @Test
    public void test00245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00245");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", "\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a" + "'", str2, "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
    }

    @Test
    public void test00246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00246");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('\000');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00247");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("\ufffdd\001\ufffd\ufffd\000", "               HI               ", "hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str3, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00248");
        char char1 = org.apache.commons.lang3.CharUtils.toChar("\001HI!\001");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\001' + "'", char1 == '\001');
    }

    @Test
    public void test00249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00249");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.mid("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", (int) '\n', (int) '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str3, "va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test00250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00250");
        byte[] byteArray4 = new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(byteArray4, '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(byteArray4, 'a', (-59), (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: -59");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -1, (byte) 100, (byte) 100, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "-141004100410" + "'", str6, "-141004100410");
    }

    @Test
    public void test00251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00251");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('\001');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00252");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphaSpace((java.lang.CharSequence) "!ih");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00253");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains(charSequence0, (-32));
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00254");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("-141004100410", "va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-141004100410" + "'", str2, "-141004100410");
    }

    @Test
    public void test00255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00255");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" + "'", str2, "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
    }

    @Test
    public void test00256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00256");
        int int3 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("HI\\u0034", "\\u0034", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 12 + "'", int3 == 12);
    }

    @Test
    public void test00257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00257");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00258");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test00259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00259");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("0034", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\0010034\001" + "'", str2, "\0010034\001");
    }

    @Test
    public void test00260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00260");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00261");
        int int2 = org.apache.commons.lang3.StringUtils.compare("", " ");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00262");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('\r');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00263");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00264");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00265");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) " ", (java.lang.CharSequence) "va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00266");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023" + "'", str2, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
    }

    @Test
    public void test00267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00267");
        char char2 = org.apache.commons.lang3.CharUtils.toChar(" ", '\000');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + ' ' + "'", char2 == ' ');
    }

    @Test
    public void test00268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00268");
        double[] doubleArray3 = new double[] { 3, (byte) 10, 3 };
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(doubleArray3, 'h', 3, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 32");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray3);
        org.junit.Assert.assertArrayEquals(doubleArray3, new double[] { 3.0d, 10.0d, 3.0d }, 1.0E-15);
    }

    @Test
    public void test00269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00269");
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "\001HI!\001", (java.lang.CharSequence) "10 0 -1 0", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00270");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '\r');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\r" + "'", str1, "\r");
    }

    @Test
    public void test00271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00271");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "!ih", charSequence1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00272");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0023" + "'", str1, "\\u0023");
    }

    @Test
    public void test00273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00273");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference(charSequence0, (java.lang.CharSequence) "0034");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00274");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "a #4a#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00275");
        int int2 = org.apache.commons.lang3.StringUtils.compare("-1.0\00010.0\0000.0", "ahi!a");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-52) + "'", int2 == (-52));
    }

    @Test
    public void test00276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00276");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("HI\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "HI\\u0034" + "'", str1, "HI\\u0034");
    }

    @Test
    public void test00277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00277");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsIgnoreCase((java.lang.CharSequence) "HI", (java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00278");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034", (java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00279");
        char char2 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '\r', '\r');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '\r' + "'", char2 == '\r');
    }

    @Test
    public void test00280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00280");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00281");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00282");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 12);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00283");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chomp("0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0034" + "'", str1, "0034");
    }

    @Test
    public void test00284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00284");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("-141004100410");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-141004100410" + "'", str1, "-141004100410");
    }

    @Test
    public void test00285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00285");
        int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "0034", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
// flaky "4) test00285(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test00286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00286");
        java.lang.CharSequence charSequence0 = null;
        int[] intArray1 = org.apache.commons.lang3.StringUtils.toCodePoints(charSequence0);
        org.junit.Assert.assertNull(intArray1);
    }

    @Test
    public void test00287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00287");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (int) 'a', (int) 'h');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00288");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("-141004100410", (int) (byte) -1, "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-141004100410" + "'", str3, "-141004100410");
    }

    @Test
    public void test00289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00289");
        int int3 = org.apache.commons.lang3.StringUtils.lastOrdinalIndexOf((java.lang.CharSequence) "h", (java.lang.CharSequence) "9741044105433497", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00290");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.defaultString("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00291");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 100, '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000" + "'", str3, "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
    }

    @Test
    public void test00292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00292");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("               HI               ", "HI!hi!HI!", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "               HI               " + "'", str3, "               HI               ");
    }

    @Test
    public void test00293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00293");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("0");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '0' + "'", char1 == '0');
    }

    @Test
    public void test00294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00294");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.ordinalIndexOf((java.lang.CharSequence) "-141004100410", charSequence1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00295");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\001HI!\001", charSequence1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00296");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance(charSequence0, (java.lang.CharSequence) "9741044105433497");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00297");
        java.lang.Character char1 = org.apache.commons.lang3.CharUtils.toCharacterObject("aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + 'a' + "'", char1 == 'a');
    }

    @Test
    public void test00298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00298");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnceIgnoreCase("!ih", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", "I!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!ih" + "'", str3, "!ih");
    }

    @Test
    public void test00299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00299");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceChars("HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", ' ', ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!" + "'", str3, "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
    }

    @Test
    public void test00300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00300");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH", (-12), '\001');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH" + "'", str3, "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
    }

    @Test
    public void test00301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00301");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('a', (-1));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00302");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00303");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWith((java.lang.CharSequence) "-141004100410", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00304");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultString("\000\000\000\000\000\000\000\000\000\000", "10 0 -1 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00305");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat("HI!", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!" + "'", str2, "HI!HI!HI!HI!HI!HI!HI!HI!HI!HI!");
    }

    @Test
    public void test00306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00306");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("-140404104-1");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-140404104-1" + "'", str1, "-140404104-1");
    }

    @Test
    public void test00307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00307");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00308");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("a #4a#", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a #4a#" + "'", str2, "a #4a#");
    }

    @Test
    public void test00309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00309");
        float[] floatArray3 = new float[] { (short) 10, 100, (short) 0 };
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = org.apache.commons.lang3.StringUtils.join(floatArray3, 'a', (int) '0', 32);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 32");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test00310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00310");
        java.lang.CharSequence charSequence1 = null;
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "-140404104-1", charSequence1, locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00311");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" + "'", str1, "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
    }

    @Test
    public void test00312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00312");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "aa a#a4aaa#", (int) '\000');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00313");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\!" + "'", str1, "\\!");
    }

    @Test
    public void test00314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00314");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('\n');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\n" + "'", str1, "\n");
    }

    @Test
    public void test00315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00315");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\r", '\r');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test00316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00316");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00317");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\\u0034", (int) (byte) 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\u0034" + "'", str2, "\\u0034");
    }

    @Test
    public void test00318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00318");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str1, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test00319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00319");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00320");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("\0010034\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\0010034\001" + "'", str1, "\0010034\001");
    }

    @Test
    public void test00321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00321");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.center("aa a#a4aaa#", 0, '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aa a#a4aaa#" + "'", str3, "aa a#a4aaa#");
    }

    @Test
    public void test00322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00322");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str1, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00323");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("0", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test00324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00324");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00325");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa44444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00326");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceIgnoreCase("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", "9741044105433497", "!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!" + "'", str3, "I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!");
    }

    @Test
    public void test00327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00327");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isHex('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00328");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrap("HI\\u0034", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
// flaky "5) test00328(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00329");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034", (int) '#');
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00330");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("-141004100410", "HI!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!-141004100410HI!" + "'", str2, "HI!-141004100410HI!");
    }

    @Test
    public void test00331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00331");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('a', (int) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00332");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "\000\000\000\000\000\000\000\000\000\000", "HI!-141004100410HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00333");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.equalsIgnoreCase((java.lang.CharSequence) "\n", (java.lang.CharSequence) "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00334");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "a #4a#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00335");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00336");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.center("\r", (int) 'h');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                   \r                                                    " + "'", str2, "                                                   \r                                                    ");
    }

    @Test
    public void test00337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00337");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("I!", 10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00338");
        char char1 = org.apache.commons.lang3.CharUtils.toChar((java.lang.Character) '\n');
        org.junit.Assert.assertTrue("'" + char1 + "' != '" + '\n' + "'", char1 == '\n');
    }

    @Test
    public void test00339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00339");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "\\u0023", (java.lang.CharSequence) "9741044105433497");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00340");
        java.lang.CharSequence charSequence0 = null;
        java.lang.String[] strArray2 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.stripAll(strArray2);
        boolean boolean4 = org.apache.commons.lang3.StringUtils.isAnyEmpty((java.lang.CharSequence[]) strArray3);
        boolean boolean5 = org.apache.commons.lang3.StringUtils.equalsAny(charSequence0, (java.lang.CharSequence[]) strArray3);
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test00341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00341");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped((java.lang.Character) '\r');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u000d" + "'", str1, "\\u000d");
    }

    @Test
    public void test00342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00342");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("!IH!IH!IH!", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00343");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) '#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test00344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00344");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\n", (-52));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\n" + "'", str2, "\n");
    }

    @Test
    public void test00345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00345");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.stripStart("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\\!" + "'", str2, "\\!");
    }

    @Test
    public void test00346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00346");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a", 3, '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a" + "'", str3, "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
    }

    @Test
    public void test00347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00347");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00348");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiNumeric((int) '#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00349");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "HI!", "\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00350");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.wrapIfMissing("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00351");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.defaultIfEmpty("\001\001\001\001\001\001\001\001\001\001", "32.0#1.0#100.0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\001\001\001\001\001\001\001\001\001" + "'", str2, "\001\001\001\001\001\001\001\001\001\001");
    }

    @Test
    public void test00352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00352");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.upperCase("               HI               ", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "               HI               " + "'", str2, "               HI               ");
    }

    @Test
    public void test00353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00353");
        java.util.Locale locale1 = null;
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.lowerCase("", locale1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00354");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "\n", (java.lang.CharSequence) "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00355");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00356");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString((java.lang.Character) 'a');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test00357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00357");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00358");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootUpperCase("\\u0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U0034" + "'", str1, "\\U0034");
    }

    @Test
    public void test00359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00359");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 306 + "'", int1 == 306);
    }

    @Test
    public void test00360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00360");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumericSpace((java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00361");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAnyBut((java.lang.CharSequence) "HI!-141004100410HI!", (java.lang.CharSequence) "!IH!IH!IH!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 3 + "'", int2 == 3);
    }

    @Test
    public void test00362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00362");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!", "\\\ufffdd\001\ufffd\ufffd\000\\u0034", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test00363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00363");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaLower('\000');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00364");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00365");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isWhitespace((java.lang.CharSequence) "                                                   \r                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00366");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.strip("\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\ufffdd\001\ufffd\ufffd\000" + "'", str1, "\ufffdd\001\ufffd\ufffd\000");
    }

    @Test
    public void test00367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00367");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAscii('#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00368");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("HI!", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "HI!" + "'", str2, "HI!");
    }

    @Test
    public void test00369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00369");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("!ih");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih" + "'", str1, "!ih");
    }

    @Test
    public void test00370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00370");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00371");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "", (java.lang.CharSequence) "\r", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00372");
        int int2 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "0", (java.lang.CharSequence) "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00373");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00374");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 10, (int) '\000');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00375");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.toString('\r');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\r" + "'", str1, "\r");
    }

    @Test
    public void test00376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00376");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replaceOnce("class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;", "HI!-141004100410HI!", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;" + "'", str3, "class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;class [Ljava.lang.String;");
    }

    @Test
    public void test00377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00377");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("-1.0\00010.0\0000.0", (-32), "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0\00010.0\0000.0" + "'", str3, "-1.0\00010.0\0000.0");
    }

    @Test
    public void test00378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00378");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.repeat('0', (int) (short) 100);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str2, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test00379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00379");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (int) 'h', "HI\\u0023");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u" + "'", str3, "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
    }

    @Test
    public void test00380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00380");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\ufffdd\001\ufffd\ufffd\000\\u0034", 306, 12);
// flaky "6) test00380(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\ufffd\ufffd\000\\u0034" + "'", str3, "\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00381");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) '#', 96);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 96 + "'", int2 == 96);
    }

    @Test
    public void test00382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00382");
        int int1 = org.apache.commons.lang3.StringUtils.length((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
// flaky "7) test00382(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int1 + "' != '" + 27 + "'", int1 == 27);
    }

    @Test
    public void test00383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00383");
        int int2 = org.apache.commons.lang3.StringUtils.compare("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", "-1.0\00010.0\0000.0");
// flaky "8) test00383(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 72 + "'", int2 == 72);
    }

    @Test
    public void test00384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00384");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("\ufffdd\001\ufffd\ufffd\000\\u0034", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00385");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "-1.0\00010.0\0000.0", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00386");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.replace("\001\ufffd\ufffd\000\\u0034", "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", (-52));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str4, "\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00387");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("", 12);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00388");
        java.lang.String[] strArray9 = new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" };
        java.lang.String[] strArray11 = org.apache.commons.lang3.StringUtils.stripAll(strArray9, "");
        boolean boolean12 = org.apache.commons.lang3.StringUtils.isNoneEmpty((java.lang.CharSequence[]) strArray11);
        java.lang.String str13 = org.apache.commons.lang3.StringUtils.appendIfMissingIgnoreCase("I!", (java.lang.CharSequence) "ahi!a", (java.lang.CharSequence[]) strArray11);
        java.lang.String str14 = org.apache.commons.lang3.StringUtils.join((java.lang.Comparable<java.lang.String>[]) strArray11);
        boolean boolean15 = org.apache.commons.lang3.StringUtils.equalsAnyIgnoreCase((java.lang.CharSequence) "\\u0023", (java.lang.CharSequence[]) strArray11);
        int int16 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence[]) strArray11);
        java.lang.String str18 = org.apache.commons.lang3.StringUtils.join((java.lang.Object[]) strArray11, '\r');
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "HI!", "hi!", "", "", "", "HI!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "I!" + "'", str13, "I!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "HI!hi!HI!" + "'", str14, "HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "HI!\rhi!\r\r\r\rHI!" + "'", str18, "HI!\rhi!\r\r\r\rHI!");
    }

    @Test
    public void test00389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00389");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.uncapitalize("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00390");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("HI!\rhi!\r\r\r\rHI!", 100, 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00391");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.lowerCase("a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test00392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00392");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.startsWithIgnoreCase((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "#");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00393");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isEmpty((java.lang.CharSequence) " ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00394");
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "0", (java.lang.CharSequence) "\\u0023", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00395");
        double double2 = org.apache.commons.lang3.StringUtils.getJaroWinklerDistance((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "\\u000d");
// flaky "9) test00395(org.apache.commons.lang3.StringUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + double2 + "' != '" + 0.42d + "'", double2 == 0.42d);
    }

    @Test
    public void test00396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00396");
        java.lang.String str4 = org.apache.commons.lang3.StringUtils.overlay("va.lang.String;class [Ljava.lang.String;class [Ljava", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000", (int) (short) -1, (-32));
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str4, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test00397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00397");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trim("ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!" + "'", str1, "ahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aahi!aah\\!");
    }

    @Test
    public void test00398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00398");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\\u0023", "\r");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00399");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("", (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test00400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00400");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("IH!IH!IH!!", ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "IH!IH!IH!!" + "'", str2, "IH!IH!IH!!");
    }

    @Test
    public void test00401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00401");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfDifference((java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000", (java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00402");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("0");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "0" + "'", str1, "0");
    }

    @Test
    public void test00403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00403");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\r", (java.lang.CharSequence) "I!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00404");
        java.lang.String str0 = org.apache.commons.lang3.StringUtils.LF;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "\n" + "'", str0, "\n");
    }

    @Test
    public void test00405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00405");
        int int2 = org.apache.commons.lang3.CharUtils.compare('h', '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 69 + "'", int2 == 69);
    }

    @Test
    public void test00406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00406");
        java.lang.String str1 = org.apache.commons.lang3.CharUtils.unicodeEscaped('h');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\u0068" + "'", str1, "\\u0068");
    }

    @Test
    public void test00407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00407");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.StringUtils.defaultIfBlank((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "HI!hi!HI!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00408");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.substring("\001\ufffd\ufffd\000\\u0034", (int) (byte) 1, (int) '\000');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00409");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "a", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00410");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBeforeLast("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "\\u0068");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test00411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00411");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "0", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00412");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!I!", 'a');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + 'I' + "'", char2 == 'I');
    }

    @Test
    public void test00413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00413");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.CharUtils.toIntValue('#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character # is not in the range '0' - '9'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00414");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.replacePattern("                                                   \r                                                    ", "\\u000d", "\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "                                                   u0034                                                    " + "'", str3, "                                                   u0034                                                    ");
    }

    @Test
    public void test00415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00415");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("9741044105433497", "aa a#a4aaa#");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-40) + "'", int2 == (-40));
    }

    @Test
    public void test00416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00416");
        java.lang.CharSequence charSequence1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "", charSequence1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00417");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "HI!hi!HI!", "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000HI\\u");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test00418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00418");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "-141004100410");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00419");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("va.lang.String;class [Ljava.lang.String;class [Ljava", "\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str2, "va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test00420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00420");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = org.apache.commons.lang3.StringUtils.getBytes("a", "\\u0068");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: \\u0068");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00421");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "\\u0068", (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00422");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBetween("", "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        org.junit.Assert.assertNull(str2);
    }

    @Test
    public void test00423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00423");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.containsWhitespace((java.lang.CharSequence) "10 0 -1 0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00424");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("I!", "-141004100410");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "I!" + "'", str2, "I!");
    }

    @Test
    public void test00425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00425");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains(charSequence0, (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00426");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNumeric((java.lang.CharSequence) "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00427");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.StringUtils.lastIndexOf(charSequence0, 99, 72);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00428");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.remove("                                                   u0034                                                    ", '\001');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                   u0034                                                    " + "'", str2, "                                                   u0034                                                    ");
    }

    @Test
    public void test00429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00429");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00430");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.strip("10 0 -1 0", "\001\n\ufffd\n\ufffd\001");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10 0 -1 0" + "'", str2, "10 0 -1 0");
    }

    @Test
    public void test00431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00431");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("\\\ufffdd\001\ufffd\ufffd\000\\u0034", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00432");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\0010034\001", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00433");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isNotEmpty(charSequence0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00434");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper('0');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00435");
        java.lang.String[] strArray3 = org.apache.commons.lang3.StringUtils.substringsBetween("!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", "               HI               ");
        org.junit.Assert.assertNull(strArray3);
    }

    @Test
    public void test00436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00436");
        char char2 = org.apache.commons.lang3.CharUtils.toChar("!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023", ' ');
        org.junit.Assert.assertTrue("'" + char2 + "' != '" + '!' + "'", char2 == '!');
    }

    @Test
    public void test00437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00437");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00438");
        int int2 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00439");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.abbreviate("!IH!IH!IH!", "\000\000\000\000\000\000\000\000\000\000", (int) '\001', (-52));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 11");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00440");
        int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "10 0 -1 0", (java.lang.CharSequence) "HI!-141004100410HI!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00441");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeAll("", "HI\\u0034");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00442");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.contains((java.lang.CharSequence) "\\u0068", (java.lang.CharSequence) "hi!\000\000\000\000HI!");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00443");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEnd("h", "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "h" + "'", str2, "h");
    }

    @Test
    public void test00444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00444");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "aHI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00445");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("\\U0034", (int) (short) 10, "IH!IH!IH!!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\U0034IH!I" + "'", str3, "\\U0034IH!I");
    }

    @Test
    public void test00446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00446");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('\000');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00447");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00448");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isMixedCase((java.lang.CharSequence) "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00449");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.unwrap("\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava", "-1 100 1 -1 -1 0");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava" + "'", str2, "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000va.lang.String;class [Ljava.lang.String;class [Ljava");
    }

    @Test
    public void test00450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00450");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.chop("\\U0034");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U003" + "'", str1, "\\U003");
    }

    @Test
    public void test00451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00451");
        short[] shortArray0 = new short[] {};
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = org.apache.commons.lang3.StringUtils.join(shortArray0, '0', 0, 27);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 27");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
    }

    @Test
    public void test00452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00452");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "                                                   u0034                                                    ", (java.lang.CharSequence) "\000aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\000\000");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00453");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.stripToEmpty("-141004100410");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "-141004100410" + "'", str1, "-141004100410");
    }

    @Test
    public void test00454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00454");
        short[] shortArray4 = new short[] { (short) 10, (short) 0, (short) -1, (short) 0 };
        java.lang.String str6 = org.apache.commons.lang3.StringUtils.join(shortArray4, ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = org.apache.commons.lang3.StringUtils.join(shortArray4, '\001', (int) (byte) 0, (int) '!');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Array index out of range: 33");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] { (short) 10, (short) 0, (short) -1, (short) 0 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "10 0 -1 0" + "'", str6, "10 0 -1 0");
    }

    @Test
    public void test00455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00455");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAllLowerCase((java.lang.CharSequence) "\\u000d");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00456");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToNull("4hi!4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4hi!4" + "'", str1, "4hi!4");
    }

    @Test
    public void test00457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00457");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", 0, '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str3, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test00458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00458");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.repeat("\000\000\000\000\000\000\000\000\000\000", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", str3, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00459");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('I');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00460");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlpha('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00461");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringBefore("\000\000\000\000\000\000\000\000\000\000", "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\000\000\000\000\000\000\000\000\000\000" + "'", str2, "\000\000\000\000\000\000\000\000\000\000");
    }

    @Test
    public void test00462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00462");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("\001\ufffd\ufffd\000\\u0034", "-140404104-1");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "\001\ufffd\ufffd\000\\u0034" + "'", str2, "\001\ufffd\ufffd\000\\u0034");
    }

    @Test
    public void test00463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00463");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.deleteWhitespace("\\U0034IH!I");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "\\U0034IH!I" + "'", str1, "\\U0034IH!I");
    }

    @Test
    public void test00464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00464");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isAsciiAlphanumeric('h');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00465");
        int int3 = org.apache.commons.lang3.StringUtils.compare("0", "\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034", false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-44) + "'", int3 == (-44));
    }

    @Test
    public void test00466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00466");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAsciiPrintable((java.lang.CharSequence) "\\!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00467");
        boolean boolean1 = org.apache.commons.lang3.CharUtils.isOctal('!');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00468");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeStart("-1!100!100!10", '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "-1!100!100!10" + "'", str2, "-1!100!100!10");
    }

    @Test
    public void test00469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00469");
        java.lang.String[] strArray5 = org.apache.commons.lang3.StringUtils.splitPreserveAllTokens("!", '#');
        boolean boolean6 = org.apache.commons.lang3.StringUtils.startsWithAny((java.lang.CharSequence) "0", (java.lang.CharSequence[]) strArray5);
        java.lang.String[] strArray7 = null;
        java.lang.String str8 = org.apache.commons.lang3.StringUtils.replaceEach("          ", strArray5, strArray7);
        int int9 = org.apache.commons.lang3.StringUtils.indexOfAny((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence[]) strArray7);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "!" });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "          " + "'", str8, "          ");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test00470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00470");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "0", (java.lang.CharSequence) "-140404104-1", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00471");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isBlank((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00472");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate("\\u0023", "10 0 -1 0", (int) '#');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "\\u0023" + "'", str3, "\\u0023");
    }

    @Test
    public void test00473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00473");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("ahi!a", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 5 + "'", int2 == 5);
    }

    @Test
    public void test00474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00474");
        int int2 = org.apache.commons.lang3.StringUtils.countMatches((java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000", (java.lang.CharSequence) "\ufffdd\001\ufffd\ufffd\000");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test00475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00475");
        java.util.Locale locale2 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getFuzzyDistance((java.lang.CharSequence) "!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih!ih", (java.lang.CharSequence) "HI!\rhi!\r\r\r\rHI!", locale2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Locale must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00476");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfter("HI\\u0034", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00477");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsNone((java.lang.CharSequence) "\\u0034", "HI\\u0034");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00478");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimAsciiControl("\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test00479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00479");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.truncate("\n", (int) (byte) 10, (-32));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: maxWidth cannot be negative");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00480");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.rightPad("!", (int) (short) 1, "\\\ufffdd\001\ufffd\ufffd\000\\u0034");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "!" + "'", str3, "!");
    }

    @Test
    public void test00481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00481");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("32.0#1.0#100.0", 96, "               HI               ");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "               HI                              HI                              HI 32.0#1.0#100.0" + "'", str3, "               HI                              HI                              HI 32.0#1.0#100.0");
    }

    @Test
    public void test00482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00482");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsOnly((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "9741044105433497");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00483");
        boolean boolean2 = org.apache.commons.lang3.StringUtils.containsAny((java.lang.CharSequence) "a\000 \000#\0004\000a\000#", (java.lang.CharSequence) " ");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test00484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00484");
        int int3 = org.apache.commons.lang3.StringUtils.compare("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "HI!hi!HI!\\\ufffdd\001\ufffd\ufffd\000\\u0034aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\\\ufffdd\001\ufffd\ufffd\000\\u0034HI!hi!HI!", true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 25 + "'", int3 == 25);
    }

    @Test
    public void test00485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00485");
        boolean boolean1 = org.apache.commons.lang3.StringUtils.isAlphanumericSpace((java.lang.CharSequence) "\\u0023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00486");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = org.apache.commons.lang3.StringUtils.abbreviate(" ", "\\U003", (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 6");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00487");
        java.lang.String str3 = org.apache.commons.lang3.StringUtils.leftPad("9741044105433497", 32, "-1.0\00010.0\0000.0");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "-1.0\00010.0\0000.0-1.9741044105433497" + "'", str3, "-1.0\00010.0\0000.0-1.9741044105433497");
    }

    @Test
    public void test00488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00488");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.substringAfterLast("\\u0068", "\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000HI\\\ufffdd\001\ufffd\ufffd\000\\u0034\000\000\000\000\000\000\000\000\000\000");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00489");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.toRootLowerCase("!IH!IH!IH!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "!ih!ih!ih!" + "'", str1, "!ih!ih!ih!");
    }

    @Test
    public void test00490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00490");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOf((java.lang.CharSequence) "HI!-141004100410HI!", (java.lang.CharSequence) "\001\001\001\001\001\001\001\001\001\001");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test00491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00491");
        int int2 = org.apache.commons.lang3.StringUtils.compareIgnoreCase("#", "!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH!IH\\u0023");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 2 + "'", int2 == 2);
    }

    @Test
    public void test00492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00492");
        java.lang.String str1 = org.apache.commons.lang3.StringUtils.trimToEmpty("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test00493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00493");
        int int3 = org.apache.commons.lang3.StringUtils.indexOfIgnoreCase((java.lang.CharSequence) "HI\\u0023", (java.lang.CharSequence) "\n", 96);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test00494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00494");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.lang3.StringUtils.abbreviate("32.0#1.0#100.0", (-32));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Minimum abbreviation width is 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00495");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.removeEndIgnoreCase("va.lang.String;class [Ljava.lang.String;class [Ljava", "va.lang.String;class [Ljava.lang.String;class [Ljava");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00496");
        int int2 = org.apache.commons.lang3.CharUtils.toIntValue((java.lang.Character) 'I', 3);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 3 + "'", int2 == 3);
    }

    @Test
    public void test00497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00497");
        java.lang.CharSequence charSequence1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.StringUtils.getLevenshteinDistance((java.lang.CharSequence) "\\u0068", charSequence1, 306);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Strings must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00498");
        int int2 = org.apache.commons.lang3.StringUtils.lastIndexOfIgnoreCase((java.lang.CharSequence) "ahi!a!ihaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaahi!a", (java.lang.CharSequence) "I!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 42 + "'", int2 == 42);
    }

    @Test
    public void test00499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00499");
        java.lang.String str2 = org.apache.commons.lang3.StringUtils.leftPad("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000", (int) '\000');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000" + "'", str2, "0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000");
    }

    @Test
    public void test00500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "StringUtilsRandoopTest0.test00500");
        int int3 = org.apache.commons.lang3.StringUtils.indexOf((java.lang.CharSequence) "-141004100410", (-32), 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }
}
