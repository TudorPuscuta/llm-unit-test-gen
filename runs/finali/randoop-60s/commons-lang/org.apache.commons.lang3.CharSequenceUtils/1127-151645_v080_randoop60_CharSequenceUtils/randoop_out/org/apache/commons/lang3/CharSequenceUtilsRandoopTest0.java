package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CharSequenceUtilsRandoopTest0 {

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
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0001");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0002");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "", (int) (short) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0003");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0004");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0005");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0006");
        int int0 = org.apache.commons.lang3.CharSequenceUtils.TO_STRING_LIMIT;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 16 + "'", int0 == 16);
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0007");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [97, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0008");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0009");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", 16);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [16, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0010");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0011");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [1, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0012");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0013");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "", 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0014");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0015");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", (-1), 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0016");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0017");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "hi!" + "'", charSequence2, "hi!");
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0018");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0019");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) 'a', (java.lang.CharSequence) "hi!", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0020");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [97, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0021");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0022");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 0, (java.lang.CharSequence) "hi!", (int) (byte) 0, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0023");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0024");
        char[] charArray1 = org.apache.commons.lang3.CharSequenceUtils.toCharArray((java.lang.CharSequence) "");
        java.lang.Class<?> wildcardClass2 = charArray1.getClass();
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] {});
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0025");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0026");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0027");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 1, (java.lang.CharSequence) "hi!", (int) (short) 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0028");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, 100, (java.lang.CharSequence) "hi!", (int) (byte) -1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0029");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0030");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0031");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0032");
        org.apache.commons.lang3.CharSequenceUtils charSequenceUtils0 = new org.apache.commons.lang3.CharSequenceUtils();
        java.lang.Class<?> wildcardClass1 = charSequenceUtils0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0033");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0034");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0035");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 1, (java.lang.CharSequence) "", 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0036");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0037");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0038");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0039");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (short) 10, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0040");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0041");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0042");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) 'a', (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0043");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0044");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 0, (java.lang.CharSequence) "", (int) '#', (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0045");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0046");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "hi!", (int) (byte) 100, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0047");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0048");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '4', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0049");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0050");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0051");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 1, (java.lang.CharSequence) "hi!", (int) (short) 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0052");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0053");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 0, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0054");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0055");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0056");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0057");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0058");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0059");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0060");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0061");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 16, (java.lang.CharSequence) "", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0062");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0063");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0064");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0065");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0066");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) ' ', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0067");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0068");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0069");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0070");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", 1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!" + "'", charSequence2, "i!");
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0071");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0072");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "hi!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0073");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0074");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0075");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 3, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0076");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", charSequence1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0077");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "hi!", (int) ' ', 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0078");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0079");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) 'a', 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0080");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) 'a', 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0081");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0082");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "hi!", 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0083");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0084");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0085");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0086");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0087");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0088");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 16, (java.lang.CharSequence) "", 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0089");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (int) (short) 10);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0090");
        char[] charArray1 = org.apache.commons.lang3.CharSequenceUtils.toCharArray((java.lang.CharSequence) "hi!");
        java.lang.Class<?> wildcardClass2 = charArray1.getClass();
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] { 'h', 'i', '!' });
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0091");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 100, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0092");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 0, (java.lang.CharSequence) "", (int) (byte) -1, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0093");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0094");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0095");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!" + "'", charSequence2, "i!");
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0096");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0097");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0098");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0099");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!" + "'", charSequence2, "i!");
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0100");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0101");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) -1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0102");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0103");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0104");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0105");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0106");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0107");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) 'a', (java.lang.CharSequence) "", (int) (short) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0108");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0109");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0110");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 0, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0111");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 10, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0112");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0113");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) -1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0114");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "hi!", (int) (short) 1, 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0115");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0116");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) -1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0117");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0118");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0119");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 100, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0120");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) 1, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0121");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 16, (java.lang.CharSequence) "hi!", 16, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0122");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 10, (java.lang.CharSequence) "", (int) ' ', (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0123");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (int) (byte) 1);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0124");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0125");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0126");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [32, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0127");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", 1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "!" + "'", charSequence2, "!");
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0128");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0129");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", charSequence1, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0130");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0131");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0132");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (byte) 10, (java.lang.CharSequence) "", (int) (byte) 10, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0133");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 10, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0134");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0135");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0136");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0137");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 1, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0138");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (-1), (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0139");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0140");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0141");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0142");
        char[] charArray1 = org.apache.commons.lang3.CharSequenceUtils.toCharArray((java.lang.CharSequence) "i!");
        java.lang.Class<?> wildcardClass2 = charArray1.getClass();
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] { 'i', '!' });
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0143");
        java.lang.CharSequence charSequence0 = null;
        char[] charArray1 = org.apache.commons.lang3.CharSequenceUtils.toCharArray(charSequence0);
        java.lang.Class<?> wildcardClass2 = charArray1.getClass();
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] {});
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0144");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0145");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0146");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [35, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0147");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0148");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0149");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (-1), (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0150");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0151");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0152");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (-1), (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0153");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "hi!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0154");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0155");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0156");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0157");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0158");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0159");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0160");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0161");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0162");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) 'a', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0163");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0164");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "!" + "'", charSequence2, "!");
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0165");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0166");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0167");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, (int) (short) 100, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0168");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '4', (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0169");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0170");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0171");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) ' ', 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0172");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [35, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0173");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 1, (java.lang.CharSequence) "", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0174");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "i!", 16, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0175");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0176");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0177");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0178");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) 'a', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0179");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0180");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0181");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [32, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0182");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0183");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0184");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0185");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) 0, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0186");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0187");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0188");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0189");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0190");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0191");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0192");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) -1, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0193");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0194");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0195");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0196");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0197");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0198");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 2, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0199");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0200");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0201");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", 16);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [16, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0202");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [52, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0203");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 100, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0204");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "", (int) (short) 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0205");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0206");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "", (int) '#', (int) ' ');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0207");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [97, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0208");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 1, (java.lang.CharSequence) "", (int) (short) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0209");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0210");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", 3);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [3, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0211");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0212");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 0, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0213");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0214");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) 0, (java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0215");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0216");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 2, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0217");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "i!", (int) '#', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0218");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0219");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0220");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0221");
        char[] charArray1 = org.apache.commons.lang3.CharSequenceUtils.toCharArray((java.lang.CharSequence) "!");
        java.lang.Class<?> wildcardClass2 = charArray1.getClass();
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[] { '!' });
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0222");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 0, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0223");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0224");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) -1, (java.lang.CharSequence) "", 2, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0225");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 2, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0226");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 1, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0227");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0228");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) 'a', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0229");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [1, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0230");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 0, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0231");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [52, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0232");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0233");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [52, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0234");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0235");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 3, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0236");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0237");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0238");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0239");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) 'a', (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0240");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [52, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0241");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0242");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (int) (short) -1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0243");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", 1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0244");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 0, (java.lang.CharSequence) "i!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0245");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0246");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0247");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0248");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0249");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0250");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 100, (java.lang.CharSequence) "", (int) (byte) 1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0251");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", true, (int) (short) 100, (java.lang.CharSequence) "i!", (int) (byte) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0252");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) -1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0253");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0254");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0255");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 100, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0256");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0257");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (byte) 1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!" + "'", charSequence2, "i!");
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0258");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0259");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 10, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0260");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0261");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0262");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 2, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0263");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (-1), 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0264");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0265");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0266");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "", (int) (short) 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0267");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0268");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0269");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", 3);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "" + "'", charSequence2, "");
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0270");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0271");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) '#', (java.lang.CharSequence) "i!", 3, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0272");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0273");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0274");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0275");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0276");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "i!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0277");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0278");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0279");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '#', (java.lang.CharSequence) "", (int) (short) 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0280");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0281");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 3, (java.lang.CharSequence) "", (int) (byte) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0282");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "hi!", (int) (short) 10, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0283");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 16, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0284");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (byte) 100, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0285");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0286");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 2, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0287");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0288");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0289");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0290");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0291");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, true, 3, (java.lang.CharSequence) "!", (int) (byte) -1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0292");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0293");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 0, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0294");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) '#', (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0295");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0296");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0297");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0298");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (short) 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0299");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 3, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0300");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 0, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0301");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", charSequence1, 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0302");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) (short) 0, (java.lang.CharSequence) "i!", (int) 'a', (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0303");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (int) 'a');
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0304");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0305");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0306");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0307");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0308");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0309");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0310");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0311");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, (-1));
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0312");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0313");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0314");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) ' ', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0315");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 10, (java.lang.CharSequence) "i!", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0316");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0317");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0318");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [1, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0319");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0320");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "!", (int) (short) 1, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0321");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0322");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0323");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [100, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0324");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "", 2, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0325");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) '4', 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0326");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0327");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0328");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 1, (java.lang.CharSequence) "i!", (int) (short) 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0329");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (byte) 100, (java.lang.CharSequence) "!", (int) (byte) 1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0330");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0331");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0332");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0333");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "!", (-1), 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0334");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0335");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 100, (java.lang.CharSequence) "hi!", (int) (short) 10, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0336");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0337");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0338");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) 10, (java.lang.CharSequence) "hi!", (int) (byte) 100, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0339");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '#', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0340");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0341");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0342");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0343");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '4', 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0344");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 100, (java.lang.CharSequence) "i!", (int) '4', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0345");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 3, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0346");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0347");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0348");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0349");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 3, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0350");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 100, 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0351");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0352");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0353");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 0, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0354");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 3, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0355");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) 0, charSequence3, (int) (short) -1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0356");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", charSequence1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0357");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0358");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) -1, (java.lang.CharSequence) "!", (int) (byte) 10, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0359");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0360");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 100, (java.lang.CharSequence) "!", 10, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0361");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0362");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0363");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 10, (java.lang.CharSequence) "!", (int) (byte) -1, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0364");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0365");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0366");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0367");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0368");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0369");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0370");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0371");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) 'a', (java.lang.CharSequence) "", (int) (short) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0372");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 3, (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0373");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0374");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0375");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0376");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) '4', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0377");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '#', (java.lang.CharSequence) "i!", (int) (byte) 10, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0378");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", charSequence1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0379");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (byte) 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0380");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) '#', 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0381");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0382");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 3, (java.lang.CharSequence) "i!", 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0383");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, 1, (java.lang.CharSequence) "", 0, 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0384");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0385");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0386");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", 16);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [16, 2) out of bounds for length 2");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0387");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0388");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0389");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0390");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, 10, (java.lang.CharSequence) "hi!", (int) (byte) 1, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0391");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0392");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0393");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) ' ', (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0394");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0395");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 1, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0396");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0397");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0398");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 0, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0399");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0400");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", 10, (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0401");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0402");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0403");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", true, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (short) -1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0404");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", charSequence1, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0405");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) '4', (java.lang.CharSequence) "hi!", (int) (byte) 0, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0406");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0407");
        java.lang.CharSequence charSequence1 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", charSequence1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0408");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (short) 10, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0409");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (byte) 1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0410");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (int) (short) 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0411");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "hi!", (int) (short) 0, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0412");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, 0, (java.lang.CharSequence) "", (int) (byte) -1, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0413");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0414");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", 16, (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0415");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0416");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0417");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) ' ', (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0418");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (short) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "!" + "'", charSequence2, "!");
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0419");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0420");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [-1, 1) out of bounds for length 1");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0421");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "i!", 3);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0422");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (-1), (java.lang.CharSequence) "", (-1), (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0423");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 3 + "'", int3 == 3);
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0424");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0425");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 10, (java.lang.CharSequence) "i!", (int) 'a', (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0426");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 16, (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0427");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (byte) -1, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0428");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "!", 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0429");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 0, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0430");
        java.lang.CharSequence charSequence0 = null;
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence(charSequence0, 100);
        org.junit.Assert.assertNull(charSequence2);
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0431");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0432");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) (byte) 10, 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0433");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", 2, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0434");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0435");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 16, 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0436");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (byte) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0437");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, 0, (java.lang.CharSequence) "!", (int) 'a', 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0438");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", 2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0439");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0440");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 0, 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0441");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0442");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (byte) 100, (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0443");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf(charSequence0, (java.lang.CharSequence) "!", (int) '#');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0444");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "!", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0445");
        java.lang.CharSequence charSequence3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, charSequence3, (int) (byte) 100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"substring\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0446");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "", (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 0) out of bounds for length 0");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0447");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0448");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (java.lang.CharSequence) "i!", (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0449");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0450");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0451");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0452");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", (int) (short) -1, 16);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0453");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) '4', (java.lang.CharSequence) "hi!", 2, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0454");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0455");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", 3, 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0456");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "hi!", 1, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0457");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "i!" + "'", charSequence2, "i!");
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0458");
        java.lang.CharSequence charSequence0 = null;
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf(charSequence0, (java.lang.CharSequence) "", (int) 'a');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0459");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (short) 0, (java.lang.CharSequence) "", 100, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0460");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "hi!", (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0461");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (int) (byte) 0, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0462");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) 'a', (java.lang.CharSequence) "i!", 100, 16);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0463");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "hi!", 1, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0464");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) ' ', (java.lang.CharSequence) "hi!", (-1), (int) '#');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0465");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "hi!", (int) (byte) 0, 3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0466");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "i!", (int) (byte) 1);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "!" + "'", charSequence2, "!");
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0467");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", true, (int) (byte) 1, (java.lang.CharSequence) "", (int) (byte) 100, 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0468");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (byte) 0, (java.lang.CharSequence) "i!", 10, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0469");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (int) (short) 100, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0470");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "i!", false, (int) '4', (java.lang.CharSequence) "!", 3, (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0471");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "i!", 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0472");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0473");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) ' ');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0474");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) (short) 10, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0475");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) (byte) 0, (java.lang.CharSequence) "", (int) (byte) 10, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0476");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", 1, (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0477");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 100, (java.lang.CharSequence) "hi!", 3, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0478");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (short) 10, (java.lang.CharSequence) "!", (int) '#', (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0479");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, (int) (byte) -1, (java.lang.CharSequence) "!", (int) '4', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0480");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 3, (java.lang.CharSequence) "hi!", 10, (int) 'a');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0481");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 0, (java.lang.CharSequence) "i!", (-1), (int) (byte) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0482");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "", (java.lang.CharSequence) "hi!", (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0483");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) ' ', (java.lang.CharSequence) "i!", (int) (byte) 0, 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0484");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "!", (int) (short) 10, (int) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0485");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, (int) ' ', (java.lang.CharSequence) "!", 2, (int) (short) 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0486");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "hi!", (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.StringIndexOutOfBoundsException; message: Range [10, 3) out of bounds for length 3");
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0487");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "", (int) (byte) -1, (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0488");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "hi!", (int) '#', (int) (short) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0489");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "!", false, 10, (java.lang.CharSequence) "!", (int) (short) -1, (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0490");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) '4');
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0491");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", 100, (-1));
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0492");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "hi!", (int) (short) 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0493");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.lastIndexOf((java.lang.CharSequence) "i!", (int) '4', (int) (short) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0494");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "!", (java.lang.CharSequence) "i!", (int) (byte) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0495");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", true, (int) '4', (java.lang.CharSequence) "i!", (int) (short) 1, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0496");
        java.lang.CharSequence charSequence2 = org.apache.commons.lang3.CharSequenceUtils.subSequence((java.lang.CharSequence) "!", (int) (byte) 0);
        org.junit.Assert.assertEquals("'" + charSequence2 + "' != '" + "!" + "'", charSequence2, "!");
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0497");
        java.lang.CharSequence charSequence0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches(charSequence0, false, (int) (short) -1, (java.lang.CharSequence) "i!", (int) (short) 100, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.CharSequence.length()\" because \"cs\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0498");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "hi!", false, 0, (java.lang.CharSequence) "!", 100, 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0499");
        int int3 = org.apache.commons.lang3.CharSequenceUtils.indexOf((java.lang.CharSequence) "i!", (java.lang.CharSequence) "", 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "CharSequenceUtilsRandoopTest0.test0500");
        boolean boolean6 = org.apache.commons.lang3.CharSequenceUtils.regionMatches((java.lang.CharSequence) "", false, (int) (short) 0, (java.lang.CharSequence) "i!", (int) (byte) 0, (int) '4');
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }
}

