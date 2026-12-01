package org.apache.commons.cli.help;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class UtilRandoopTest2 {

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
            System.out.format("%n%s%n", "UtilRandoopTest2.test1001");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1002");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1003");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1004");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1005");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1006");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1007");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1008");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1009");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1010");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1011");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1012");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1013");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1014");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1015");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1016");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1017");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1018");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1019");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1020");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1021");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1022");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1023");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1024");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1025");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1026");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1027");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1028");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1029");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1030");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1031");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1032");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1033");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1034");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1035");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1036");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1037");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1038");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1039");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1040");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1041");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1042");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1043");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1044");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1045");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1046");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1047");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1048");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1049");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1050");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1051");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1052");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1053");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1054");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1055");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1056");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1057");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1058");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1059");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1060");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1061");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1062");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1063");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1064");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1065");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1066");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1067");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1068");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1069");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1070");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1071");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1072");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1073");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1074");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1075");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1076");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1077");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1078");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1079");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1080");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1081");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1082");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1083");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1084");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1085");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1086");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1087");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1088");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1089");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1090");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1091");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1092");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1093");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1094");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1095");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1096");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1097");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1098");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1099");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1100");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1101");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1102");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1103");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1104");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1105");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1106");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1107");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1108");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1109");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1110");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1111");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1112");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1113");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1114");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1115");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1116");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1117");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1118");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1119");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1120");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1121");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1122");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1123");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1124");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1125");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1126");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1127");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1128");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1129");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1130");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1131");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1132");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1133");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1134");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1135");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1136");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1137");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1138");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1139");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1140");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1141");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1142");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1143");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1144");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1145");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1146");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1147");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1148");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1149");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1150");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1151");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1152");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 100");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1153");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1154");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1155");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1156");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1157");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1158");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1159");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1160");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1161");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1162");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "###################################", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1163");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1164");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1165");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1166");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1167");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1168");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1169");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1170");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1171");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1172");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1173");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1174");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1175");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1176");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1177");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1178");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1179");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1180");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 10");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1181");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1182");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1183");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1184");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1185");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1186");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1187");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1188");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1189");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1190");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1191");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1192");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1193");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1194");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1195");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1196");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1197");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1198");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1199");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1200");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1201");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1202");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1203");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1204");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1205");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1206");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1207");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1208");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1209");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1210");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1211");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1212");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1213");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1214");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 35");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1215");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1216");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1217");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1218");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1219");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1220");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1221");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1222");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1223");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1224");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1225");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1226");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1227");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1228");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1229");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1230");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1231");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1232");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1233");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1234");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1235");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1236");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1237");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1238");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1239");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1240");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1241");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1242");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1243");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1244");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1245");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1246");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1247");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1248");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1249");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1250");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1251");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1252");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#################################################################################################", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1253");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1254");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1255");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1256");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1257");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1258");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1259");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1260");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1261");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1262");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1263");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1264");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1265");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1266");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1267");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1268");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1269");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1270");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1271");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test1272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1272");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1273");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1274");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1275");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1276");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1277");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1278");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test1279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1279");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1280");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "##########", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1281");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test1282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1282");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test1283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1283");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1284");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1285");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1286");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1287");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test1288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1288");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1289");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1290");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1291");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1292");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1293");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1294");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1295");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1296");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1297");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1298");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1299");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1300");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1301");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1302");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1303");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test1304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1304");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1305");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1306");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1307");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1308");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1309");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1310");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1311");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1312");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1313");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1314");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1315");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test1316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1316");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1317");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test1318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1318");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1319");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1320");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test1321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1321");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1322");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1323");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1324");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1325");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1326");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1327");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test1328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1328");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1329");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1330");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1331");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1332");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1333");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1334");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1335");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1336");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1337");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1338");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1339");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1340");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "################################", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1341");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1342");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1343");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test1344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1344");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test1345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1345");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1346");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1347");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test1348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1348");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 52");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1349");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test1350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1350");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1351");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1352");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "a", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1353");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1354");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test1355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1355");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1356");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1357");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test1358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1358");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1359");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1360");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test1361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1361");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1362");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test1363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1363");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1364");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1365");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1366");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1367");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1368");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1369");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################", (int) '#');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
    }

    @Test
    public void test1370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1370");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1371");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1372");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1373");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1374");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1375");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1376");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test1377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1377");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1378");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1379");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test1380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1380");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test1381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1381");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test1382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1382");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1383");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1384");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test1385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1385");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1386");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test1387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1387");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1388");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1389");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1390");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1391");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test1392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1392");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1393");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1394");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test1395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1395");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1396");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1397");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                    ", (int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1398");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1399");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1400");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test1401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1401");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1402");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1403");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1404");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) " ", 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1405");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1406");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1407");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                    ", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1408");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test1409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1409");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1410");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test1411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1411");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1412");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test1413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1413");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1414");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test1415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1415");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1416");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", 32);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1417");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1418");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1419");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test1420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1420");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1421");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1422");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1423");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test1424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1424");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1425");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1426");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1427");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1428");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1429");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                                                                                 ", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 97");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1430");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 32 + "'", int2 == 32);
    }

    @Test
    public void test1431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1431");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test1432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1432");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1433");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1434");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test1435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1435");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test1436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1436");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "#", (int) ' ');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1437");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "          ", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1438");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1439");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1440");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test1441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1441");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test1442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1442");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1443");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test1444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1444");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test1445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1445");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1446");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test1447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1447");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1448");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1449");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, 35);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1450");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1451");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test1452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1452");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test1453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1453");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test1454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1454");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1455");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test1456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1456");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1457");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test1458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1458");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1459");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test1460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1460");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test1461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1461");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test1462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1462");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test1463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1463");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1464");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test1465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1465");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test1466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1466");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "hi!", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1467");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test1468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1468");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test1469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1469");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test1470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1470");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue(charSequence0, (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test1471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1471");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "####################################################################################################", 52);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 52 + "'", int2 == 52);
    }

    @Test
    public void test1472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1472");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test1473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1473");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1474");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test1475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1475");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1476");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test1477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1477");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "", 97);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1478");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444", (int) '4');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1479");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1480");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test1481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1481");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1482");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test1483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1483");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test1484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1484");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test1485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1485");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaa", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1486");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                ", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1487");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test1488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1488");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test1489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1489");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "                                   ", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1490");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test1491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1491");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1492");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1493");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test1494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1494");
        java.lang.CharSequence charSequence0 = null;
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace(charSequence0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test1495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1495");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test1496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1496");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test1497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1497");
        int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "44444444444444444444444444444444444", 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 10 + "'", int2 == 10);
    }

    @Test
    public void test1498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1498");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test1499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1499");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test1500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest2.test1500");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }
}

