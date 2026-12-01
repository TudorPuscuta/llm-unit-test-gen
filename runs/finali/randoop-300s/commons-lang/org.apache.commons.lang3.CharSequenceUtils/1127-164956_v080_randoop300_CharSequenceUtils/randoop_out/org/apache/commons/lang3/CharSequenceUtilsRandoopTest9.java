package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSequenceUtilsRandoopTest9 {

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
    public void test04501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04501");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) 'a', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04502");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04503");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 16, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04504");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 1, (java.lang.CharSequence) "", (int) (short) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04505");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "hi!", 16, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04506");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 2, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04507");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "", (int) '4', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04508");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04509");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04510");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04511");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04512");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "i!", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04513");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (short) 0, charSequence3, 3, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04514");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) ' ', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04515");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04516");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04517");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, charSequence3, (-1), (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04518");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04519");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04520");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04521");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04522");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "i!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04523");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "i!", (int) 'a', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04524");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04525");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) 'a', (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04526");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, (java.lang.CharSequence) "", 2, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04527");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04528");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04529");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 1, (java.lang.CharSequence) "!", (int) 'a', (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04530");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 0, (java.lang.CharSequence) "", 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04531");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 10, (java.lang.CharSequence) "hi!", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04532");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (byte) 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04533");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04534");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) '4', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04535");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04536");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04537");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04538");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "i!", (-1), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04539");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "hi!", 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04540");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04541");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "", (int) (short) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04542");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04543");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "i!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04544");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04545");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04546");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04547");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (-1), 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04548");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04549");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "!", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04550");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04551");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04552");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04553");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04554");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04555");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "i!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04556");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04557");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04558");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04559");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04560");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04561");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "!", 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04562");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04563");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 10, (java.lang.CharSequence) "!", (int) (short) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04564");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) 'a', (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04565");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04566");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "i!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04567");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04568");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04569");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) 'a', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04570");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04571");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) -1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04572");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04573");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "i!", 16, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04574");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04575");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "!", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04576");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, charSequence3, 0, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04577");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04578");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04579");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04580");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", 100, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04581");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "i!", 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04582");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 3, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04583");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04584");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04585");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "hi!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04586");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04587");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04588");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "!", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04589");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04590");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04591");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 1, (java.lang.CharSequence) "i!", 2, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04592");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04593");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, (java.lang.CharSequence) "i!", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04594");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 100, (java.lang.CharSequence) "hi!", 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04595");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04596");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04597");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 1, (java.lang.CharSequence) "", (int) (byte) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04598");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04599");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04600");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04601");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04602");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) 1, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04603");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04604");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 2, (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04605");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, charSequence1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04606");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04607");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04608");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 2, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04609");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04610");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04611");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04612");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 100, charSequence3, (int) (short) 100, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04613");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 2, (java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04614");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04615");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "i!", 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04616");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04617");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "!", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04618");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04619");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04620");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04621");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04622");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04623");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04624");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "", (int) (byte) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04625");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04626");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "hi!", (-1), (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04627");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04628");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04629");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04630");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 16, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04631");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04632");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04633");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 100, charSequence3, (int) (byte) 1, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04634");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04635");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04636");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "i!", 16, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04637");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04638");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 10, (java.lang.CharSequence) "i!", 2, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04639");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 10, (java.lang.CharSequence) "", 2, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04640");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04641");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 2, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04642");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04643");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04644");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04645");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04646");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) 10, (java.lang.CharSequence) "i!", (int) '#', (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04647");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", charSequence1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04648");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04649");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04650");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "hi!", (int) (short) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04651");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04652");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '#', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04653");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "i!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04654");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 3, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04655");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "hi!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04656");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04657");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "!", (int) (byte) -1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04658");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04659");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04660");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (byte) 0, (java.lang.CharSequence) "", 0, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04661");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04662");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04663");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04664");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04665");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 2, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04666");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04667");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04668");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04669");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04670");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04671");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04672");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04673");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04674");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "!", (-1), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04675");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "hi!", (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04676");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04677");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "!", (int) (short) 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04678");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (-1), (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04679");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04680");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "i!", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04681");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '4', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04682");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 100, (java.lang.CharSequence) "", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04683");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", charSequence1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04684");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04685");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 0, (java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04686");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 10, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04687");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04688");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04689");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04690");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04691");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04692");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04693");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (-1), 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04694");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 10, (java.lang.CharSequence) "", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04695");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04696");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 100, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04697");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04698");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04699");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 100, (java.lang.CharSequence) "!", 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04700");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", charSequence1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04701");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04702");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 3, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04703");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 16, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04704");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04705");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "!", 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04706");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04707");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04708");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) 'a', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04709");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04710");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04711");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 1, charSequence3, 1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04712");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 10, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04713");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '#', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04714");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "i!", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04715");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04716");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "", (int) ' ', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04717");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (-1), (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04718");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "!", 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04719");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) ' ', (java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04720");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) '4', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04721");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) 'a', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04722");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04723");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "i!", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04724");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04725");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04726");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04727");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "!", 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04728");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04729");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04730");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "!", 2, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04731");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) -1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04732");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 100, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04733");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "", 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04734");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "i!", (int) (short) 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04735");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04736");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, charSequence3, (int) (short) 100, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04737");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04738");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "i!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04739");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04740");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04741");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 1, (java.lang.CharSequence) "i!", 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04742");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04743");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "hi!", 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04744");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04745");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04746");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04747");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "!", 2, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04748");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04749");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "i!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04750");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04751");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 3, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04752");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test04753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04753");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "!", (-1), (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04754");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04755");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "i!", (-1), (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04756");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "", 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04757");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04758");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04759");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) -1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04760");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04761");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 1, charSequence3, (int) (short) 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04762");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', charSequence3, 2, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04763");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04764");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) ' ', (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04765");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (-1), charSequence3, (int) '4', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04766");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "", 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04767");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "!", 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04768");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "!", 16, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04769");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 16, (java.lang.CharSequence) "i!", (int) (byte) 0, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04770");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (-1), (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04771");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04772");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04773");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 3, (java.lang.CharSequence) "i!", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04774");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 100, (java.lang.CharSequence) "hi!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04775");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04776");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04777");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04778");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) '4', (java.lang.CharSequence) "", 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04779");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04780");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04781");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 1, (java.lang.CharSequence) "i!", 16, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04782");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "i!", 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04783");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04784");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 1, (java.lang.CharSequence) "!", (int) (short) 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04785");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "", (int) (short) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04786");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "!", 2, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04787");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04788");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 1, (java.lang.CharSequence) "!", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04789");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04790");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) 'a', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04791");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04792");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '4', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04793");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04794");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04795");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '#', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04796");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "!", 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04797");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04798");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) 10, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04799");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04800");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04801");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 16, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04802");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 10, (java.lang.CharSequence) "!", (int) (byte) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04803");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "i!", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04804");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "i!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04805");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "i!", (int) (byte) 100, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04806");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04807");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04808");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04809");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04810");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04811");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "!", (int) (short) -1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04812");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) ' ', (java.lang.CharSequence) "i!", (int) (byte) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04813");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04814");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04815");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 1, (java.lang.CharSequence) "", (int) '#', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04816");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "i!", 16, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04817");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "i!", 3, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04818");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", 16, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04819");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, charSequence3, (int) 'a', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04820");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (byte) -1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04821");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 2, (java.lang.CharSequence) "hi!", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04822");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04823");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 3, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04824");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04825");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 1, (java.lang.CharSequence) "!", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04826");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, charSequence3, (int) (byte) 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04827");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04828");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) '#', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04829");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, (java.lang.CharSequence) "!", 3, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04830");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04831");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "i!", (int) (byte) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04832");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '4', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04833");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04834");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test04835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04835");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04836");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04837");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "", 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04838");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04839");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 100, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04840");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 100, (java.lang.CharSequence) "!", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04841");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04842");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04843");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 3, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04844");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04845");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (-1), (java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04846");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "!", (int) 'a', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04847");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "!", (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04848");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04849");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04850");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "", (int) (byte) -1, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04851");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04852");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 3, (java.lang.CharSequence) "!", 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04853");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "!", (int) 'a', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04854");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '#', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04855");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 10, charSequence3, (int) (byte) 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04856");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04857");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "", (int) '4', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04858");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04859");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, charSequence3, (int) (byte) -1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04860");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04861");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) 'a', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04862");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 100, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04863");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04864");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) 'a', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04865");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) (short) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04866");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04867");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04868");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04869");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04870");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04871");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) 'a', 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04872");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) -1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04873");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) (short) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04874");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04875");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04876");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "i!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04877");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04878");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04879");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04880");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04881");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 100, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04882");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04883");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', (java.lang.CharSequence) "hi!", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04884");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "!", 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04885");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04886");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) '4', (java.lang.CharSequence) "", 2, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04887");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04888");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04889");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '#', (java.lang.CharSequence) "", (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04890");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 2, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04891");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04892");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "hi!", (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04893");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04894");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04895");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04896");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04897");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04898");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04899");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04900");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04901");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04902");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "", (int) (byte) 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04903");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "!", 3, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04904");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04905");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04906");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "hi!", 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04907");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "i!", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04908");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 2, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04909");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 2, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04910");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04911");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04912");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 16, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04913");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', charSequence3, (-1), 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04914");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "hi!", 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04915");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04916");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04917");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 10, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04918");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04919");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04920");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04921");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04922");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04923");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "i!", 2, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04924");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "", 3, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04925");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04926");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04927");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '4', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04928");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "hi!", 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04929");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, (java.lang.CharSequence) "hi!", (int) (byte) 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04930");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "!", (int) (short) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04931");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "!", 3, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04932");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04933");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04934");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04935");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04936");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 1, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04937");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04938");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "!", 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04939");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04940");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) 'a', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04941");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04942");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "i!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04943");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04944");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (-1), 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04945");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "i!", (int) (byte) 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04946");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04947");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04948");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '4', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04949");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 10, (java.lang.CharSequence) "i!", 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04950");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) ' ', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04951");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 0, (java.lang.CharSequence) "i!", (int) (byte) 100, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04952");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04953");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04954");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "!", (-1), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04955");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04956");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (byte) -1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04957");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04958");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "i!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04959");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (-1), (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04960");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 10, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04961");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04962");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "i!", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04963");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04964");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04965");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04966");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "!", 3, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04967");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) '#', (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04968");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04969");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04970");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04971");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04972");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "i!", (int) ' ', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04973");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 10, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04974");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04975");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04976");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) '#', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04977");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04978");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "", (int) (byte) 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04979");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04980");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 16, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04981");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "!", (int) (short) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04982");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04983");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04984");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test04985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04985");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 0, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04986");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 3, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04987");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '4', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04988");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "hi!", 3, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04989");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04990");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04991");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04992");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04993");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04994");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 100, (java.lang.CharSequence) "hi!", (int) (short) 0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04995");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "!", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04996");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) ' ', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04997");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test04998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04998");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "", 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test04999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test04999");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test05000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest9.test05000");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "i!", (int) ' ', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }
}

