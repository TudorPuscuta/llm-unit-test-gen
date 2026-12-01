package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSequenceUtilsRandoopTest4 {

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
    public void test02001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02001");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 3, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02002");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02003");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02004");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02005");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02006");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) 'a', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02007");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02008");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02009");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02010");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02011");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 16, (java.lang.CharSequence) "i!", (-1), 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02012");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', charSequence3, (int) 'a', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02013");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02014");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02015");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02016");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02017");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02018");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02019");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (int) (byte) 10);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test02020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02020");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "i!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02021");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) (short) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02022");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02023");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02024");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) 'a', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02025");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02026");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02027");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02028");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02029");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 0, (java.lang.CharSequence) "", (int) (short) 1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02030");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02031");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02032");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02033");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02034");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02035");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 2, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02036");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02037");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 100, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02038");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02039");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) ' ', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02040");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02041");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02042");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02043");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02044");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02045");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) -1, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02046");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02047");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02048");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "", (int) 'a', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02049");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02050");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02051");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "!", (int) (byte) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02052");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02053");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02054");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 2, (java.lang.CharSequence) "", 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02055");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "hi!", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02056");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02057");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) 'a', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02058");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02059");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 3, (java.lang.CharSequence) "", (int) (byte) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02060");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02061");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 16, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02062");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02063");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02064");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 3, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02065");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "i!", (-1), (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02066");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, (java.lang.CharSequence) "", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02067");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02068");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02069");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02070");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02071");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02072");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02073");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 3, (java.lang.CharSequence) "hi!", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02074");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '#', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02075");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02076");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (-1), (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02077");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02078");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 0, (java.lang.CharSequence) "", 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02079");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02080");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02081");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02082");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '#', (java.lang.CharSequence) "i!", (int) '#', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02083");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02084");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02085");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02086");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) -1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02087");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "i!", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02088");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 16, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02089");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02090");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 16, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02091");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) (short) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02092");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02093");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "i!", (int) (short) 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02094");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02095");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 100, (java.lang.CharSequence) "", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02096");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02097");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02098");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02099");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02100");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "i!", (int) (byte) 10, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02101");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02102");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02103");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (-1), 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02104");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02105");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02106");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 2, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02107");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02108");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "i!", 2, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02109");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "i!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02110");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02111");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 2, (java.lang.CharSequence) "hi!", (int) (byte) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02112");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02113");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02114");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02115");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "hi!", 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02116");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02117");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "i!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02118");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02119");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 3, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02120");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02121");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "!", 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02122");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) -1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02123");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 16, (java.lang.CharSequence) "hi!", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02124");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02125");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02126");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02127");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) ' ', (java.lang.CharSequence) "", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02128");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02129");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "i!", (int) (short) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02130");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '#', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02131");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02132");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02133");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02134");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (-1), (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02135");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02136");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02137");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02138");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02139");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02140");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02141");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02142");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) '4', 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02143");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02144");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02145");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '4', (java.lang.CharSequence) "", (int) ' ', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02146");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02147");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 100, (java.lang.CharSequence) "hi!", 0, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02148");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02149");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02150");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 1, (java.lang.CharSequence) "", (int) (short) 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02151");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02152");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 16, charSequence3, (int) (short) 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02153");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (short) 1, (java.lang.CharSequence) "!", (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02154");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 100, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02155");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "i!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02156");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "!", (int) (byte) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02157");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 2, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02158");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02159");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '#', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02160");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02161");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02162");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 3, (java.lang.CharSequence) "", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02163");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02164");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) 'a', (java.lang.CharSequence) "", (int) (short) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02165");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "i!", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02166");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) '4', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02167");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02168");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02169");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02170");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02171");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02172");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02173");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 0, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02174");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 10, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02175");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) 'a', (java.lang.CharSequence) "", (int) 'a', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02176");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, 16);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test02177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02177");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "!", (int) 'a', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02178");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02179");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 2, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02180");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "i!", (int) (short) 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02181");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) 'a', (java.lang.CharSequence) "!", (int) '#', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02182");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '4', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02183");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "!", 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02184");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02185");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "!", 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02186");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02187");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02188");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (-1), (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02189");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02190");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02191");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02192");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02193");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02194");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 0, (java.lang.CharSequence) "", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02195");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02196");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02197");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02198");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02199");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '#', (java.lang.CharSequence) "hi!", (int) '#', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02200");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 16, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02201");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02202");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02203");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 16, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02204");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02205");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "", 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02206");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 3, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02207");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "", (int) ' ', (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02208");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02209");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02210");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "i!", 2, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02211");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 100, (java.lang.CharSequence) "!", 2, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02212");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02213");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02214");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 10, (java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02215");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02216");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02217");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "hi!", (int) '4', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02218");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "i!", (int) 'a', (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02219");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02220");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) 0, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02221");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02222");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02223");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "!", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02224");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02225");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02226");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) '4', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02227");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02228");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (byte) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02229");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02230");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 16, (java.lang.CharSequence) "i!", 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02231");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02232");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "i!", 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02233");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02234");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02235");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02236");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02237");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) 'a', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02238");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02239");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, charSequence1, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02240");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02241");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 1, (java.lang.CharSequence) "", (int) (short) -1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02242");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 10, (java.lang.CharSequence) "", 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02243");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "hi!", 16, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02244");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02245");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02246");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02247");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '#', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02248");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "!", 2, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02249");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02250");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 100, (java.lang.CharSequence) "i!", 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02251");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02252");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02253");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02254");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "i!", (-1), 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02255");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02256");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (-1), (java.lang.CharSequence) "!", (int) (short) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02257");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) 'a', (java.lang.CharSequence) "!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02258");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (-1), (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02259");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "i!", 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02260");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02261");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "hi!", (-1), (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02262");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02263");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02264");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02265");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (-1), (java.lang.CharSequence) "i!", 1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02266");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) -1, (java.lang.CharSequence) "", 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02267");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02268");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02269");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02270");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02271");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 100, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02272");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 2, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02273");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02274");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02275");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) 100, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02276");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02277");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02278");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 2, (java.lang.CharSequence) "i!", 2, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02279");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "hi!", (int) '4', (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02280");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02281");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02282");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, (java.lang.CharSequence) "hi!", 16, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02283");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02284");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 3, (java.lang.CharSequence) "i!", (int) (short) 10, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02285");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (int) ' ');
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test02286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02286");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 10, charSequence3, 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02287");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02288");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02289");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02290");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) ' ', (java.lang.CharSequence) "hi!", (int) (short) 0, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02291");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) -1, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02292");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02293");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02294");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 1, (java.lang.CharSequence) "!", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02295");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02296");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02297");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02298");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02299");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02300");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02301");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) (short) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02302");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02303");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 3, (java.lang.CharSequence) "hi!", 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02304");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 100, (java.lang.CharSequence) "", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02305");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02306");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02307");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) ' ', (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02308");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", charSequence1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02309");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02310");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02311");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 10, (java.lang.CharSequence) "i!", (int) 'a', 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02312");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, 3);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test02313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02313");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02314");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02315");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02316");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 10, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02317");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "i!", 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02318");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02319");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02320");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) ' ', (java.lang.CharSequence) "!", 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02321");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02322");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02323");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02324");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "", (int) (byte) 100, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02325");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "", 3, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02326");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02327");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 10, (java.lang.CharSequence) "", (int) 'a', 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02328");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (byte) -1, (java.lang.CharSequence) "hi!", 0, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02329");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) -1, (java.lang.CharSequence) "", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02330");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02331");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02332");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "!", (int) (byte) 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02333");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02334");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02335");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02336");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 100, (java.lang.CharSequence) "i!", 16, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02337");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02338");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02339");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "hi!", (int) '4', (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02340");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02341");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) '4', (java.lang.CharSequence) "i!", 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02342");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 100, (java.lang.CharSequence) "i!", (int) (short) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02343");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02344");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (-1), (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02345");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02346");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "!", (int) '4', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02347");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 3, (java.lang.CharSequence) "", (int) (short) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02348");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) '#', (java.lang.CharSequence) "", (int) ' ', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02349");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "!", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02350");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02351");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 2, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02352");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02353");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02354");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "i!", (int) '#', 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02355");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 2, (java.lang.CharSequence) "", (int) (byte) -1, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02356");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02357");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02358");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02359");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 0, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02360");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "hi!", 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02361");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02362");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02363");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) ' ', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02364");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02365");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 10, (java.lang.CharSequence) "", (int) (short) 100, 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02366");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02367");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02368");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, 2, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02369");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "", 16, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02370");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02371");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02372");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) '4', 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02373");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '4', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02374");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02375");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) '4', 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02376");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02377");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (byte) 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02378");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02379");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) '#', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02380");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) -1, (java.lang.CharSequence) "hi!", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02381");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02382");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02383");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02384");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02385");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02386");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02387");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (-1), (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02388");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 10, (java.lang.CharSequence) "!", 100, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02389");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (-1), (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02390");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) '4', (java.lang.CharSequence) "hi!", (-1), 16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02391");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02392");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 0, (java.lang.CharSequence) "hi!", 2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02393");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 100, (java.lang.CharSequence) "hi!", 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02394");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", charSequence1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02395");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02396");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "", 3, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02397");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02398");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "!", (-1), 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02399");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02400");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "i!", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02401");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02402");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 16, (java.lang.CharSequence) "!", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02403");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) 1, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02404");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) '4', (java.lang.CharSequence) "i!", (int) (short) 100, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02405");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) '#', (java.lang.CharSequence) "hi!", (int) (byte) 100, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02406");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02407");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02408");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (-1), 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02409");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02410");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02411");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02412");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02413");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 2, (java.lang.CharSequence) "!", (int) (byte) 10, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02414");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 2, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02415");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", charSequence1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02416");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "", (int) '#', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02417");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02418");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02419");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02420");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02421");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02422");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (-1), (java.lang.CharSequence) "i!", 3, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02423");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "i!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02424");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (-1), (java.lang.CharSequence) "", (int) (short) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02425");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02426");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02427");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02428");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02429");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) -1, (java.lang.CharSequence) "!", (int) (short) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02430");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02431");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02432");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02433");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 2, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02434");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02435");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02436");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02437");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "", (int) 'a', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02438");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02439");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "i!", (int) '4', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02440");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "hi!", (int) ' ', (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02441");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02442");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02443");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02444");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) 100, (java.lang.CharSequence) "", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02445");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "!", 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02446");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 2, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02447");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02448");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02449");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 3, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02450");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 100, (java.lang.CharSequence) "", 16, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02451");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02452");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, 1, (java.lang.CharSequence) "", (int) (byte) 0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02453");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02454");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "i!", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02455");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02456");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02457");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test02458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02458");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 0, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02459");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02460");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (-1), 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02461");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02462");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02463");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02464");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02465");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02466");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) ' ', (java.lang.CharSequence) "i!", (int) (byte) 1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02467");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02468");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02469");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02470");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 0, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02471");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02472");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "i!", (int) (short) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02473");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02474");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02475");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) -1, (java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02476");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (-1), (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02477");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02478");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02479");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 10, (java.lang.CharSequence) "i!", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02480");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test02481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02481");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (-1), (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02482");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02483");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02484");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 10, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02485");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (short) 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02486");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02487");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02488");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) '4', (java.lang.CharSequence) "hi!", 16, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02489");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 10, (java.lang.CharSequence) "!", (int) '4', (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02490");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02491");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, 0, (java.lang.CharSequence) "!", (int) (short) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02492");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02493");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test02494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02494");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02495");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, charSequence3, (int) '4', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02496");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02497");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test02498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02498");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test02499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02499");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 2, (java.lang.CharSequence) "!", (int) (short) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test02500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest4.test02500");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }
}

