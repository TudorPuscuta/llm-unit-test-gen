package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSequenceUtilsRandoopTest11 {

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
    public void test05501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05501");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "", 2, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05502");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05503");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05504");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05505");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05506");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "i!", 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05507");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "!", 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05508");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "i!", 3, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05509");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05510");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '4', (java.lang.CharSequence) "!", (int) (byte) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05511");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "", (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05512");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05513");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "!", (int) '4', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05514");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "!", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05515");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (-1), 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05516");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "hi!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05517");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05518");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05519");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 2, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05520");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05521");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05522");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05523");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05524");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05525");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "!", 1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05526");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05527");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 100, (java.lang.CharSequence) "!", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05528");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05529");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05530");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05531");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05532");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "!", 3, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05533");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 16, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05534");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 1, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05535");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05536");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05537");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05538");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05539");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "", 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05540");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05541");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05542");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05543");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05544");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05545");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "!", (int) (short) 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05546");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05547");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05548");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05549");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "!", (int) (byte) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05550");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (short) 1, (java.lang.CharSequence) "i!", (int) (byte) 0, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05551");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05552");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "hi!", 2, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05553");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05554");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05555");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05556");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05557");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05558");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05559");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "hi!", 2, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05560");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 2, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05561");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05562");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05563");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "hi!", 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05564");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05565");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) (byte) 100, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05566");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 100, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05567");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05568");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '#', (java.lang.CharSequence) "", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05569");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05570");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 100, (java.lang.CharSequence) "!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05571");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 10, (java.lang.CharSequence) "!", 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05572");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, charSequence3, (int) (short) 100, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05573");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05574");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 10, (java.lang.CharSequence) "!", 16, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05575");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "!", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05576");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", charSequence1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05577");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05578");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05579");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05580");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05581");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "i!", 2, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05582");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05583");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05584");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05585");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05586");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05587");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05588");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05589");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '4', (java.lang.CharSequence) "i!", 2, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05590");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05591");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) '4', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05592");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05593");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "i!", 16, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05594");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05595");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 100, (java.lang.CharSequence) "i!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05596");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05597");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05598");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, (java.lang.CharSequence) "hi!", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05599");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05600");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05601");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05602");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05603");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "i!", (-1), 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05604");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05605");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05606");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 100, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05607");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 16, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05608");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "i!", (int) ' ', (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05609");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 3, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05610");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "!", (-1), 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05611");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, charSequence3, 1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05612");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05613");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05614");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "hi!", (int) (byte) -1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05615");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05616");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05617");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 3, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05618");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05619");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05620");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "!", 2, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05621");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "hi!", (int) '4', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05622");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05623");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05624");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05625");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05626");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "!", (int) (byte) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05627");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "!", (int) (byte) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05628");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 10, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05629");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 1, (java.lang.CharSequence) "i!", (int) 'a', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05630");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "!", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05631");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "", (int) (byte) -1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05632");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05633");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 100, (java.lang.CharSequence) "i!", 3, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05634");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05635");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 10, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05636");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", 3, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05637");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '#', 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05638");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05639");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05640");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05641");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05642");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05643");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 10, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05644");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05645");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05646");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05647");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05648");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05649");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05650");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05651");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05652");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "", 16, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05653");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05654");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05655");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "", 16, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05656");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) -1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05657");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05658");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05659");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) -1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05660");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05661");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05662");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05663");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05664");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05665");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05666");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05667");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "i!", 3, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05668");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 100, (java.lang.CharSequence) "hi!", (int) ' ', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05669");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05670");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "!", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05671");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "i!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05672");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05673");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05674");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "", (-1), 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05675");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 10, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05676");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 1, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05677");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "!", 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05678");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 2, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05679");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "i!", 16, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05680");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "!", (int) (byte) 1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05681");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05682");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '#', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05683");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05684");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05685");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05686");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "hi!", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05687");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (-1), (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05688");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, (java.lang.CharSequence) "", (int) (short) 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05689");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) (byte) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05690");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "", (int) (short) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05691");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) ' ', (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05692");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 0, (java.lang.CharSequence) "", 16, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05693");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05694");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 0, (java.lang.CharSequence) "!", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05695");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "", 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05696");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) 'a', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05697");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "i!", 16, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05698");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "i!", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05699");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05700");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05701");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "", (int) (short) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05702");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) ' ', (java.lang.CharSequence) "hi!", 0, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05703");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "i!", 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05704");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "i!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05705");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05706");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05707");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "hi!", (-1), 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05708");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05709");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 3, (java.lang.CharSequence) "i!", 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05710");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "!", 3, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05711");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "i!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05712");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "!", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05713");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) ' ', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05714");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05715");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05716");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "i!", 10, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05717");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (-1), 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05718");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) '#', (java.lang.CharSequence) "i!", 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05719");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05720");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test05721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05721");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '#', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05722");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 10, charSequence3, 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05723");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 2, (java.lang.CharSequence) "i!", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05724");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05725");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05726");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05727");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05728");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05729");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 10, (java.lang.CharSequence) "!", (int) (byte) 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05730");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", charSequence1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05731");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05732");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) 'a', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05733");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "", (int) ' ', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05734");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) -1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05735");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05736");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05737");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05738");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05739");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05740");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05741");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05742");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05743");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05744");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "!", (int) (short) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05745");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 1, charSequence3, 0, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05746");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05747");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05748");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "!", (int) (byte) 1, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05749");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, charSequence3, (int) (short) 1, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05750");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05751");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "i!", 3, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05752");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05753");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05754");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05755");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 3, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05756");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "hi!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05757");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (byte) -1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05758");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05759");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05760");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "hi!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05761");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "hi!", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05762");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05763");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05764");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 2, (java.lang.CharSequence) "", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05765");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05766");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05767");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05768");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 16, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05769");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) 'a', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05770");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05771");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05772");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 1, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05773");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05774");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05775");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05776");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05777");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05778");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "", (int) '#', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05779");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05780");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 10, (java.lang.CharSequence) "hi!", 3, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05781");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "i!", (int) (short) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05782");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (byte) 1, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05783");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05784");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05785");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05786");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "hi!", 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05787");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05788");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 10, (java.lang.CharSequence) "", 3, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05789");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05790");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "", (int) (byte) 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05791");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05792");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05793");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05794");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (-1), (java.lang.CharSequence) "!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05795");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05796");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) 0, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05797");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05798");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, charSequence1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05799");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05800");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, charSequence3, 2, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05801");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "!", (int) 'a', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05802");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, charSequence3, 16, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05803");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05804");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "hi!", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05805");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 1, (java.lang.CharSequence) "!", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05806");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05807");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05808");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) (short) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05809");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05810");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, (java.lang.CharSequence) "", 3, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05811");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) (short) 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05812");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05813");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05814");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 2, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05815");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05816");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05817");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "!", 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05818");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) -1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05819");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05820");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05821");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "!", (int) (byte) 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05822");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "!", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05823");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05824");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) 'a', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05825");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05826");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test05827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05827");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05828");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "!", 3, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05829");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 3, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05830");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "hi!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05831");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05832");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "hi!", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05833");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05834");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) -1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05835");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "hi!", 3, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05836");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05837");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '#', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05838");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05839");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) -1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05840");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05841");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "i!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05842");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05843");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05844");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "!", 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05845");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "!", 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05846");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05847");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05848");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (byte) 0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05849");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "i!", (-1), 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05850");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) '#', (java.lang.CharSequence) "", 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05851");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05852");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05853");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05854");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05855");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05856");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05857");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '4', charSequence3, (int) 'a', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05858");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05859");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "hi!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05860");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 1, (java.lang.CharSequence) "!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05861");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "i!", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05862");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "", 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05863");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05864");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (-1), (java.lang.CharSequence) "!", (int) (short) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05865");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05866");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05867");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05868");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05869");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "", (int) '#', 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05870");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "", (int) (byte) 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05871");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05872");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 2, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05873");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "i!", (-1), (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05874");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "", (int) (short) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05875");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", 2, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05876");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "!", (int) ' ', (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05877");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "i!", (-1), 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05878");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 100, charSequence3, (int) '4', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05879");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05880");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "", (int) '4', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05881");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05882");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05883");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05884");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "!", (int) (byte) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05885");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "", 3, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05886");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '#', (java.lang.CharSequence) "hi!", 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05887");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (-1), (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05888");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05889");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) ' ', (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05890");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05891");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 3, (java.lang.CharSequence) "", 100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05892");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "!", (int) (byte) 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05893");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "!", (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05894");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "i!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05895");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "hi!", 16, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05896");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 100, (java.lang.CharSequence) "hi!", 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05897");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05898");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05899");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05900");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 0, (java.lang.CharSequence) "hi!", 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05901");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (short) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05902");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05903");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "i!", 3, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05904");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, charSequence3, (int) (byte) 0, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05905");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05906");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (byte) -1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05907");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05908");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) ' ', (java.lang.CharSequence) "", 100, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05909");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05910");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05911");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "", (int) ' ', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05912");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "i!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05913");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 0, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05914");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "!", (int) '4', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05915");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '#', (java.lang.CharSequence) "", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05916");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05917");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05918");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05919");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05920");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "!", (int) '#', 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05921");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05922");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05923");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05924");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "!", (int) (short) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05925");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05926");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05927");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05928");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "", 16, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05929");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05930");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "hi!", (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05931");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "", (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05932");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 1, (java.lang.CharSequence) "!", 3, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05933");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "hi!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test05934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05934");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) ' ', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05935");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05936");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05937");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 10, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05938");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (-1), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05939");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) ' ', (java.lang.CharSequence) "i!", 1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05940");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05941");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05942");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '#', (java.lang.CharSequence) "!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05943");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, charSequence3, (int) (short) -1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05944");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "i!", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05945");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "i!", (int) (byte) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05946");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05947");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05948");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05949");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05950");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) (short) -1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05951");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05952");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "i!", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05953");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "", 16, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05954");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 0, (java.lang.CharSequence) "", (int) (short) -1, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05955");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "!", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05956");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05957");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05958");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05959");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05960");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "", 2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05961");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "hi!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05962");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05963");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05964");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05965");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05966");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 100, (java.lang.CharSequence) "", (int) (byte) 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05967");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05968");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) -1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05969");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05970");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "hi!", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05971");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 3, (java.lang.CharSequence) "hi!", (int) 'a', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05972");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "!", 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05973");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 10, (java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05974");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "", 16, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05975");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05976");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "!", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05977");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) -1, (java.lang.CharSequence) "", (int) (short) 1, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05978");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05979");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 16, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05980");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "", (int) '#', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05981");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, (java.lang.CharSequence) "i!", (int) ' ', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05982");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05983");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '#', (java.lang.CharSequence) "hi!", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05984");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "!", (int) (byte) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05985");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 0, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05986");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "i!", (int) (byte) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05987");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (-1), (java.lang.CharSequence) "i!", (-1), 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05988");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "!", 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05989");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", 1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05990");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05991");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, charSequence3, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05992");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05993");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05994");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05995");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", charSequence1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05996");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 100, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05997");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05998");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test05999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test05999");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test06000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest11.test06000");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (byte) 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }
}

