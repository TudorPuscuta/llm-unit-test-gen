package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSequenceUtilsRandoopTest25 {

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
    public void test12501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12501");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12502");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, charSequence3, (int) 'a', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12503");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12504");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, (java.lang.CharSequence) "i!", 3, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12505");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "i!", 16, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12506");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12507");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "", (int) (short) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12508");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 0, (java.lang.CharSequence) "i!", (int) (short) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12509");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "i!", 1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12510");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12511");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '#', (java.lang.CharSequence) "!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12512");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12513");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "", 2, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12514");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "!", (int) (byte) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12515");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 3, (java.lang.CharSequence) "!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12516");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12517");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 2, (java.lang.CharSequence) "!", (int) ' ', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12518");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "i!", (int) (short) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12519");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "!", (int) (short) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12520");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 10, (java.lang.CharSequence) "hi!", (-1), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12521");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12522");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12523");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12524");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 100, (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12525");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "!", (int) ' ', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12526");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 100, (java.lang.CharSequence) "", (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12527");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "", 2, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12528");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 1, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12529");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "i!", 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12530");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) (short) 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12531");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 100, (java.lang.CharSequence) "!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12532");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) '#', charSequence3, (int) ' ', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12533");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "", 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12534");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 10, (java.lang.CharSequence) "", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12535");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "i!", 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12536");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, charSequence3, (int) (byte) 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12537");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '#', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12538");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "i!", 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12539");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12540");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 16, charSequence3, (int) '4', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12541");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12542");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12543");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "hi!", 2, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12544");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "!", 3, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12545");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) 'a', 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12546");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 3, (java.lang.CharSequence) "hi!", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12547");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "i!", 16, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12548");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "", 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12549");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 10, (java.lang.CharSequence) "i!", 3, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12550");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "i!", (int) '#', (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12551");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '#', (java.lang.CharSequence) "!", 100, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12552");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 100, (java.lang.CharSequence) "", (int) (byte) 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12553");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12554");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 0, (java.lang.CharSequence) "!", 16, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12555");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "i!", 16, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12556");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "!", (int) (short) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12557");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12558");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) '4', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12559");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 10, (java.lang.CharSequence) "!", 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12560");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "hi!", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12561");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "!", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12562");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "i!", (int) '4', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12563");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12564");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (-1), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12565");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12566");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) '#', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12567");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) (short) -1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12568");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 10, (java.lang.CharSequence) "i!", 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12569");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "", 16, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12570");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 10, (java.lang.CharSequence) "hi!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12571");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "hi!", 3, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12572");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 100, (java.lang.CharSequence) "", 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12573");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "!", 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12574");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12575");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "hi!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12576");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12577");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "i!", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12578");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 100, (java.lang.CharSequence) "!", (-1), (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12579");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 3, (java.lang.CharSequence) "!", (int) (byte) -1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12580");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "hi!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12581");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) 'a', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12582");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "", (int) (byte) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12583");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12584");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "!", 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12585");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12586");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 3, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12587");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, charSequence3, (int) (byte) 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12588");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (-1), (java.lang.CharSequence) "hi!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12589");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12590");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "i!", (int) (byte) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12591");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12592");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) 100, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12593");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "i!", 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12594");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 1, (java.lang.CharSequence) "!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12595");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 100, (java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12596");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (-1), (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12597");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "hi!", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12598");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (-1), (java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12599");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (-1), (java.lang.CharSequence) "!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12600");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "!", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12601");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "i!", (int) (byte) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12602");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12603");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, charSequence3, (int) (byte) 1, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12604");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12605");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12606");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "hi!", (int) '4', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12607");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) ' ', (java.lang.CharSequence) "!", (int) (byte) 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12608");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12609");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "", (-1), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12610");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "hi!", (int) (byte) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12611");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12612");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (-1), (java.lang.CharSequence) "hi!", (int) 'a', 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12613");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', (java.lang.CharSequence) "!", 16, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12614");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "", (int) (short) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12615");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 10, (java.lang.CharSequence) "!", (int) (byte) -1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12616");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "i!", 3, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12617");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "", (-1), 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12618");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12619");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 10, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12620");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12621");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", (int) (short) 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12622");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "!", 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12623");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 3, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12624");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "!", (int) '4', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12625");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12626");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) '4', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12627");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12628");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "i!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12629");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "", 3, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12630");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12631");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) 1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12632");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12633");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "hi!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12634");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "!", 16, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12635");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "!", 3, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12636");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "i!", (int) (short) 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12637");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12638");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "!", (int) (short) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12639");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "i!", 16, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12640");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "", 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12641");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12642");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12643");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 1, (java.lang.CharSequence) "!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12644");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "", (int) (byte) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12645");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 10, (java.lang.CharSequence) "", 16, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12646");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12647");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) '#', 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12648");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "!", (int) (byte) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12649");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "i!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12650");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "", (int) (byte) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12651");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12652");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12653");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12654");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "i!", (int) (short) 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12655");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) 'a', (java.lang.CharSequence) "hi!", 3, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12656");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "i!", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12657");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12658");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "i!", 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12659");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (byte) 10, (java.lang.CharSequence) "i!", 2, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12660");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "!", (int) (short) -1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12661");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12662");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) (byte) 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12663");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '4', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12664");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12665");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "!", (int) (byte) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12666");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "i!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12667");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) ' ', (java.lang.CharSequence) "hi!", 16, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12668");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) (byte) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12669");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12670");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) '#', (java.lang.CharSequence) "i!", (int) (short) 0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12671");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, charSequence1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12672");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) ' ', charSequence3, (int) (byte) 100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12673");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "", 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12674");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "i!", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12675");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, charSequence3, (int) (byte) 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12676");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 100, (java.lang.CharSequence) "", (int) (short) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12677");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12678");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '#', (java.lang.CharSequence) "", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12679");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, (java.lang.CharSequence) "i!", 3, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12680");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "", (int) '#', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12681");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12682");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "i!", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12683");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 100, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12684");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12685");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12686");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "!", 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12687");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 1, (java.lang.CharSequence) "", 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12688");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "i!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12689");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "", 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12690");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "hi!", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12691");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (byte) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12692");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12693");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "hi!", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12694");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 100, (java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12695");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "hi!", (int) (short) 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12696");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "!", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12697");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12698");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 3, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12699");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "!", 3, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12700");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "hi!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12701");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12702");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12703");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "!", (int) (short) 1, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12704");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "!", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12705");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 1, (java.lang.CharSequence) "!", (-1), (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12706");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 1, (java.lang.CharSequence) "", 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12707");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 100, charSequence3, 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12708");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "!", (int) (byte) 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12709");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12710");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "", 16, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12711");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12712");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, (java.lang.CharSequence) "!", 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12713");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12714");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (short) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12715");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", 1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12716");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', (java.lang.CharSequence) "hi!", 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12717");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12718");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12719");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "hi!", 2, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12720");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "!", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12721");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '4', (java.lang.CharSequence) "i!", (-1), (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12722");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", 16, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12723");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 10, (java.lang.CharSequence) "", (int) '4', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12724");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) 0, (java.lang.CharSequence) "i!", 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12725");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12726");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 16, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12727");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, (java.lang.CharSequence) "i!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12728");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "!", (int) (short) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12729");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 1, charSequence3, 1, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12730");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12731");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), charSequence3, (int) (byte) 10, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12732");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, (java.lang.CharSequence) "hi!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12733");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "i!", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12734");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12735");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "!", 3, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12736");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 16, (java.lang.CharSequence) "!", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12737");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 16, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12738");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12739");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "i!", 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12740");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12741");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, charSequence1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12742");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) 'a', (java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12743");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) (byte) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12744");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "i!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12745");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 10, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12746");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 0, (java.lang.CharSequence) "", 16, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12747");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 16, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12748");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 3, (java.lang.CharSequence) "i!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12749");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12750");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "", 16, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12751");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12752");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12753");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "", (int) (short) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12754");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (short) -1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12755");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) '4', (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12756");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "i!", 3, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12757");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 3, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12758");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12759");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12760");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "hi!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12761");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 100, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12762");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", (-1), (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12763");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12764");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "hi!", 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12765");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "", 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12766");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "hi!", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12767");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) ' ', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12768");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "i!", (int) '4', 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12769");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12770");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '#', (java.lang.CharSequence) "i!", 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12771");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12772");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12773");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "!", 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12774");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 16, (java.lang.CharSequence) "!", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12775");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12776");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 2, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12777");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12778");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "!", (int) (short) -1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12779");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12780");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12781");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "!", 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12782");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 3, (java.lang.CharSequence) "hi!", 16, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12783");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 10, (java.lang.CharSequence) "hi!", (int) (short) 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12784");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, charSequence1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12785");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 10, (java.lang.CharSequence) "i!", 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12786");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12787");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (short) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12788");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "!", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12789");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 3, (java.lang.CharSequence) "", (int) '4', (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12790");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '4', (java.lang.CharSequence) "i!", 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12791");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "hi!", (-1), (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12792");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 3, (java.lang.CharSequence) "i!", (int) (short) 0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12793");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) 10, (java.lang.CharSequence) "i!", (int) (byte) 10, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12794");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 2, (java.lang.CharSequence) "hi!", 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12795");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (-1), (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12796");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12797");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 10, charSequence3, (int) '4', (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12798");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "i!", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12799");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "", 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12800");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 2, (java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12801");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (-1), (java.lang.CharSequence) "i!", 16, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12802");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "hi!", 3, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12803");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 1, (java.lang.CharSequence) "!", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12804");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "!", (int) (byte) 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12805");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 1, (java.lang.CharSequence) "hi!", 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12806");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "!", (int) (short) 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12807");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "", 16, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12808");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12809");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "!", 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12810");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "i!", 100, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12811");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) '4', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12812");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '#', (java.lang.CharSequence) "", (int) (short) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12813");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12814");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "hi!", 2, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12815");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 10, (java.lang.CharSequence) "", (int) ' ', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12816");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12817");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12818");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "!", (int) ' ', (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12819");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "!", (int) (byte) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12820");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12821");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (short) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12822");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12823");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "", (-1), 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12824");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "", 2, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12825");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '#', (java.lang.CharSequence) "", 100, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12826");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12827");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, (java.lang.CharSequence) "i!", (int) (short) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12828");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "hi!", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12829");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 0, (java.lang.CharSequence) "i!", 1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12830");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 10, (java.lang.CharSequence) "", 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12831");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (byte) 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12832");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 3, (java.lang.CharSequence) "hi!", (int) ' ', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12833");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12834");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12835");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "hi!", 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12836");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "", (-1), (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12837");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12838");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "!", 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12839");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12840");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12841");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12842");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "i!", 3, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12843");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12844");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12845");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12846");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "!", 16, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12847");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "!", (int) (short) 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12848");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12849");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "!", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12850");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, charSequence3, (int) (byte) 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12851");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "!", 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12852");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 100, (java.lang.CharSequence) "hi!", 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12853");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12854");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "!", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12855");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "hi!", 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12856");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12857");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) ' ', (java.lang.CharSequence) "!", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12858");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12859");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "hi!", (int) '#', (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12860");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 10, (java.lang.CharSequence) "", 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12861");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "hi!", (-1), (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12862");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "", (int) (byte) 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12863");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 10, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12864");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '#', (java.lang.CharSequence) "", 3, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12865");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12866");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "", (int) (short) 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12867");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 10, (java.lang.CharSequence) "hi!", 16, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12868");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12869");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12870");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 2, (java.lang.CharSequence) "hi!", (int) ' ', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12871");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12872");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12873");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "", 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12874");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "!", (int) (byte) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12875");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) ' ', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12876");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 10, (java.lang.CharSequence) "i!", (int) '4', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12877");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "", (-1), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12878");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "!", 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12879");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, (java.lang.CharSequence) "hi!", 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12880");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 1, (java.lang.CharSequence) "!", (int) (short) 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12881");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "", 3, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12882");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "!", (int) (short) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12883");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12884");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "!", (int) (short) 1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12885");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "i!", (int) '#', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12886");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (byte) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12887");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12888");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '#', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12889");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12890");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 2, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12891");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12892");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 100, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12893");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "i!", (int) '4', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12894");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) '4', (java.lang.CharSequence) "", (int) ' ', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12895");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "", (int) (byte) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12896");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 100, (java.lang.CharSequence) "!", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12897");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "", 2, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12898");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) '4', (java.lang.CharSequence) "i!", (int) (byte) 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12899");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "i!", (int) 'a', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12900");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) '#', (java.lang.CharSequence) "", (int) 'a', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12901");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (-1), (java.lang.CharSequence) "", 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12902");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12903");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "hi!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12904");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "!", 3, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12905");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12906");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 16, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12907");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 1, (java.lang.CharSequence) "", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12908");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "", 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12909");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12910");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '4', (java.lang.CharSequence) "i!", 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12911");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 16, (java.lang.CharSequence) "hi!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12912");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12913");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12914");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "", (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12915");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 1, (java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12916");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "!", (int) (byte) -1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12917");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12918");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) 'a', (java.lang.CharSequence) "hi!", (int) (short) 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12919");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12920");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12921");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "!", (int) '#', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12922");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 16, (java.lang.CharSequence) "hi!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12923");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "hi!", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12924");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12925");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 100, (java.lang.CharSequence) "", (int) (byte) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12926");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "hi!", (int) (short) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12927");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12928");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 1, (java.lang.CharSequence) "", (int) (short) -1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12929");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12930");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) (byte) 100, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12931");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12932");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 10, (java.lang.CharSequence) "!", 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12933");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "", (int) (byte) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12934");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "!", (int) (byte) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12935");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "!", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12936");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "!", (int) (byte) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12937");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 3, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12938");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 1, (java.lang.CharSequence) "hi!", 16, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12939");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 0, (java.lang.CharSequence) "!", 2, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12940");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 10, (java.lang.CharSequence) "!", (int) (short) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12941");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 1, (java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12942");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (byte) -1, (java.lang.CharSequence) "", 3, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12943");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 2, (java.lang.CharSequence) "i!", 100, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12944");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "!", (int) ' ', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12945");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 1, (java.lang.CharSequence) "!", 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12946");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "!", 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12947");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "i!", 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12948");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 0, (java.lang.CharSequence) "hi!", 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12949");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "i!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12950");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, charSequence3, (int) '4', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12951");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "i!", (int) ' ', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12952");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "hi!", 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12953");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '#', (java.lang.CharSequence) "i!", 3, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12954");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "i!", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12955");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12956");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '#', (java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12957");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "hi!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12958");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 16, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test12959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12959");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '4', (java.lang.CharSequence) "hi!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12960");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "!", (int) (short) 100, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12961");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 0, (java.lang.CharSequence) "", 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12962");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12963");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12964");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "i!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12965");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "hi!", 10, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12966");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) -1, (java.lang.CharSequence) "", (int) (byte) -1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12967");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (-1), (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12968");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 1, (java.lang.CharSequence) "i!", 2, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12969");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "", 3, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12970");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) -1, (java.lang.CharSequence) "", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12971");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12972");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "i!", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12973");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "!", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12974");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "!", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12975");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12976");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "i!", 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12977");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12978");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12979");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), charSequence3, (int) (byte) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12980");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12981");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "i!", (int) ' ', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12982");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "!", 1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12983");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "i!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12984");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 2, charSequence3, (int) '4', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12985");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12986");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "hi!", 2, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12987");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 100, (java.lang.CharSequence) "i!", 2, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12988");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (-1), (java.lang.CharSequence) "", 3, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12989");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "i!", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12990");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "i!", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test12991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12991");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "!", (int) (byte) 10, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12992");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 10, (java.lang.CharSequence) "", (int) (short) 10, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12993");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "!", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12994");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "", 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12995");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) 'a', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12996");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) '#', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12997");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '#', (java.lang.CharSequence) "", (int) '#', 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test12998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12998");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '#', charSequence3, (int) (short) 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test12999");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, charSequence3, (int) ' ', (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test13000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest25.test13000");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (-1), (java.lang.CharSequence) "!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }
}

