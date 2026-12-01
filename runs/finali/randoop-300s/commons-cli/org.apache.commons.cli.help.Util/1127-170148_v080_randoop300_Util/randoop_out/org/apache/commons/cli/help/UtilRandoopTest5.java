package org.apache.commons.cli.help;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class UtilRandoopTest5 {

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
    public void test2501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2501");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test2502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2502");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test2503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2503");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2504");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2505");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2506");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2507");
        // The following exception was thrown during execution in test generation
        try {
            int int2 = org.apache.commons.cli.help.Util.indexOfNonWhitespace((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Index -1 out of bounds for length 32");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test2508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2508");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test2509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2509");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2510");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2511");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2512");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2513");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2514");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2515");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2516");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2517");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2518");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2519");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2520");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test2521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2521");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2522");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2523");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2524");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2525");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2526");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test2527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2527");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2528");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2529");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2530");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2531");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2532");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2533");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2534");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2535");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test2536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2536");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2537");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test2538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2538");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2539");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2540");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test2541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2541");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test2542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2542");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2543");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2544");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2545");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2546");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2547");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2548");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2549");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2550");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2551");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2552");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2553");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test2554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2554");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test2555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2555");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2556");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2557");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2558");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2559");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test2560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2560");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2561");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                    ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                    " + "'", charSequence2, "                                                                                                    ");
    }

    @Test
    public void test2562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2562");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2563");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2564");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test2565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2565");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2566");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2567");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2568");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test2569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2569");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2570");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2571");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2572");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2573");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "          ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2574");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "##########", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "##########" + "'", charSequence2, "##########");
    }

    @Test
    public void test2575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2575");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2576");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("hi!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
    }

    @Test
    public void test2577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2577");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2578");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2579");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2580");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2581");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2582");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2583");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2584");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2585");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2586");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2587");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test2588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2588");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2589");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2590");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test2591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2591");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2592");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2593");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2594");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2595");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2596");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2597");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2598");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2599");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2600");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2601");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test2602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2602");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test2603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2603");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test2604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2604");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2605");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test2606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2606");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2607");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2608");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test2609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2609");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2610");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test2611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2611");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2612");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2613");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test2614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2614");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2615");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2616");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2617");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2618");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2619");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "####################################################################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2620");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2621");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2622");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test2623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2623");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2624");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2625");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2626");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test2627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2627");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2628");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2629");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test2630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2630");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2631");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2632");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2633");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test2634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2634");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "4444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2635");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2636");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2637");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test2638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2638");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2639");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2640");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2641");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test2642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2642");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2643");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2644");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test2645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2645");
        java.lang.CharSequence charSequence1 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "          ", charSequence1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "          " + "'", charSequence2, "          ");
    }

    @Test
    public void test2646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2646");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2647");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2648");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2649");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2650");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2651");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2652");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test2653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2653");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("################################", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "################################" + "'", str2, "################################");
    }

    @Test
    public void test2654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2654");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2655");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2656");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test2657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2657");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#" + "'", str2, "#");
    }

    @Test
    public void test2658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2658");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2659");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2660");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2661");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2662");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2663");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test2664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2664");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2665");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test2666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2666");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2667");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2668");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2669");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test2670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2670");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2671");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test2672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2672");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "", (java.lang.CharSequence) "#");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2673");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2674");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2675");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2676");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2677");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2678");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2679");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test2680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2680");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test2681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2681");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2682");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("#################################################################################################", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "#################################################################################################" + "'", str2, "#################################################################################################");
    }

    @Test
    public void test2683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2683");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2684");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "####################################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2685");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test2686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2686");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2687");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test2688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2688");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2689");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444444", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2690");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2691");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test2692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2692");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2693");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2694");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2695");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) " ", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + " " + "'", charSequence2, " ");
    }

    @Test
    public void test2696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2696");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################################################################", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################################################################" + "'", str2, "####################################################################################################");
    }

    @Test
    public void test2697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2697");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "4444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2698");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444444", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444444");
    }

    @Test
    public void test2699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2699");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2700");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "a");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2701");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2702");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                   ", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                   " + "'", str2, "                                   ");
    }

    @Test
    public void test2703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2703");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4" + "'", charSequence2, "4");
    }

    @Test
    public void test2704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2704");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2705");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2706");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2707");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaa", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaa" + "'", str2, "aaaaaaaaaa");
    }

    @Test
    public void test2708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2708");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test2709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2709");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test2710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2710");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "4");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test2711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2711");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2712");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "###################################", (java.lang.CharSequence) "                                ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "###################################" + "'", charSequence2, "###################################");
    }

    @Test
    public void test2713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2713");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "##########");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test2714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2714");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2715");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "#");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2716");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2717");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2718");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2719");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2720");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                    ", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                    " + "'", str2, "                                                                                                    ");
    }

    @Test
    public void test2721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2721");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2722");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                   ", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                   " + "'", charSequence2, "                                   ");
    }

    @Test
    public void test2723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2723");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("##########", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "##########" + "'", str2, "##########");
    }

    @Test
    public void test2724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2724");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2725");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2726");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("a", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "a" + "'", str2, "a");
    }

    @Test
    public void test2727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2727");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2728");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2729");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2730");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2731");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2732");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444" + "'", charSequence2, "4444444444");
    }

    @Test
    public void test2733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2733");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test2734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2734");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "                                   ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2735");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2736");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                                                                 ", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                                                                 " + "'", charSequence2, "                                                                                                 ");
    }

    @Test
    public void test2737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2737");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2738");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "###################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2739");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################", (java.lang.CharSequence) "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################" + "'", charSequence2, "####################################################");
    }

    @Test
    public void test2740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2740");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2741");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2742");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2743");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                ", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                " + "'", str2, "                                ");
    }

    @Test
    public void test2744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2744");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test2745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2745");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "a", (java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "a" + "'", charSequence2, "a");
    }

    @Test
    public void test2746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2746");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("####################################################", "                                                                                                 ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "####################################################" + "'", str2, "####################################################");
    }

    @Test
    public void test2747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2747");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2748");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2749");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2750");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "44444444444444444444444444444444", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "44444444444444444444444444444444" + "'", charSequence2, "44444444444444444444444444444444");
    }

    @Test
    public void test2751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2751");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "##########");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2752");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", " ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2753");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                                    ", (java.lang.CharSequence) "4444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                                    " + "'", charSequence2, "                                                    ");
    }

    @Test
    public void test2754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2754");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2755");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
    }

    @Test
    public void test2756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2756");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test2757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2757");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "####################################################################################################", (java.lang.CharSequence) "          ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "####################################################################################################" + "'", charSequence2, "####################################################################################################");
    }

    @Test
    public void test2758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2758");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("###################################", "aaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "###################################" + "'", str2, "###################################");
    }

    @Test
    public void test2759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2759");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444" + "'", str2, "4444444444");
    }

    @Test
    public void test2760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2760");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "################################", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "################################" + "'", charSequence2, "################################");
    }

    @Test
    public void test2761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2761");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2762");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2763");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2764");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "hi!", (java.lang.CharSequence) " ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test2765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2765");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                    ", "4");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                    " + "'", str2, "                                                    ");
    }

    @Test
    public void test2766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2766");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2767");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "hi!");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2768");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", (java.lang.CharSequence) "####################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", charSequence2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2769");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("                                                                                                 ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "                                                                                                 " + "'", str2, "                                                                                                 ");
    }

    @Test
    public void test2770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2770");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2771");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "################################");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2772");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue(" ", "44444444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + " " + "'", str2, " ");
    }

    @Test
    public void test2773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2773");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444", "a");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2774");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                   ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2775");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", (java.lang.CharSequence) "                                                                                                    ");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2776");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "                                ", (java.lang.CharSequence) "###################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "                                " + "'", charSequence2, "                                ");
    }

    @Test
    public void test2777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2777");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444", "                                ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444" + "'", str2, "4444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444444");
    }

    @Test
    public void test2778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2778");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "                                                    ");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2779");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("44444444444444444444444444444444", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "44444444444444444444444444444444" + "'", str2, "44444444444444444444444444444444");
    }

    @Test
    public void test2780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2780");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "aaaaaaaaaa", (java.lang.CharSequence) "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "aaaaaaaaaa" + "'", charSequence2, "aaaaaaaaaa");
    }

    @Test
    public void test2781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2781");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "hi!");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" + "'", str2, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
    }

    @Test
    public void test2782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2782");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }

    @Test
    public void test2783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2783");
        java.lang.String str2 = org.apache.commons.cli.help.Util.defaultValue("          ", "44444444444444444444444444444444");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "          " + "'", str2, "          ");
    }

    @Test
    public void test2784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2784");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#", (java.lang.CharSequence) "#################################################################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#" + "'", charSequence2, "#");
    }

    @Test
    public void test2785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "UtilRandoopTest5.test2785");
        java.lang.CharSequence charSequence2 = org.apache.commons.cli.help.Util.defaultValue((java.lang.CharSequence) "#################################################################################################", (java.lang.CharSequence) "####################################################");
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "#################################################################################################" + "'", charSequence2, "#################################################################################################");
    }
}

