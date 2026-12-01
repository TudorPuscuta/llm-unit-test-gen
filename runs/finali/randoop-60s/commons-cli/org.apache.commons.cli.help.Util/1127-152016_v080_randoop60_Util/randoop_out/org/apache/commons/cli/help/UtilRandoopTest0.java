package org.apache.commons.cli.help;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class UtilRandoopTest0 {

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
    public void test0001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0001");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0002");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "          " + "'", str1, "          ");
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0003");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0004");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) 'a', ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0005");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 0, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0006");
        boolean boolean1 = org.apache.commons.cli.help.Util.isWhitespace(' ');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0007");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0008");
        boolean boolean1 = org.apache.commons.cli.help.Util.isWhitespace('4');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0009");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '4', '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0010");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0011");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0012");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0013");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0014");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0015");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0016");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0017");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0018");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0019");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0020");
        boolean boolean1 = org.apache.commons.cli.help.Util.isWhitespace('a');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0021");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0022");
        boolean boolean1 = org.apache.commons.cli.help.Util.isWhitespace('#');
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0023");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0024");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0025");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) 'a', 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0026");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (byte) 100);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                    " + "'", str1, "                                                                                                    ");
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0027");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0028");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 10, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0029");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0030");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0031");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0032");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (short) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "          " + "'", str1, "          ");
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0033");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0034");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0035");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 0, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0036");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0037");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(100, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0038");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(0, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0039");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0040");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0041");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(1, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0042");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("####################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "####################################################" + "'", str1, "####################################################");
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0043");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0044");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0045");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 0, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0046");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0047");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0048");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0049");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 1, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0050");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0051");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0052");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0053");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0054");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (byte) 1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " " + "'", str1, " ");
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0055");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim(" ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0056");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0057");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (byte) 10);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "          " + "'", str1, "          ");
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0058");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0059");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("          ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0060");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (short) 0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0061");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0062");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) " ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0063");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0064");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0065");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0066");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "          ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0067");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) -1, '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0068");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 10, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0069");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("4444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444" + "'", str1, "4444444444");
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0070");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0071");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(10, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0072");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "##########");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0073");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " " + "'", str1, " ");
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0074");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("4444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444" + "'", str1, "4444444444");
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0075");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0076");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (short) 1);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + " " + "'", str1, " ");
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0077");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("####################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "####################################################" + "'", str1, "####################################################");
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0078");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0079");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0080");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '#', '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0081");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0082");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 0, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0083");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0084");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0085");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0086");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) 'a');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                 " + "'", str1, "                                                                                                 ");
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0087");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0088");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0089");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0090");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((-1), '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0091");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0092");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0093");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0094");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0095");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 10, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0096");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) -1, 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0097");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0098");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0099");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("##########");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "##########" + "'", str1, "##########");
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0100");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0101");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0102");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("###################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "###################################" + "'", str1, "###################################");
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0103");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim(" ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0104");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0105");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0106");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0107");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) -1, '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0108");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(0, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0109");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0110");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("###################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "###################################" + "'", str1, "###################################");
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0111");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0112");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) ' ', ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0113");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '4', '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0114");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("##########");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "##########" + "'", str1, "##########");
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0115");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0116");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0117");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0118");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0119");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 10, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0120");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '4', 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0121");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(10, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0122");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(32);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                " + "'", str1, "                                ");
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0123");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0124");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0125");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0126");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0127");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "###################################");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0128");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0129");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("                                ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0130");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0131");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(100, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0132");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0133");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0134");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0135");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(0, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0136");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0137");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((-1), 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0138");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 0, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0139");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (-1));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0140");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaa" + "'", str1, "aaaaaaaaaa");
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0141");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) -1, 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0142");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0143");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0144");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (short) 100);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                    " + "'", str1, "                                                                                                    ");
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0145");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) '#');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                   " + "'", str1, "                                   ");
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0146");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0147");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0148");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0149");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0150");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0151");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0152");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0153");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0154");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) '4');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                    " + "'", str1, "                                                    ");
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0155");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0156");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0157");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0158");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) -1, '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0159");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0160");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(100, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0161");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0162");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 1, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0163");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 100, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0164");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0165");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(100);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                    " + "'", str1, "                                                                                                    ");
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0166");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0167");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0168");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0169");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("                                ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0170");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0171");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0172");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0173");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 0, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0174");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0175");
        java.lang.CharSequence charSequence0 = null;
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty(charSequence0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0176");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0177");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0178");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0179");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0180");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0181");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0182");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0183");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("a");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "a" + "'", str1, "a");
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0184");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0185");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(32, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0186");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0187");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0188");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0189");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0190");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0191");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0192");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0193");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) -1, ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0194");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0195");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0196");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0197");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0198");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0199");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 100, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0200");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0201");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0202");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("####################################################################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "####################################################################################################" + "'", str1, "####################################################################################################");
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0203");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0204");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0205");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 10, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0206");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0207");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) -1, '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0208");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0209");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0210");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0211");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(32, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0212");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 100, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0213");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0214");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) ' ');
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                " + "'", str1, "                                ");
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0215");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 1, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0216");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0217");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0218");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0219");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0220");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0221");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("                                                    ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0222");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0223");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0224");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0225");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0226");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0227");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0228");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0229");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0230");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0231");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace((int) (byte) 0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0232");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0233");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0234");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 100, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0235");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 100, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0236");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0237");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0238");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 0, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0239");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0240");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0241");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0242");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0243");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0244");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0245");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0246");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0247");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0248");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0249");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(100, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0250");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "                                ");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0251");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0252");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '#', 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0253");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0254");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0255");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0256");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0257");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0258");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0259");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 1, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0260");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0261");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0262");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0263");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0264");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0265");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0266");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0267");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0268");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0269");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0270");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0271");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0272");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(52, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0273");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaa" + "'", str1, "aaaaaaaaaa");
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0274");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0275");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0276");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0277");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0278");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(52, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0279");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '#', ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0280");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0281");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0282");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(0, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0283");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0284");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0285");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(32, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0286");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(1, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0287");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0288");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0289");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4" + "'", str1, "4");
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0290");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0291");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("4");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4" + "'", str1, "4");
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0292");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0293");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(52, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0294");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0295");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0296");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0297");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0298");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(52);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                    " + "'", str1, "                                                    ");
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0299");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0300");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "################################" + "'", str1, "################################");
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0301");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) 'a', '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0302");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "################################" + "'", str1, "################################");
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0303");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0304");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0305");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0306");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 1, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0307");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0308");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0309");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0310");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0311");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0312");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0313");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0314");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0315");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0316");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0317");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0318");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0319");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0320");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0321");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0322");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0323");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0324");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(1, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0325");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0326");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0327");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0328");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0329");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("#################################################################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#################################################################################################" + "'", str1, "#################################################################################################");
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0330");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "################################");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0331");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0332");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) 'a', '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0333");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0334");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str1, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0335");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0336");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0337");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0338");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0339");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0340");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("#################################################################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#################################################################################################" + "'", str1, "#################################################################################################");
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0341");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(10, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0342");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0343");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((-1), ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0344");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0345");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0346");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "#");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0347");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0348");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0349");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0350");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("#");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "#" + "'", str1, "#");
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0351");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0352");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0353");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0354");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0355");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0356");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0357");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0358");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0359");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0360");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) ' ', 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0361");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0362");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0363");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0364");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0365");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0366");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0367");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0368");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0369");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0370");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0371");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 10, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0372");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 97 + "'", int2 == 97);
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0373");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0374");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) -1, ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0375");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0376");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 100, '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0377");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0378");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0379");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0380");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("                                   ");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0381");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0382");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (byte) 1, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0383");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0384");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0385");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0386");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) ' ', '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0387");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0388");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("####################################################################################################");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "####################################################################################################" + "'", str1, "####################################################################################################");
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0389");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "4");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0390");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0391");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0392");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0393");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0394");
        java.lang.String str1 = org.apache.commons.cli.help.Util.rtrim("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str1, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0395");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0396");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0397");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0398");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0399");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0400");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0401");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0402");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0403");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0404");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0405");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0406");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0407");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0408");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(97);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                                                                                 " + "'", str1, "                                                                                                 ");
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0409");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0410");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0411");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0412");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0413");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0414");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(10, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0415");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0416");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0417");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0418");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0419");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0420");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0421");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0422");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0423");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0424");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0425");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0426");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0427");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0428");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0429");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0430");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0431");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, charSequence1);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0432");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0433");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0434");
        java.lang.String str1 = org.apache.commons.cli.help.Util.repeatSpace(35);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "                                   " + "'", str1, "                                   ");
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0435");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0436");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0437");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) ' ', '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0438");
        boolean boolean1 = org.apache.commons.cli.help.Util.isEmpty((java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0439");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0440");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0441");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0442");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0443");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0444");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(35, 'a');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0445");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) '4', ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0446");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0447");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0448");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0449");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0450");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0451");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat((int) (short) 100, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0452");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0453");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0454");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0455");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0456");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0457");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(97, ' ');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0458");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0459");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0460");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0461");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0462");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0463");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0464");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0465");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0466");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0467");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0468");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0469");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0470");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0471");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0472");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0473");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0474");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0475");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0476");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0477");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0478");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0479");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0480");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0481");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0482");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0483");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0484");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(97, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0485");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0486");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0487");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0488");
        java.lang.String str2 = org.apache.commons.cli.help.Util.repeat(32, '4');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0489");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0490");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0491");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0492");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0493");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0494");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0495");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0496");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0497");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0498");
        java.lang.String str1 = org.apache.commons.cli.help.Util.ltrim("44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "44444444444444444444444444444444" + "'", str1, "44444444444444444444444444444444");
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0499");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest0.test0500");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }
}

