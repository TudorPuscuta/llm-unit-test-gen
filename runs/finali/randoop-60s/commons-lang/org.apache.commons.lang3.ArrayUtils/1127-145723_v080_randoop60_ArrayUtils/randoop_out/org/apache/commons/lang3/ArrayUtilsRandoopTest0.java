package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ArrayUtilsRandoopTest0 {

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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test001");
        double[] doubleArray0 = new double[] {};
        int[] intArray6 = new int[] { 10, ' ', (short) 1, (short) 100, 10 };
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAll(doubleArray0, intArray6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 10, 32, 1, 100, 10 });
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test002");
        char[] charArray0 = null;
        int int3 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray0, '4', 10);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test003");
        int[] intArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray2 = org.apache.commons.lang3.ArrayUtils.remove(intArray0, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 0, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test004");
        int int0 = org.apache.commons.lang3.ArrayUtils.SOFT_MAX_ARRAY_LENGTH;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2147483639 + "'", int0 == 2147483639);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test005");
        boolean[] booleanArray3 = new boolean[] { true, false, true };
        boolean[] booleanArray7 = new boolean[] { true, false, true };
        boolean[][] booleanArray8 = new boolean[][] { booleanArray3, booleanArray7 };
        boolean[][] booleanArray11 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray8, (int) '4', (int) (byte) 100);
        org.apache.commons.lang3.ArrayUtils.shift((java.lang.Object[]) booleanArray11, (int) (short) 10, (int) ' ', (int) (short) 0);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, false, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, false, true });
        org.junit.Assert.assertNotNull(booleanArray8);
        org.junit.Assert.assertNotNull(booleanArray11);
        org.junit.Assert.assertArrayEquals(booleanArray11, new boolean[][] {});
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test006");
        // The following exception was thrown during execution in test generation
        try {
            int int1 = org.apache.commons.lang3.ArrayUtils.getLength((java.lang.Object) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Argument is not an array");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test007");
        char[] charArray0 = null;
        org.apache.commons.lang3.ArrayUtils.shift(charArray0, 10, (-1), (int) (short) -1);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test008");
        java.lang.reflect.Type[] typeArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_TYPE_ARRAY;
        org.junit.Assert.assertNotNull(typeArray0);
        org.junit.Assert.assertArrayEquals(typeArray0, new java.lang.reflect.Type[] {});
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test009");
        long[] longArray5 = new long[] { (byte) 100, 10L, 1L, (byte) 10, (byte) 1 };
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray7 = org.apache.commons.lang3.ArrayUtils.remove(longArray5, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 35, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 100L, 10L, 1L, 10L, 1L });
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test010");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray0, (int) (short) -1, (int) (short) 1);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test011");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        int[] intArray13 = new int[] { (short) 100, 100, '4', (short) 1, ' ' };
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.removeAll(doubleArray7, intArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 100, 100, 52, 1, 32 });
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test012");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.Object[] objArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) strArray2);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(objArray4);
        org.junit.Assert.assertArrayEquals(objArray4, new java.lang.Object[] {});
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test013");
        long[] longArray0 = null;
        int int2 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray0, (long) (byte) -1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test014");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray5, byteArray11);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.insert((int) ' ', byteArray11, byteArray17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 32, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test015");
        org.apache.commons.lang3.ArrayUtils arrayUtils0 = new org.apache.commons.lang3.ArrayUtils();
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test016");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        byte[] byteArray18 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray24 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray18, byteArray24);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray10, byteArray18);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test017");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Object[] objArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) charArray3);
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(objArray5, (java.lang.Object) (short) -1, (int) (short) 1);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertArrayEquals(objArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{}");
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test018");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray14 = org.apache.commons.lang3.ArrayUtils.add(charArray11, (int) '4', '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 52, Length: 8");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test019");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray6);
        float[] floatArray16 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet19 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray16, (float) (short) 0, (int) (short) -1);
        float[] floatArray20 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray20, 10, (int) (short) 0);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray16, floatArray20);
        float[] floatArray26 = org.apache.commons.lang3.ArrayUtils.remove(floatArray16, 3);
        java.util.BitSet bitSet28 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray16, (float) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj29 = org.apache.commons.lang3.ArrayUtils.removeAt((java.lang.Object) boolean10, bitSet28);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Argument is not an array");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(floatArray16);
        org.junit.Assert.assertArrayEquals(floatArray16, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet19);
        org.junit.Assert.assertEquals(bitSet19.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray20);
        org.junit.Assert.assertArrayEquals(floatArray20, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(floatArray26);
        org.junit.Assert.assertArrayEquals(floatArray26, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet28);
        org.junit.Assert.assertEquals(bitSet28.toString(), "{2}");
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test020");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray5);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray5, 1, (int) (short) 100);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test021");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.contains(charArray4, '#');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test022");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray5);
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray5, 1.0f);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test023");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray14 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray6, (short) (byte) 100);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 1 });
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test024");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray13, (byte) 1);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 3 + "'", int15 == 3);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test025");
        java.lang.Character[][] charArray0 = new java.lang.Character[][] {};
        java.lang.Character[] charArray4 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray4);
        java.lang.Character[][] charArray6 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(charArray0, charArray5);
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new java.lang.Character[][] {});
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new java.lang.Character[][] {});
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test026");
        double[] doubleArray0 = new double[] {};
        boolean boolean2 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray0, 0.0d);
        int[] intArray8 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray10 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray8, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.removeAll(doubleArray0, intArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 35, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] { (-1), 35, (-1), 1 });
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test027");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray17 = org.apache.commons.lang3.ArrayUtils.add(longArray14, (int) '4', (long) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 52, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test028");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        org.apache.commons.lang3.ArrayUtils.shuffle(byteArray10);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
// flaky "1) test028(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) -1, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test029");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.add(byteArray4, (-1), (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: -1, Length: 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test030");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        java.lang.Number number3 = null;
        // The following exception was thrown during execution in test generation
        try {
            mutableInt1.setValue(number3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.lang.Number.intValue()\" because \"value\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test031");
        byte[] byteArray4 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean5 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray4);
        byte[] byteArray8 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray4, (int) (short) 0, 2147483639);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test032");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.clone(floatArray6);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test033");
        java.lang.reflect.Method[] methodArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_METHOD_ARRAY;
        org.junit.Assert.assertNotNull(methodArray0);
        org.junit.Assert.assertArrayEquals(methodArray0, new java.lang.reflect.Method[] {});
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test034");
        float[] floatArray0 = null;
        java.util.BitSet bitSet2 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray0, (float) (short) 0);
        org.junit.Assert.assertNotNull(bitSet2);
        org.junit.Assert.assertEquals(bitSet2.toString(), "{}");
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test035");
        java.lang.CharSequence[] charSequenceArray0 = null;
        java.lang.CharSequence charSequence3 = org.apache.commons.lang3.ArrayUtils.get(charSequenceArray0, (int) (byte) -1, (java.lang.CharSequence) "");
        org.junit.Assert.assertEquals("'" + charSequence3 + "' != '" + "" + "'", charSequence3, "");
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test036");
        java.lang.Short[][] shortArray0 = new java.lang.Short[][] {};
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(shortArray0);
        java.util.Random random2 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) shortArray0, random2);
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new java.lang.Short[][] {});
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test037");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        int[] intArray6 = null;
        int[] intArray12 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray14 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray12, (int) (short) 1);
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.containsAny(intArray6, intArray12);
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray16 = org.apache.commons.lang3.ArrayUtils.removeAll(longArray3, intArray12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 35, Length: 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test038");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray10 = org.apache.commons.lang3.ArrayUtils.add(intArray7, (int) (short) -1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: -1, Length: 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test039");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) strArray5, (int) (byte) 0, 0);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test040");
        boolean[] booleanArray6 = new boolean[] { false, true, true, true, false, true };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray6, true);
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, true, true, false, true });
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 2, 3, 5}");
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test041");
        java.lang.Object obj0 = null;
        org.apache.commons.lang3.mutable.MutableInt mutableInt2 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int3 = mutableInt2.intValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = org.apache.commons.lang3.ArrayUtils.isSameLength(obj0, (java.lang.Object) int3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Argument is not an array");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test042");
        byte[] byteArray0 = null;
        org.apache.commons.lang3.ArrayUtils.shift(byteArray0, 10, (int) (short) -1, (int) 'a');
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test043");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Object[] objArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) charArray3);
        java.lang.Character[] charArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Object[] objArray7 = null;
        java.lang.Short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.containsAny(objArray7, (java.lang.Object[]) shortArray8);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.containsAny((java.lang.Object[]) charArray6, objArray7);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertArrayEquals(objArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test044");
        int int0 = org.apache.commons.lang3.ArrayUtils.SAFE_MAX_ARRAY_LENGTH;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2147483639 + "'", int0 == 2147483639);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test045");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray6, (int) (byte) 0, (int) (byte) 0, 2147483639);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test046");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: For input string: \"hi!\"");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test047");
        long[] longArray1 = null;
        long[] longArray5 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray5, (int) (byte) 100);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.toObject(longArray5);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray5);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray5, (long) (short) 0);
        long[] longArray12 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 100, longArray1, longArray5);
        java.util.BitSet bitSet14 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray12, (long) 100);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 0L, 1L, 10L, 10L });
        org.junit.Assert.assertNull(longArray12);
        org.junit.Assert.assertNotNull(bitSet14);
        org.junit.Assert.assertEquals(bitSet14.toString(), "{}");
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test048");
        byte[] byteArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test049");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        mutableInt1.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number5 = mutableInt1.get();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertEquals("'" + number5 + "' != '" + (-1) + "'", number5, (-1));
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test050");
        java.lang.Object[] objArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_OBJECT_ARRAY;
        org.junit.Assert.assertNotNull(objArray0);
        org.junit.Assert.assertArrayEquals(objArray0, new java.lang.Object[] {});
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test051");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isSorted(floatArray0);
        java.util.BitSet bitSet3 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray0, (float) 10L);
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray0);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(bitSet3);
        org.junit.Assert.assertEquals(bitSet3.toString(), "{}");
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test052");
        short[] shortArray0 = null;
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray0);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test053");
        byte[] byteArray0 = null;
        org.apache.commons.lang3.ArrayUtils.swap(byteArray0, (int) (short) 0, 5);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test054");
        java.lang.Boolean[] booleanArray4 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, true, 5);
        org.junit.Assert.assertNotNull(booleanArray4);
        org.junit.Assert.assertArrayEquals(booleanArray4, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test055");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        int int2 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray0, 100.0f);
        float[] floatArray4 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(floatArray0, (float) 5);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertNotNull(floatArray4);
        org.junit.Assert.assertArrayEquals(floatArray4, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test056");
        short[] shortArray0 = null;
        int int3 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray0, (short) (byte) 0, (int) (byte) -1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test057");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt11 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray13 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray14 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray13;
        numberMutableArray14[0] = mutableInt1;
        numberMutableArray14[1] = mutableInt3;
        numberMutableArray14[2] = mutableInt6;
        numberMutableArray14[3] = mutableInt9;
        numberMutableArray14[4] = mutableInt11;
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray14, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt26);
        int int30 = mutableInt26.getAndAdd(10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertNotNull(mutableArray13);
        org.junit.Assert.assertNotNull(numberMutableArray14);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray28);
        org.junit.Assert.assertArrayEquals(numberMutableArray28, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test058");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) strArray3);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test059");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray6);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test060");
        byte[] byteArray1 = new byte[] { (byte) -1 };
        byte[] byteArray3 = org.apache.commons.lang3.ArrayUtils.add(byteArray1, (byte) 0);
        int int6 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray1, (byte) 10, (int) (byte) 10);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test061");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        int int20 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray16, '4', (int) 'a');
        java.util.BitSet bitSet23 = org.apache.commons.lang3.ArrayUtils.indexesOf(charArray16, '#', (int) ' ');
        org.junit.Assert.assertNotNull(charArray5);
// flaky "1) test061(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "1) test061(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(bitSet23);
        org.junit.Assert.assertEquals(bitSet23.toString(), "{}");
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test062");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        org.apache.commons.lang3.ArrayUtils.reverse(charArray5);
        int int20 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray5, '4');
        int int21 = org.apache.commons.lang3.ArrayUtils.getDimensions((java.lang.Object) '4');
        org.junit.Assert.assertNotNull(charArray5);
// flaky "2) test062(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', '#', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "2) test062(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '#', '4' });
// flaky "1) test062(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test063");
        java.lang.reflect.Field[] fieldArray0 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray1 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray2 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray3 = new java.lang.reflect.Field[][] { fieldArray0, fieldArray1, fieldArray2 };
        java.lang.reflect.Field[] fieldArray5 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray6 = org.apache.commons.lang3.ArrayUtils.add(fieldArray3, (int) (byte) 1, fieldArray5);
        java.util.Random random7 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) fieldArray6, random7);
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray1);
        org.junit.Assert.assertArrayEquals(fieldArray1, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray3);
        org.junit.Assert.assertNotNull(fieldArray5);
        org.junit.Assert.assertArrayEquals(fieldArray5, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray6);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test064");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray7);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test065");
        java.lang.Character[] charArray3 = new java.lang.Character[] { '4', '#', 'a' };
        java.lang.Character[][] charArray4 = new java.lang.Character[][] { charArray3 };
        java.lang.Character[] charArray11 = new java.lang.Character[] { 'a', ' ', '4', '#', 'a' };
        java.lang.Character[] charArray17 = new java.lang.Character[] { 'a', ' ', '4', '#', 'a' };
        java.lang.Character[] charArray23 = new java.lang.Character[] { 'a', ' ', '4', '#', 'a' };
        java.lang.Character[] charArray29 = new java.lang.Character[] { 'a', ' ', '4', '#', 'a' };
        java.lang.Character[][] charArray30 = new java.lang.Character[][] { charArray11, charArray17, charArray23, charArray29 };
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Character[][] charArray33 = org.apache.commons.lang3.ArrayUtils.arraycopy(charArray4, (int) (short) 0, charArray30, (int) '#', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: arraycopy: last source index 2 out of bounds for object array[1]");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new java.lang.Character[] { 'a', ' ', '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new java.lang.Character[] { 'a', ' ', '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray23);
        org.junit.Assert.assertArrayEquals(charArray23, new java.lang.Character[] { 'a', ' ', '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new java.lang.Character[] { 'a', ' ', '4', '#', 'a' });
        org.junit.Assert.assertNotNull(charArray30);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test066");
        int int0 = org.apache.commons.lang3.ArrayUtils.INDEX_NOT_FOUND;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + (-1) + "'", int0 == (-1));
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test067");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        int int14 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray11, 'a', (int) 'a');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test068");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray15);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test069");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray10);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray10, 100, (int) (short) 10, (int) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.remove(byteArray10, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: -1, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test070");
        long[] longArray1 = null;
        long[] longArray5 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray5, (int) (byte) 100);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray5);
        long[] longArray9 = org.apache.commons.lang3.ArrayUtils.insert((int) 'a', longArray1, longArray5);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray1);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNull(longArray9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test071");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray11, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray13, (double) (-1L));
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new double[] { 97.0d, (-1.0d), (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 97.0d, 100.0d }, 1.0E-15);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test072");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        org.apache.commons.lang3.ArrayUtils.swap(longArray3, 5, 5);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test073");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        mutableInt1.setValue((java.lang.Number) (byte) -1);
        java.lang.Integer int5 = mutableInt1.getValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test074");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int10 = mutableInt9.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt14 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray16 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray17 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray16;
        numberMutableArray17[0] = mutableInt4;
        numberMutableArray17[1] = mutableInt6;
        numberMutableArray17[2] = mutableInt9;
        numberMutableArray17[3] = mutableInt12;
        numberMutableArray17[4] = mutableInt14;
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int30 = mutableInt29.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray17, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt29);
        int int32 = mutableInt1.compareTo(mutableInt29);
        int int34 = mutableInt1.getAndAdd((java.lang.Number) 10);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(mutableArray16);
        org.junit.Assert.assertNotNull(numberMutableArray17);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray31);
        org.junit.Assert.assertArrayEquals(numberMutableArray31, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 1 + "'", int34 == 1);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test075");
        int[] intArray0 = null;
        int[] intArray6 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray8 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray6, (int) (short) 1);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.containsAny(intArray0, intArray6);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isSorted(intArray0);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test076");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray9, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test077");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt11 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray13 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray14 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray13;
        numberMutableArray14[0] = mutableInt1;
        numberMutableArray14[1] = mutableInt3;
        numberMutableArray14[2] = mutableInt6;
        numberMutableArray14[3] = mutableInt9;
        numberMutableArray14[4] = mutableInt11;
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray14, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt26);
        byte byte29 = mutableInt26.byteValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertNotNull(mutableArray13);
        org.junit.Assert.assertNotNull(numberMutableArray14);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray28);
        org.junit.Assert.assertArrayEquals(numberMutableArray28, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + byte29 + "' != '" + (byte) 1 + "'", byte29 == (byte) 1);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test078");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray8);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test079");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.shuffle(doubleArray8);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
// flaky "3) test079(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 0.0d, 10.0d, 100.0d, 10.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test080");
        long[] longArray0 = null;
        long[] longArray4 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 100);
        java.lang.Long[] longArray7 = org.apache.commons.lang3.ArrayUtils.toObject(longArray4);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray4);
        long[] longArray10 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray4, 1L);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.addAll(longArray0, longArray10);
        long[] longArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray0, (long) 4);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 10L, 10L });
        org.junit.Assert.assertNull(longArray13);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test081");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt1.decrement();
        mutableInt1.decrement();
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test082");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, true);
        java.lang.Boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray11);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray12);
        org.junit.Assert.assertArrayEquals(booleanArray12, new java.lang.Boolean[] { false });
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test083");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(charArray17);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "4) test083(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '4', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "3) test083(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '4', '#' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test084");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        java.util.BitSet bitSet26 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray23, (double) 0L, 0.0d);
        int int29 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray23, (double) (-1L), (int) '4');
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet26);
        org.junit.Assert.assertEquals(bitSet26.toString(), "{2}");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 9 + "'", int29 == 9);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test085");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        java.lang.Class<?> wildcardClass9 = charSequenceArray7.getClass();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.lang.String[] strArray12 = new java.lang.String[] {};
        java.lang.String[] strArray13 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray11, strArray12);
        java.lang.String[] strArray14 = null;
        java.lang.String[] strArray15 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray12, strArray14);
        java.lang.CharSequence[] charSequenceArray17 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray18 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray12, charSequenceArray17);
        java.lang.Class<?> wildcardClass19 = charSequenceArray17.getClass();
        java.lang.reflect.Type[] typeArray20 = new java.lang.reflect.Type[] { wildcardClass9, wildcardClass19 };
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.lang.String[] strArray23 = new java.lang.String[] {};
        java.lang.String[] strArray24 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray22, strArray23);
        java.lang.String[] strArray25 = null;
        java.lang.String[] strArray26 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray23, strArray25);
        java.lang.CharSequence[] charSequenceArray28 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray29 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray23, charSequenceArray28);
        java.lang.Class<?> wildcardClass30 = charSequenceArray28.getClass();
        java.lang.reflect.Type[] typeArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray20, (java.lang.reflect.Type) wildcardClass30);
        java.lang.reflect.Type[] typeArray34 = org.apache.commons.lang3.ArrayUtils.subarray(typeArray31, (int) (byte) 1, 3);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray17);
        org.junit.Assert.assertNotNull(charSequenceArray18);
        org.junit.Assert.assertArrayEquals(charSequenceArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertNotNull(typeArray20);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray28);
        org.junit.Assert.assertNotNull(charSequenceArray29);
        org.junit.Assert.assertArrayEquals(charSequenceArray29, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(typeArray31);
        org.junit.Assert.assertArrayEquals(typeArray31, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(typeArray34);
        org.junit.Assert.assertArrayEquals(typeArray34, new java.lang.reflect.Type[] {});
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test086");
        short[] shortArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test087");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray7, (double) ' ');
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray7, (double) '4');
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test088");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, true, (int) '4');
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray1, (int) ' ', 10, (int) (byte) 100);
        boolean[][] booleanArray10 = new boolean[][] {};
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray10);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray11);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray12);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray1, booleanArray12);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertArrayEquals(booleanArray10, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] {});
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test089");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray6, (int) 'a', 1, (int) '4');
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test090");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Object[] objArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) charArray3);
        org.apache.commons.lang3.ArrayUtils.reverse(objArray5, 0, (int) (byte) 10);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertArrayEquals(objArray5, new java.lang.Character[] { ' ', ' ', ' ' });
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test091");
        short[] shortArray0 = null;
        short[] shortArray2 = org.apache.commons.lang3.ArrayUtils.add(shortArray0, (short) (byte) 0);
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) 0 });
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test092");
        int[] intArray6 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray8 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray6, (int) (short) 1);
        int[] intArray15 = new int[] { (byte) 100, (byte) 0, (short) 100, 2147483639, (short) 1, (byte) 1 };
        int[][] intArray16 = new int[][] { intArray15 };
        int[] intArray18 = new int[] { (short) 10 };
        java.util.Random random19 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray18, random19);
        int[][] intArray21 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray16, intArray18);
        int[] intArray23 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray18, (int) '#');
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray24 = org.apache.commons.lang3.ArrayUtils.insert((int) '#', intArray6, intArray23);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 35, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new int[] { 100, 0, 100, 2147483639, 1, 1 });
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new int[] { 10 });
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test093");
        char[] charArray0 = null;
        org.apache.commons.lang3.ArrayUtils.swap(charArray0, 10, (int) (short) 10);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test094");
        java.lang.Boolean[] booleanArray4 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        java.lang.String str7 = org.apache.commons.lang3.ArrayUtils.toString((java.lang.Object) booleanArray4, "hi!");
        org.junit.Assert.assertNotNull(booleanArray4);
        org.junit.Assert.assertArrayEquals(booleanArray4, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, true });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "{false,true,false,true}" + "'", str7, "{false,true,false,true}");
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test095");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.add(booleanArray6, false);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, true, true, false, true, false });
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test096");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray6);
        org.apache.commons.lang3.ArrayUtils.swap(shortArray6, (int) (byte) -1, (int) '#');
        org.junit.Assert.assertNotNull(shortArray6);
// flaky "5) test096(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 10, (short) 1, (short) 100, (short) 1, (short) -1, (short) -1 });
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test097");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray14, (long) 1);
        long[] longArray20 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, (int) (byte) 100);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray20, (long) (byte) 1);
        long[] longArray28 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray28, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray28);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 10);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray14, longArray31);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 5, 3, 5);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] {});
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test098");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        float[] floatArray12 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray6, (float) (-1));
        // The following exception was thrown during execution in test generation
        try {
            float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.add(floatArray12, (int) (byte) 100, (float) 5);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 7");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray12);
        org.junit.Assert.assertArrayEquals(floatArray12, new float[] { (-1.0f), 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test099");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        java.lang.Class<?> wildcardClass9 = charSequenceArray7.getClass();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.lang.String[] strArray12 = new java.lang.String[] {};
        java.lang.String[] strArray13 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray11, strArray12);
        java.lang.String[] strArray14 = null;
        java.lang.String[] strArray15 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray12, strArray14);
        java.lang.CharSequence[] charSequenceArray17 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray18 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray12, charSequenceArray17);
        java.lang.Class<?> wildcardClass19 = charSequenceArray17.getClass();
        java.lang.reflect.Type[] typeArray20 = new java.lang.reflect.Type[] { wildcardClass9, wildcardClass19 };
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.lang.String[] strArray23 = new java.lang.String[] {};
        java.lang.String[] strArray24 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray22, strArray23);
        java.lang.String[] strArray25 = null;
        java.lang.String[] strArray26 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray23, strArray25);
        java.lang.CharSequence[] charSequenceArray28 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray29 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray23, charSequenceArray28);
        java.lang.Class<?> wildcardClass30 = charSequenceArray28.getClass();
        java.lang.reflect.Type[] typeArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray20, (java.lang.reflect.Type) wildcardClass30);
        java.lang.String[] strArray33 = new java.lang.String[] { "" };
        java.lang.String[] strArray34 = new java.lang.String[] {};
        java.lang.String[] strArray35 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray33, strArray34);
        java.lang.String[] strArray36 = null;
        java.lang.String[] strArray37 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray34, strArray36);
        java.lang.CharSequence[] charSequenceArray39 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray40 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray34, charSequenceArray39);
        java.lang.Class<?> wildcardClass41 = charSequenceArray39.getClass();
        java.lang.String[] strArray43 = new java.lang.String[] { "" };
        java.lang.String[] strArray44 = new java.lang.String[] {};
        java.lang.String[] strArray45 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray43, strArray44);
        java.lang.String[] strArray46 = null;
        java.lang.String[] strArray47 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray44, strArray46);
        java.lang.CharSequence[] charSequenceArray49 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray50 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray44, charSequenceArray49);
        java.lang.Class<?> wildcardClass51 = charSequenceArray49.getClass();
        java.lang.Class[] classArray53 = new java.lang.Class[3];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray54 = (java.lang.Class<?>[]) classArray53;
        wildcardClassArray54[0] = wildcardClass30;
        wildcardClassArray54[1] = wildcardClass41;
        wildcardClassArray54[2] = wildcardClass51;
        java.lang.Class<?>[] wildcardClassArray61 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(wildcardClassArray54);
        float[] floatArray67 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet70 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray67, (float) (short) 0, (int) (short) -1);
        float[] floatArray71 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray71, 10, (int) (short) 0);
        boolean boolean75 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray67, floatArray71);
        float[] floatArray77 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray67, (float) 2147483639);
        int int79 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) wildcardClassArray61, (java.lang.Object) floatArray67, 100);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray17);
        org.junit.Assert.assertNotNull(charSequenceArray18);
        org.junit.Assert.assertArrayEquals(charSequenceArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertNotNull(typeArray20);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray28);
        org.junit.Assert.assertNotNull(charSequenceArray29);
        org.junit.Assert.assertArrayEquals(charSequenceArray29, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(typeArray31);
        org.junit.Assert.assertArrayEquals(typeArray31, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertArrayEquals(strArray34, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray39);
        org.junit.Assert.assertNotNull(charSequenceArray40);
        org.junit.Assert.assertArrayEquals(charSequenceArray40, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass41);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray47);
        org.junit.Assert.assertArrayEquals(strArray47, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray49);
        org.junit.Assert.assertNotNull(charSequenceArray50);
        org.junit.Assert.assertArrayEquals(charSequenceArray50, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass51);
        org.junit.Assert.assertNotNull(classArray53);
        org.junit.Assert.assertArrayEquals(classArray53, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray54);
        org.junit.Assert.assertArrayEquals(wildcardClassArray54, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray61);
        org.junit.Assert.assertArrayEquals(wildcardClassArray61, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(floatArray67);
        org.junit.Assert.assertArrayEquals(floatArray67, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet70);
        org.junit.Assert.assertEquals(bitSet70.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray71);
        org.junit.Assert.assertArrayEquals(floatArray71, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(floatArray77);
        org.junit.Assert.assertArrayEquals(floatArray77, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + (-1) + "'", int79 == (-1));
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test100");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray13 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray20 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray27 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[][] doubleArray28 = new java.lang.Double[][] { doubleArray6, doubleArray13, doubleArray20, doubleArray27 };
        java.lang.Double[] doubleArray36 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray38 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray36, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray36, 4, (int) (short) 0);
        java.lang.Double[] doubleArray42 = org.apache.commons.lang3.ArrayUtils.get(doubleArray28, (int) '#', doubleArray36);
        int int43 = org.apache.commons.lang3.ArrayUtils.getDimensions((java.lang.Object) doubleArray42);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray27);
        org.junit.Assert.assertArrayEquals(doubleArray27, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertArrayEquals(doubleArray38, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 1 + "'", int43 == 1);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test101");
        int[] intArray5 = new int[] { 2, (short) -1, (byte) 100, (short) -1, 1 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(intArray5);
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.clone(intArray5);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { 2, (-1), 100, (-1), 1 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 2, (-1), 100, (-1), 1 });
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test102");
        double[] doubleArray7 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray7, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray17 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray19 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray17, (double) 10L);
        double[] doubleArray20 = new double[] {};
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray20, 0.0d);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray17, doubleArray20);
        double[] doubleArray24 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray7, doubleArray17);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isSameType((java.lang.Object) 100.0d, (java.lang.Object) doubleArray17);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray24);
        org.junit.Assert.assertArrayEquals(doubleArray24, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test103");
        java.lang.String[] strArray5 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[] strArray11 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[][] strArray12 = new java.lang.String[][] { strArray5, strArray11 };
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.lang.String[] strArray15 = new java.lang.String[] {};
        java.lang.String[] strArray16 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray14, strArray15);
        java.lang.String[] strArray17 = null;
        java.lang.String[] strArray18 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray15, strArray17);
        java.lang.CharSequence[] charSequenceArray20 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray21 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray15, charSequenceArray20);
        java.lang.String[][] strArray22 = org.apache.commons.lang3.ArrayUtils.add(strArray12, strArray15);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray20);
        org.junit.Assert.assertNotNull(charSequenceArray21);
        org.junit.Assert.assertArrayEquals(charSequenceArray21, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray22);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test104");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray17, '4');
        char[] charArray23 = org.apache.commons.lang3.ArrayUtils.add(charArray17, (int) (byte) 1, ' ');
        org.apache.commons.lang3.ArrayUtils.shift(charArray17, (int) (byte) 0, 6, 4);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "6) test104(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "2) test104(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', 'a', ' ', '#', '4' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(charArray20);
// flaky "2) test104(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray20, new char[] { ' ', 'a', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray23);
// flaky "1) test104(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray23, new char[] { '4', ' ', ' ', 'a', ' ', '#' });
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test105");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray11, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray11, 10.0d);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new double[] { 97.0d, (-1.0d), (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test106");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray8 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray8);
        int int12 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray9, false, (int) ' ');
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray9, true);
        boolean[] booleanArray15 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray2, booleanArray9);
        java.util.BitSet bitSet18 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray15, true, 2147483639);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 3 + "'", int12 == 3);
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(bitSet18);
        org.junit.Assert.assertEquals(bitSet18.toString(), "{}");
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test107");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        mutableInt1.subtract((java.lang.Number) 6);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test108");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int10 = mutableInt9.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt14 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray16 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray17 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray16;
        numberMutableArray17[0] = mutableInt4;
        numberMutableArray17[1] = mutableInt6;
        numberMutableArray17[2] = mutableInt9;
        numberMutableArray17[3] = mutableInt12;
        numberMutableArray17[4] = mutableInt14;
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int30 = mutableInt29.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray17, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt29);
        int int32 = mutableInt1.compareTo(mutableInt29);
        int int34 = mutableInt29.addAndGet(5);
        byte byte35 = mutableInt29.byteValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(mutableArray16);
        org.junit.Assert.assertNotNull(numberMutableArray17);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray31);
        org.junit.Assert.assertArrayEquals(numberMutableArray31, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 6 + "'", int34 == 6);
        org.junit.Assert.assertTrue("'" + byte35 + "' != '" + (byte) 6 + "'", byte35 == (byte) 6);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test109");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            int int18 = org.apache.commons.lang3.ArrayUtils.getLength((java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Argument is not an array");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test110");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        int int2 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray0, 100.0f);
        int int4 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray0, 10.0f);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test111");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray5, (int) '#', (int) (byte) -1);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test112");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray17, '4');
        java.util.BitSet bitSet23 = org.apache.commons.lang3.ArrayUtils.indexesOf(charArray20, '#', (int) (short) -1);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "4) test112(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', '#', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "3) test112(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', '#', ' ' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(charArray20);
// flaky "2) test112(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray20, new char[] { ' ', 'a', '#', ' ' });
        org.junit.Assert.assertNotNull(bitSet23);
        org.junit.Assert.assertEquals(bitSet23.toString(), "{2}");
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test113");
        java.lang.reflect.Field[] fieldArray0 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray1 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray2 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray3 = new java.lang.reflect.Field[][] { fieldArray0, fieldArray1, fieldArray2 };
        java.lang.reflect.Field[] fieldArray5 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray6 = org.apache.commons.lang3.ArrayUtils.add(fieldArray3, (int) (byte) 1, fieldArray5);
        java.lang.Short[][] shortArray7 = new java.lang.Short[][] {};
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(shortArray7);
        java.lang.Object[][] objArray9 = org.apache.commons.lang3.ArrayUtils.nullTo((java.lang.Object[][]) fieldArray6, (java.lang.Object[][]) shortArray7);
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) objArray9, random10);
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray1);
        org.junit.Assert.assertArrayEquals(fieldArray1, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray3);
        org.junit.Assert.assertNotNull(fieldArray5);
        org.junit.Assert.assertArrayEquals(fieldArray5, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray6);
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new java.lang.Short[][] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(objArray9);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test114");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        mutableInt1.add((java.lang.Number) 100.0d);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test115");
        float[] floatArray0 = null;
        float[] floatArray6 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (short) 0, (int) (short) -1);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray10, 10, (int) (short) 0);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray6, floatArray10);
        float[] floatArray16 = org.apache.commons.lang3.ArrayUtils.remove(floatArray6, 3);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray6, 0, (int) (short) -1, 10);
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray0, floatArray6);
        java.lang.String str23 = org.apache.commons.lang3.ArrayUtils.toString((java.lang.Object) floatArray0, "");
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(floatArray16);
        org.junit.Assert.assertArrayEquals(floatArray16, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test116");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray3, (long) 1, 100);
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3, random10);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test117");
        java.lang.Character[] charArray0 = new java.lang.Character[] {};
        java.lang.Character[] charArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray0);
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new java.lang.Character[] {});
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new java.lang.Character[] {});
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test118");
        short[] shortArray7 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray7, (int) '#', 1);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray7);
        int int14 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray7, (short) (byte) 1, (int) (byte) 0);
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray7, (int) (byte) -1, (int) (short) 0);
        short[] shortArray24 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray24, (int) '#', 1);
        short[] shortArray30 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray24, (int) 'a', (int) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray31 = org.apache.commons.lang3.ArrayUtils.insert(10, shortArray7, shortArray24);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(shortArray24);
        org.junit.Assert.assertArrayEquals(shortArray24, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] {});
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test119");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isEmpty(charArray17);
        int int21 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray17, '4', 4);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(charArray17);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "5) test119(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "4) test119(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', ' ', '4' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
// flaky "3) test119(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test120");
        int[] intArray1 = new int[] { (short) 10 };
        java.util.Random random2 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray1, random2);
        int[] intArray5 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray1, (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.swap(intArray1, (int) (short) 10, 6, (int) (short) 10);
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] {});
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test121");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        int[] intArray10 = org.apache.commons.lang3.ArrayUtils.subarray(intArray5, 2147483639, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray12 = org.apache.commons.lang3.ArrayUtils.remove(intArray10, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] {});
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test122");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int25 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray6, (double) 0L);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 2 + "'", int25 == 2);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test123");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray4);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray23);
        byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray4, byteArray17);
        byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray17, (byte) 10);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test124");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt11 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray13 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray14 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray13;
        numberMutableArray14[0] = mutableInt1;
        numberMutableArray14[1] = mutableInt3;
        numberMutableArray14[2] = mutableInt6;
        numberMutableArray14[3] = mutableInt9;
        numberMutableArray14[4] = mutableInt11;
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray14, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt26);
        mutableInt26.setValue((java.lang.Number) 10.0f);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertNotNull(mutableArray13);
        org.junit.Assert.assertNotNull(numberMutableArray14);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray28);
        org.junit.Assert.assertArrayEquals(numberMutableArray28, new org.apache.commons.lang3.mutable.Mutable[] {});
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test125");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        float[] floatArray12 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray6, (float) (-1));
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isEmpty(floatArray12);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray12);
        org.junit.Assert.assertArrayEquals(floatArray12, new float[] { (-1.0f), 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test126");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray17);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test127");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray14, (long) 1);
        long[] longArray20 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, (int) (byte) 100);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray20, (long) (byte) 1);
        long[] longArray28 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray28, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray28);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 10);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray14, longArray31);
        long[] longArray38 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray38, (int) (byte) 100);
        java.lang.Long[] longArray41 = org.apache.commons.lang3.ArrayUtils.toObject(longArray38);
        boolean boolean42 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray38);
        long[] longArray44 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray38, (long) (short) 0);
        long[] longArray45 = org.apache.commons.lang3.ArrayUtils.addAll(longArray31, longArray44);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] {});
        org.junit.Assert.assertNotNull(longArray38);
        org.junit.Assert.assertArrayEquals(longArray38, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray41);
        org.junit.Assert.assertArrayEquals(longArray41, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(longArray44);
        org.junit.Assert.assertArrayEquals(longArray44, new long[] { 0L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray45);
        org.junit.Assert.assertArrayEquals(longArray45, new long[] { 10L, 10L, 1L, 10L, 10L, 0L, 1L, 10L, 10L });
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test128");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 1, 1, 3, 6, 0 };
        java.lang.Integer[] intArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(intArray5);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 1, 1, 3, 6, 0 });
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 1, 1, 3, 6, 0 });
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test129");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        long[] longArray9 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray3, 1L);
        java.util.BitSet bitSet11 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, 10L);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet11);
        org.junit.Assert.assertEquals(bitSet11.toString(), "{1, 2}");
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test130");
        org.apache.commons.lang3.ArrayUtils.SOFT_MAX_ARRAY_LENGTH = '4';
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test131");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray14, (long) 1);
        long[] longArray20 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, (int) (byte) 100);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray20, (long) (byte) 1);
        long[] longArray28 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray28, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray28);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 10);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray14, longArray31);
        int int36 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray31, (long) 2147483639);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] {});
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test132");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int10 = mutableInt9.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt14 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray16 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray17 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray16;
        numberMutableArray17[0] = mutableInt4;
        numberMutableArray17[1] = mutableInt6;
        numberMutableArray17[2] = mutableInt9;
        numberMutableArray17[3] = mutableInt12;
        numberMutableArray17[4] = mutableInt14;
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int30 = mutableInt29.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray17, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt29);
        int int32 = mutableInt1.compareTo(mutableInt29);
        double double33 = mutableInt1.doubleValue();
        java.lang.Integer int34 = mutableInt1.getValue();
        java.lang.Integer int35 = mutableInt1.toInteger();
        java.lang.Integer int36 = mutableInt1.getValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(mutableArray16);
        org.junit.Assert.assertNotNull(numberMutableArray17);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray31);
        org.junit.Assert.assertArrayEquals(numberMutableArray31, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0d + "'", double33 == 1.0d);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 1 + "'", int34 == 1);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 1 + "'", int35 == 1);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 1 + "'", int36 == 1);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test133");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray5, (double) 1.0f);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new double[] { 97.0d, (-1.0d), (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test134");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, true, (int) '4');
        int int7 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray1, false);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + (-1) + "'", int7 == (-1));
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test135");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.contains(longArray7, (long) (short) 10);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test136");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.addFirst(doubleArray5, (double) (byte) 1);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray9, (int) (short) 10);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { (-1.0d), 1.0d, (-1.0d), 100.0d, 1.0d, 97.0d }, 1.0E-15);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test137");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        int[] intArray17 = new int[] { 100 };
        org.apache.commons.lang3.ArrayUtils.swap(intArray17, (int) (byte) 0, (int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.removeAll(shortArray6, intArray17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 100 });
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test138");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray10, 4, 100);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test139");
        java.lang.reflect.Field[] fieldArray0 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray1 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray2 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray3 = new java.lang.reflect.Field[][] { fieldArray0, fieldArray1, fieldArray2 };
        java.lang.reflect.Field[] fieldArray5 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray6 = org.apache.commons.lang3.ArrayUtils.add(fieldArray3, (int) (byte) 1, fieldArray5);
        java.lang.reflect.AnnotatedElement[] annotatedElementArray9 = org.apache.commons.lang3.ArrayUtils.subarray((java.lang.reflect.AnnotatedElement[]) fieldArray5, (int) (short) 100, 100);
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray1);
        org.junit.Assert.assertArrayEquals(fieldArray1, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray3);
        org.junit.Assert.assertNotNull(fieldArray5);
        org.junit.Assert.assertArrayEquals(fieldArray5, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray6);
        org.junit.Assert.assertNotNull(annotatedElementArray9);
        org.junit.Assert.assertArrayEquals(annotatedElementArray9, new java.lang.reflect.Field[] {});
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test140");
        java.lang.Float[] floatArray6 = new java.lang.Float[] { 1.0f, 0.0f, 10.0f, 10.0f, (-1.0f), 1.0f };
        float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray6);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new java.lang.Float[] { 1.0f, 0.0f, 10.0f, 10.0f, (-1.0f), 1.0f });
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] { 1.0f, 0.0f, 10.0f, 10.0f, (-1.0f), 1.0f }, (float) 1.0E-15);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test141");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        int int4 = mutableInt1.getAndAdd((java.lang.Number) 100);
        mutableInt1.add((int) (byte) 0);
        org.apache.commons.lang3.mutable.MutableInt mutableInt8 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int9 = mutableInt8.intValue();
        int int11 = mutableInt8.getAndAdd((java.lang.Number) 100);
        mutableInt1.add((java.lang.Number) 100);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test142");
        short[] shortArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_ARRAY;
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test143");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', 'a', ' ' };
        java.lang.Character[] charArray7 = new java.lang.Character[] { ' ', 'a', ' ' };
        java.lang.Character[] charArray11 = new java.lang.Character[] { ' ', 'a', ' ' };
        java.lang.Character[][] charArray12 = new java.lang.Character[][] { charArray3, charArray7, charArray11 };
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isArrayIndexValid(charArray12, (int) (byte) -1);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new java.lang.Character[] { ' ', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new java.lang.Character[] { ' ', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test144");
        org.apache.commons.lang3.ArrayUtils.MathBridge mathBridge0 = new org.apache.commons.lang3.ArrayUtils.MathBridge();
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test145");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray14, (long) 1);
        long[] longArray20 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, (int) (byte) 100);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray20, (long) (byte) 1);
        long[] longArray28 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray28, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray28);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 10);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray14, longArray31);
        org.apache.commons.lang3.ArrayUtils.shift(longArray14, (int) (byte) 0);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] {});
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test146");
        byte[] byteArray1 = new byte[] { (byte) -1 };
        byte[] byteArray3 = org.apache.commons.lang3.ArrayUtils.add(byteArray1, (byte) 0);
        java.util.BitSet bitSet5 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray3, (byte) 100);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet5);
        org.junit.Assert.assertEquals(bitSet5.toString(), "{}");
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test147");
        short[] shortArray6 = new short[] { (short) 10, (byte) 6, (short) -1, (byte) 10, (short) 100, (byte) 1 };
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray6, (short) (byte) 1);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 10, (short) 6, (short) -1, (short) 10, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) 10, (short) 6, (short) -1, (short) 10, (short) 100 });
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test148");
        long[] longArray1 = null;
        long[] longArray5 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray5, (int) (byte) 100);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.toObject(longArray5);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray5);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray5, (long) (short) 0);
        long[] longArray12 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 100, longArray1, longArray5);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray1, 1, (int) '#');
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 0L, 1L, 10L, 10L });
        org.junit.Assert.assertNull(longArray12);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test149");
        java.lang.reflect.Field[] fieldArray0 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray1 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray2 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray3 = new java.lang.reflect.Field[][] { fieldArray0, fieldArray1, fieldArray2 };
        java.lang.reflect.Field[] fieldArray5 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray6 = org.apache.commons.lang3.ArrayUtils.add(fieldArray3, (int) (byte) 1, fieldArray5);
        java.lang.String[] strArray8 = new java.lang.String[] { "" };
        java.lang.String[] strArray9 = new java.lang.String[] {};
        java.lang.String[] strArray10 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray8, strArray9);
        java.lang.String[] strArray11 = null;
        java.lang.String[] strArray12 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray9, strArray11);
        java.lang.CharSequence[] charSequenceArray14 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray15 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray9, charSequenceArray14);
        java.lang.Class<?> wildcardClass16 = charSequenceArray14.getClass();
        java.lang.String[] strArray18 = new java.lang.String[] { "" };
        java.lang.String[] strArray19 = new java.lang.String[] {};
        java.lang.String[] strArray20 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray18, strArray19);
        java.lang.String[] strArray21 = null;
        java.lang.String[] strArray22 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray19, strArray21);
        java.lang.CharSequence[] charSequenceArray24 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray25 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray19, charSequenceArray24);
        java.lang.Class<?> wildcardClass26 = charSequenceArray24.getClass();
        java.lang.reflect.Type[] typeArray27 = new java.lang.reflect.Type[] { wildcardClass16, wildcardClass26 };
        java.lang.String[] strArray29 = new java.lang.String[] { "" };
        java.lang.String[] strArray30 = new java.lang.String[] {};
        java.lang.String[] strArray31 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray29, strArray30);
        java.lang.String[] strArray32 = null;
        java.lang.String[] strArray33 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray30, strArray32);
        java.lang.CharSequence[] charSequenceArray35 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray36 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray30, charSequenceArray35);
        java.lang.Class<?> wildcardClass37 = charSequenceArray35.getClass();
        java.lang.reflect.Type[] typeArray38 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray27, (java.lang.reflect.Type) wildcardClass37);
        java.lang.String[] strArray40 = new java.lang.String[] { "" };
        java.lang.String[] strArray41 = new java.lang.String[] {};
        java.lang.String[] strArray42 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray40, strArray41);
        java.lang.String[] strArray43 = null;
        java.lang.String[] strArray44 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray41, strArray43);
        java.lang.CharSequence[] charSequenceArray46 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray47 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray41, charSequenceArray46);
        java.lang.Class<?> wildcardClass48 = charSequenceArray46.getClass();
        java.lang.String[] strArray50 = new java.lang.String[] { "" };
        java.lang.String[] strArray51 = new java.lang.String[] {};
        java.lang.String[] strArray52 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray50, strArray51);
        java.lang.String[] strArray53 = null;
        java.lang.String[] strArray54 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray51, strArray53);
        java.lang.CharSequence[] charSequenceArray56 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray57 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray51, charSequenceArray56);
        java.lang.Class<?> wildcardClass58 = charSequenceArray56.getClass();
        java.lang.Class[] classArray60 = new java.lang.Class[3];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray61 = (java.lang.Class<?>[]) classArray60;
        wildcardClassArray61[0] = wildcardClass37;
        wildcardClassArray61[1] = wildcardClass48;
        wildcardClassArray61[2] = wildcardClass58;
        java.lang.Class<?>[] wildcardClassArray68 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(wildcardClassArray61);
        java.lang.reflect.AnnotatedElement[] annotatedElementArray69 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.reflect.AnnotatedElement[]) fieldArray5, (java.lang.reflect.AnnotatedElement[]) wildcardClassArray61);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.reflect.Type[] typeArray71 = org.apache.commons.lang3.ArrayUtils.remove((java.lang.reflect.Type[]) wildcardClassArray61, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 52, Length: 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray1);
        org.junit.Assert.assertArrayEquals(fieldArray1, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray3);
        org.junit.Assert.assertNotNull(fieldArray5);
        org.junit.Assert.assertArrayEquals(fieldArray5, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray6);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray14);
        org.junit.Assert.assertNotNull(charSequenceArray15);
        org.junit.Assert.assertArrayEquals(charSequenceArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass16);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray24);
        org.junit.Assert.assertNotNull(charSequenceArray25);
        org.junit.Assert.assertArrayEquals(charSequenceArray25, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass26);
        org.junit.Assert.assertNotNull(typeArray27);
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray35);
        org.junit.Assert.assertNotNull(charSequenceArray36);
        org.junit.Assert.assertArrayEquals(charSequenceArray36, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass37);
        org.junit.Assert.assertNotNull(typeArray38);
        org.junit.Assert.assertArrayEquals(typeArray38, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(strArray40);
        org.junit.Assert.assertArrayEquals(strArray40, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray41);
        org.junit.Assert.assertArrayEquals(strArray41, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray46);
        org.junit.Assert.assertNotNull(charSequenceArray47);
        org.junit.Assert.assertArrayEquals(charSequenceArray47, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(strArray50);
        org.junit.Assert.assertArrayEquals(strArray50, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray51);
        org.junit.Assert.assertArrayEquals(strArray51, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray52);
        org.junit.Assert.assertArrayEquals(strArray52, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray54);
        org.junit.Assert.assertArrayEquals(strArray54, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray56);
        org.junit.Assert.assertNotNull(charSequenceArray57);
        org.junit.Assert.assertArrayEquals(charSequenceArray57, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass58);
        org.junit.Assert.assertNotNull(classArray60);
        org.junit.Assert.assertArrayEquals(classArray60, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray61);
        org.junit.Assert.assertArrayEquals(wildcardClassArray61, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray68);
        org.junit.Assert.assertArrayEquals(wildcardClassArray68, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(annotatedElementArray69);
        org.junit.Assert.assertArrayEquals(annotatedElementArray69, new java.lang.reflect.Field[] {});
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test150");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray13 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray20 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray27 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[][] doubleArray28 = new java.lang.Double[][] { doubleArray6, doubleArray13, doubleArray20, doubleArray27 };
        java.lang.Double[] doubleArray36 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray38 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray36, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray36, 4, (int) (short) 0);
        java.lang.Double[] doubleArray42 = org.apache.commons.lang3.ArrayUtils.get(doubleArray28, (int) '#', doubleArray36);
        double[] doubleArray43 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray42);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray43, 10, 4, (int) '#');
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray27);
        org.junit.Assert.assertArrayEquals(doubleArray27, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertArrayEquals(doubleArray38, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray43);
        org.junit.Assert.assertArrayEquals(doubleArray43, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test151");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray19 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray19, (int) '#', 1);
        short[] shortArray25 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, (int) 'a', (int) (byte) 100);
        short[] shortArray28 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, 1, (int) (byte) 100);
        short[] shortArray29 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray19);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray6, shortArray19);
        short[] shortArray32 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(shortArray6, (short) (byte) 1);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test152");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray19 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray19, (int) '#', 1);
        short[] shortArray25 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, (int) 'a', (int) (byte) 100);
        short[] shortArray28 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, 1, (int) (byte) 100);
        short[] shortArray29 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray19);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray6, shortArray19);
        int[] intArray31 = null;
        int[] intArray37 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray39 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray37, (int) (short) 1);
        boolean boolean40 = org.apache.commons.lang3.ArrayUtils.containsAny(intArray31, intArray37);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray41 = org.apache.commons.lang3.ArrayUtils.removeAll(shortArray6, intArray37);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 35, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray39);
        org.junit.Assert.assertArrayEquals(intArray39, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test153");
        java.lang.Float[] floatArray0 = new java.lang.Float[] {};
        java.lang.Float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        float[] floatArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray1);
        float[] floatArray4 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(floatArray2, (-1.0f));
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray2);
        org.junit.Assert.assertArrayEquals(floatArray2, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray4);
        org.junit.Assert.assertArrayEquals(floatArray4, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test154");
        double[] doubleArray4 = new double[] { 100.0d, (byte) 6, 1.0f, 3 };
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray4, 100, (int) (byte) -1, (int) (short) 1);
        org.junit.Assert.assertNotNull(doubleArray4);
        org.junit.Assert.assertArrayEquals(doubleArray4, new double[] { 100.0d, 6.0d, 1.0d, 3.0d }, 1.0E-15);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test155");
        boolean[] booleanArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray0, (-1));
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test156");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        int int9 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray3, (long) 'a');
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test157");
        float[] floatArray5 = new float[] { 0.0f, 2, 100, ' ', 1.0f };
        float[] floatArray11 = new float[] { 0.0f, 2, 100, ' ', 1.0f };
        float[] floatArray17 = new float[] { 0.0f, 2, 100, ' ', 1.0f };
        float[] floatArray23 = new float[] { 0.0f, 2, 100, ' ', 1.0f };
        float[] floatArray29 = new float[] { 0.0f, 2, 100, ' ', 1.0f };
        float[][] floatArray30 = new float[][] { floatArray5, floatArray11, floatArray17, floatArray23, floatArray29 };
        float[] floatArray31 = org.apache.commons.lang3.ArrayUtils.concat(floatArray30);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray17);
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray23);
        org.junit.Assert.assertArrayEquals(floatArray23, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray29);
        org.junit.Assert.assertArrayEquals(floatArray29, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray30);
        org.junit.Assert.assertNotNull(floatArray31);
        org.junit.Assert.assertArrayEquals(floatArray31, new float[] { 0.0f, 2.0f, 100.0f, 32.0f, 1.0f, 0.0f, 2.0f, 100.0f, 32.0f, 1.0f, 0.0f, 2.0f, 100.0f, 32.0f, 1.0f, 0.0f, 2.0f, 100.0f, 32.0f, 1.0f, 0.0f, 2.0f, 100.0f, 32.0f, 1.0f }, (float) 1.0E-15);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test158");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray7, (int) 'a');
        int int12 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray7, (double) (byte) 1, (double) (short) 100);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { (-1.0d), 100.0d, 97.0d, (-1.0d), 1.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test159");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int26 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, 1.0d, 3);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 2 + "'", int26 == 2);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test160");
        char[] charArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_CHAR_ARRAY;
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[] {});
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test161");
        java.lang.Character[] charArray2 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray5 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray8 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray11 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[][] charArray12 = new java.lang.Character[][] { charArray2, charArray5, charArray8, charArray11 };
        java.lang.Character[] charArray15 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray18 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray21 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray24 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[][] charArray25 = new java.lang.Character[][] { charArray15, charArray18, charArray21, charArray24 };
        java.lang.Character[] charArray28 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray31 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray34 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[] charArray37 = new java.lang.Character[] { '4', 'a' };
        java.lang.Character[][] charArray38 = new java.lang.Character[][] { charArray28, charArray31, charArray34, charArray37 };
        java.lang.Character[][][] charArray39 = new java.lang.Character[][][] { charArray12, charArray25, charArray38 };
        java.lang.Character[][][] charArray42 = org.apache.commons.lang3.ArrayUtils.subarray(charArray39, (int) (byte) -1, 6);
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertArrayEquals(charArray18, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray24);
        org.junit.Assert.assertArrayEquals(charArray24, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertNotNull(charArray28);
        org.junit.Assert.assertArrayEquals(charArray28, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray37);
        org.junit.Assert.assertArrayEquals(charArray37, new java.lang.Character[] { '4', 'a' });
        org.junit.Assert.assertNotNull(charArray38);
        org.junit.Assert.assertNotNull(charArray39);
        org.junit.Assert.assertNotNull(charArray42);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test162");
        int[] intArray6 = new int[] { (byte) 100, (byte) 0, (short) 100, 2147483639, (short) 1, (byte) 1 };
        int[][] intArray7 = new int[][] { intArray6 };
        int[] intArray9 = new int[] { (short) 10 };
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray9, random10);
        int[][] intArray12 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray7, intArray9);
        org.apache.commons.lang3.ArrayUtils.shift(intArray9, (int) (byte) 10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 100, 0, 100, 2147483639, 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray12);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test163");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 3, 4, 2147483639, 3, 6 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(intArray5, (int) (short) 0);
        java.lang.Integer[] intArray8 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(intArray5);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 3, 4, 2147483639, 3, 6 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { 3, 4, 2147483639, 3, 6 });
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 3, 4, 2147483639, 3, 6 });
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test164");
        java.lang.reflect.Field[] fieldArray0 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray1 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray2 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray3 = new java.lang.reflect.Field[][] { fieldArray0, fieldArray1, fieldArray2 };
        java.lang.reflect.Field[] fieldArray5 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray6 = org.apache.commons.lang3.ArrayUtils.add(fieldArray3, (int) (byte) 1, fieldArray5);
        java.lang.String[] strArray8 = new java.lang.String[] { "" };
        java.lang.String[] strArray9 = new java.lang.String[] {};
        java.lang.String[] strArray10 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray8, strArray9);
        java.lang.String[] strArray11 = null;
        java.lang.String[] strArray12 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray9, strArray11);
        java.lang.CharSequence[] charSequenceArray14 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray15 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray9, charSequenceArray14);
        java.lang.Class<?> wildcardClass16 = charSequenceArray14.getClass();
        java.lang.String[] strArray18 = new java.lang.String[] { "" };
        java.lang.String[] strArray19 = new java.lang.String[] {};
        java.lang.String[] strArray20 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray18, strArray19);
        java.lang.String[] strArray21 = null;
        java.lang.String[] strArray22 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray19, strArray21);
        java.lang.CharSequence[] charSequenceArray24 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray25 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray19, charSequenceArray24);
        java.lang.Class<?> wildcardClass26 = charSequenceArray24.getClass();
        java.lang.reflect.Type[] typeArray27 = new java.lang.reflect.Type[] { wildcardClass16, wildcardClass26 };
        java.lang.String[] strArray29 = new java.lang.String[] { "" };
        java.lang.String[] strArray30 = new java.lang.String[] {};
        java.lang.String[] strArray31 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray29, strArray30);
        java.lang.String[] strArray32 = null;
        java.lang.String[] strArray33 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray30, strArray32);
        java.lang.CharSequence[] charSequenceArray35 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray36 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray30, charSequenceArray35);
        java.lang.Class<?> wildcardClass37 = charSequenceArray35.getClass();
        java.lang.reflect.Type[] typeArray38 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray27, (java.lang.reflect.Type) wildcardClass37);
        java.lang.String[] strArray40 = new java.lang.String[] { "" };
        java.lang.String[] strArray41 = new java.lang.String[] {};
        java.lang.String[] strArray42 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray40, strArray41);
        java.lang.String[] strArray43 = null;
        java.lang.String[] strArray44 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray41, strArray43);
        java.lang.CharSequence[] charSequenceArray46 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray47 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray41, charSequenceArray46);
        java.lang.Class<?> wildcardClass48 = charSequenceArray46.getClass();
        java.lang.String[] strArray50 = new java.lang.String[] { "" };
        java.lang.String[] strArray51 = new java.lang.String[] {};
        java.lang.String[] strArray52 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray50, strArray51);
        java.lang.String[] strArray53 = null;
        java.lang.String[] strArray54 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray51, strArray53);
        java.lang.CharSequence[] charSequenceArray56 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray57 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray51, charSequenceArray56);
        java.lang.Class<?> wildcardClass58 = charSequenceArray56.getClass();
        java.lang.Class[] classArray60 = new java.lang.Class[3];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray61 = (java.lang.Class<?>[]) classArray60;
        wildcardClassArray61[0] = wildcardClass37;
        wildcardClassArray61[1] = wildcardClass48;
        wildcardClassArray61[2] = wildcardClass58;
        java.lang.Class<?>[] wildcardClassArray68 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(wildcardClassArray61);
        java.lang.reflect.AnnotatedElement[] annotatedElementArray69 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.reflect.AnnotatedElement[]) fieldArray5, (java.lang.reflect.AnnotatedElement[]) wildcardClassArray61);
        double[] doubleArray76 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray76, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray86 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray88 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray86, (double) 10L);
        double[] doubleArray89 = new double[] {};
        boolean boolean91 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray89, 0.0d);
        double[] doubleArray92 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray86, doubleArray89);
        double[] doubleArray93 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray76, doubleArray86);
        java.util.BitSet bitSet96 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray93, (double) 0L, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj97 = org.apache.commons.lang3.ArrayUtils.removeAt((java.lang.Object) fieldArray5, bitSet96);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -1");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray1);
        org.junit.Assert.assertArrayEquals(fieldArray1, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray3);
        org.junit.Assert.assertNotNull(fieldArray5);
        org.junit.Assert.assertArrayEquals(fieldArray5, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray6);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray14);
        org.junit.Assert.assertNotNull(charSequenceArray15);
        org.junit.Assert.assertArrayEquals(charSequenceArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass16);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertArrayEquals(strArray19, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray24);
        org.junit.Assert.assertNotNull(charSequenceArray25);
        org.junit.Assert.assertArrayEquals(charSequenceArray25, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass26);
        org.junit.Assert.assertNotNull(typeArray27);
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray30);
        org.junit.Assert.assertArrayEquals(strArray30, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray35);
        org.junit.Assert.assertNotNull(charSequenceArray36);
        org.junit.Assert.assertArrayEquals(charSequenceArray36, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass37);
        org.junit.Assert.assertNotNull(typeArray38);
        org.junit.Assert.assertArrayEquals(typeArray38, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(strArray40);
        org.junit.Assert.assertArrayEquals(strArray40, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray41);
        org.junit.Assert.assertArrayEquals(strArray41, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray46);
        org.junit.Assert.assertNotNull(charSequenceArray47);
        org.junit.Assert.assertArrayEquals(charSequenceArray47, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass48);
        org.junit.Assert.assertNotNull(strArray50);
        org.junit.Assert.assertArrayEquals(strArray50, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray51);
        org.junit.Assert.assertArrayEquals(strArray51, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray52);
        org.junit.Assert.assertArrayEquals(strArray52, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray54);
        org.junit.Assert.assertArrayEquals(strArray54, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray56);
        org.junit.Assert.assertNotNull(charSequenceArray57);
        org.junit.Assert.assertArrayEquals(charSequenceArray57, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass58);
        org.junit.Assert.assertNotNull(classArray60);
        org.junit.Assert.assertArrayEquals(classArray60, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray61);
        org.junit.Assert.assertArrayEquals(wildcardClassArray61, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray68);
        org.junit.Assert.assertArrayEquals(wildcardClassArray68, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(annotatedElementArray69);
        org.junit.Assert.assertArrayEquals(annotatedElementArray69, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(doubleArray76);
        org.junit.Assert.assertArrayEquals(doubleArray76, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray86);
        org.junit.Assert.assertArrayEquals(doubleArray86, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray88);
        org.junit.Assert.assertArrayEquals(doubleArray88, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray89);
        org.junit.Assert.assertArrayEquals(doubleArray89, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertNotNull(doubleArray92);
        org.junit.Assert.assertArrayEquals(doubleArray92, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray93);
        org.junit.Assert.assertArrayEquals(doubleArray93, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet96);
        org.junit.Assert.assertEquals(bitSet96.toString(), "{2}");
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test165");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray15);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
// flaky "7) test165(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 1, (short) 1, (short) 100, (short) -1, (short) 10 });
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test166");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int5 = mutableInt4.intValue();
        mutableInt4.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number8 = mutableInt4.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        mutableInt10.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number14 = mutableInt10.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int17 = mutableInt16.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt19 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int22 = mutableInt21.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt24 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int25 = mutableInt24.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt27 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray31 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray32 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray31;
        numberMutableArray32[0] = mutableInt19;
        numberMutableArray32[1] = mutableInt21;
        numberMutableArray32[2] = mutableInt24;
        numberMutableArray32[3] = mutableInt27;
        numberMutableArray32[4] = mutableInt29;
        org.apache.commons.lang3.mutable.MutableInt mutableInt44 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int45 = mutableInt44.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray46 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray32, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt44);
        int int47 = mutableInt16.compareTo(mutableInt44);
        double double48 = mutableInt16.doubleValue();
        java.lang.Integer int49 = mutableInt16.getValue();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray50 = new org.apache.commons.lang3.mutable.MutableInt[] { mutableInt1, mutableInt4, mutableInt10, mutableInt16 };
        org.apache.commons.lang3.mutable.MutableInt mutableInt52 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt52.decrement();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray54 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray50, mutableInt52);
        boolean boolean55 = org.apache.commons.lang3.ArrayUtils.isSorted(mutableIntArray50);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertEquals("'" + number8 + "' != '" + (-1) + "'", number8, (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertEquals("'" + number14 + "' != '" + (-1) + "'", number14, (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
        org.junit.Assert.assertNotNull(mutableArray31);
        org.junit.Assert.assertNotNull(numberMutableArray32);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 1 + "'", int45 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray46);
        org.junit.Assert.assertArrayEquals(numberMutableArray46, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + double48 + "' != '" + 1.0d + "'", double48 == 1.0d);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 1 + "'", int49 == 1);
        org.junit.Assert.assertNotNull(mutableIntArray50);
        org.junit.Assert.assertNotNull(mutableIntArray54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test167");
        java.lang.String str2 = org.apache.commons.lang3.ArrayUtils.toString((java.lang.Object) 10, "{false,true,false,true}");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "10" + "'", str2, "10");
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test168");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray20 = org.apache.commons.lang3.ArrayUtils.remove(charArray17, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 32, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray5);
// flaky "8) test168(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "6) test168(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', ' ', '#' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test169");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, true, (int) '4');
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray1);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isEmpty(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test170");
        long[] longArray1 = null;
        long[] longArray5 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray5, (int) (byte) 100);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.toObject(longArray5);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray5);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray5, (long) (short) 0);
        long[] longArray12 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 100, longArray1, longArray5);
        org.apache.commons.lang3.ArrayUtils.shift(longArray12, 0, 1, (int) (short) -1);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 0L, 1L, 10L, 10L });
        org.junit.Assert.assertNull(longArray12);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test171");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        java.lang.Character[] charArray18 = org.apache.commons.lang3.ArrayUtils.toObject(charArray17);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "9) test171(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "7) test171(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray18);
// flaky "3) test171(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray18, new java.lang.Character[] { '#', ' ', 'a', ' ', '4' });
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test172");
        double[] doubleArray0 = null;
        double[] doubleArray2 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray0, (double) 2);
        org.junit.Assert.assertNull(doubleArray2);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test173");
        short[] shortArray5 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray5);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 0);
        short[] shortArray14 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray14);
        int int18 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray14, (short) (byte) -1, 1);
        boolean boolean20 = org.apache.commons.lang3.ArrayUtils.contains(shortArray14, (short) (byte) -1);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray8, shortArray14);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] { (short) -1, (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 1 + "'", int18 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) -1, (short) 10, (short) -1, (short) 100, (short) -1, (short) -1, (short) 10, (short) -1, (short) 100 });
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test174");
        short[] shortArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test175");
        java.lang.Boolean[] booleanArray5 = new java.lang.Boolean[] { true, true, false, true, true };
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5, true);
        org.junit.Assert.assertNotNull(booleanArray5);
        org.junit.Assert.assertArrayEquals(booleanArray5, new java.lang.Boolean[] { true, true, false, true, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, true, false, true, true });
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test176");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray22);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray17, byteArray22);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray22, 0, 3, 3);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = org.apache.commons.lang3.ArrayUtils.add(byteArray22, (int) (byte) 10, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 1, (byte) 100, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test177");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        org.apache.commons.lang3.ArrayUtils.shift(longArray14, 10);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.contains(longArray14, 0L);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test178");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        boolean[][] booleanArray13 = new boolean[][] {};
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray13);
        boolean[] booleanArray15 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray14);
        int int18 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray14, true, (int) '4');
        int int19 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) doubleArray6, (java.lang.Object) true);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(booleanArray13);
        org.junit.Assert.assertArrayEquals(booleanArray13, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test179");
        char[] charArray0 = new char[] {};
        char[] charArray2 = org.apache.commons.lang3.ArrayUtils.add(charArray0, '#');
        java.util.BitSet bitSet5 = org.apache.commons.lang3.ArrayUtils.indexesOf(charArray2, 'a', (int) (byte) 0);
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[] {});
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] { '#' });
        org.junit.Assert.assertNotNull(bitSet5);
        org.junit.Assert.assertEquals(bitSet5.toString(), "{}");
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test180");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt11 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray13 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray14 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray13;
        numberMutableArray14[0] = mutableInt1;
        numberMutableArray14[1] = mutableInt3;
        numberMutableArray14[2] = mutableInt6;
        numberMutableArray14[3] = mutableInt9;
        numberMutableArray14[4] = mutableInt11;
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray14, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt26);
        int int29 = mutableInt26.getAndIncrement();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertNotNull(mutableArray13);
        org.junit.Assert.assertNotNull(numberMutableArray14);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray28);
        org.junit.Assert.assertArrayEquals(numberMutableArray28, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 1 + "'", int29 == 1);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test181");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        int[] intArray10 = org.apache.commons.lang3.ArrayUtils.subarray(intArray5, 2147483639, 0);
        // The following exception was thrown during execution in test generation
        try {
            int[] intArray13 = org.apache.commons.lang3.ArrayUtils.add(intArray5, (int) 'a', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 97, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] {});
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test182");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) 1, 0.0d);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test183");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        int[] intArray13 = new int[] { (short) 10 };
        java.util.Random random14 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray13, random14);
        org.apache.commons.lang3.ArrayUtils.shift(intArray13, 0, (int) (byte) 1, 0);
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray20 = org.apache.commons.lang3.ArrayUtils.removeAll(doubleArray5, intArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { 10 });
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test184");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, (long) 4);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.removeElement(longArray3, (long) '#');
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test185");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        java.lang.Class<?> wildcardClass9 = charSequenceArray7.getClass();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.lang.String[] strArray12 = new java.lang.String[] {};
        java.lang.String[] strArray13 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray11, strArray12);
        java.lang.String[] strArray14 = null;
        java.lang.String[] strArray15 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray12, strArray14);
        java.lang.CharSequence[] charSequenceArray17 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray18 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray12, charSequenceArray17);
        java.lang.Class<?> wildcardClass19 = charSequenceArray17.getClass();
        java.lang.reflect.Type[] typeArray20 = new java.lang.reflect.Type[] { wildcardClass9, wildcardClass19 };
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.lang.String[] strArray23 = new java.lang.String[] {};
        java.lang.String[] strArray24 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray22, strArray23);
        java.lang.String[] strArray25 = null;
        java.lang.String[] strArray26 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray23, strArray25);
        java.lang.CharSequence[] charSequenceArray28 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray29 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray23, charSequenceArray28);
        java.lang.Class<?> wildcardClass30 = charSequenceArray28.getClass();
        java.lang.reflect.Type[] typeArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray20, (java.lang.reflect.Type) wildcardClass30);
        java.lang.String[] strArray33 = new java.lang.String[] { "" };
        java.lang.String[] strArray34 = new java.lang.String[] {};
        java.lang.String[] strArray35 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray33, strArray34);
        java.lang.String[] strArray36 = null;
        java.lang.String[] strArray37 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray34, strArray36);
        java.lang.CharSequence[] charSequenceArray39 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray40 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray34, charSequenceArray39);
        java.lang.Class<?> wildcardClass41 = charSequenceArray39.getClass();
        java.lang.String[] strArray43 = new java.lang.String[] { "" };
        java.lang.String[] strArray44 = new java.lang.String[] {};
        java.lang.String[] strArray45 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray43, strArray44);
        java.lang.String[] strArray46 = null;
        java.lang.String[] strArray47 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray44, strArray46);
        java.lang.CharSequence[] charSequenceArray49 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray50 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray44, charSequenceArray49);
        java.lang.Class<?> wildcardClass51 = charSequenceArray49.getClass();
        java.lang.Class[] classArray53 = new java.lang.Class[3];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray54 = (java.lang.Class<?>[]) classArray53;
        wildcardClassArray54[0] = wildcardClass30;
        wildcardClassArray54[1] = wildcardClass41;
        wildcardClassArray54[2] = wildcardClass51;
        java.lang.Class<?>[] wildcardClassArray61 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(wildcardClassArray54);
        java.lang.invoke.TypeDescriptor typeDescriptor63 = org.apache.commons.lang3.ArrayUtils.get((java.lang.invoke.TypeDescriptor[]) wildcardClassArray61, (int) (byte) 1);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray17);
        org.junit.Assert.assertNotNull(charSequenceArray18);
        org.junit.Assert.assertArrayEquals(charSequenceArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertNotNull(typeArray20);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray28);
        org.junit.Assert.assertNotNull(charSequenceArray29);
        org.junit.Assert.assertArrayEquals(charSequenceArray29, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(typeArray31);
        org.junit.Assert.assertArrayEquals(typeArray31, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertArrayEquals(strArray34, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray39);
        org.junit.Assert.assertNotNull(charSequenceArray40);
        org.junit.Assert.assertArrayEquals(charSequenceArray40, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass41);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray47);
        org.junit.Assert.assertArrayEquals(strArray47, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray49);
        org.junit.Assert.assertNotNull(charSequenceArray50);
        org.junit.Assert.assertArrayEquals(charSequenceArray50, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass51);
        org.junit.Assert.assertNotNull(classArray53);
        org.junit.Assert.assertArrayEquals(classArray53, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray54);
        org.junit.Assert.assertArrayEquals(wildcardClassArray54, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray61);
        org.junit.Assert.assertArrayEquals(wildcardClassArray61, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(typeDescriptor63);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test186");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray13, (byte) 0, 5);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 5 + "'", int16 == 5);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test187");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(intArray5);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test188");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray22);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray17, byteArray22);
        int int27 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray17, (byte) -1, (int) '4');
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 3 + "'", int27 == 3);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test189");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray7, (double) ' ');
        double[] doubleArray15 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray15, (double) 10L);
        double[] doubleArray19 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray17, 4);
        double[] doubleArray20 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray7, doubleArray17);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test190");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray8 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray8);
        boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray1, booleanArray8);
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, true, true, false, true });
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test191");
        short[] shortArray5 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray5);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 0);
        int int10 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray5, (short) (byte) 100);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test192");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt9 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int10 = mutableInt9.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt14 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray16 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray17 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray16;
        numberMutableArray17[0] = mutableInt4;
        numberMutableArray17[1] = mutableInt6;
        numberMutableArray17[2] = mutableInt9;
        numberMutableArray17[3] = mutableInt12;
        numberMutableArray17[4] = mutableInt14;
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int30 = mutableInt29.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray17, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt29);
        int int32 = mutableInt1.compareTo(mutableInt29);
        double double33 = mutableInt1.doubleValue();
        mutableInt1.increment();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(mutableArray16);
        org.junit.Assert.assertNotNull(numberMutableArray17);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray31);
        org.junit.Assert.assertArrayEquals(numberMutableArray31, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0d + "'", double33 == 1.0d);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test193");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray8 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray8);
        boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray1, booleanArray8);
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray8, true);
        java.lang.Boolean[] booleanArray13 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray8);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{0, 1, 2, 4}");
        org.junit.Assert.assertNotNull(booleanArray13);
        org.junit.Assert.assertArrayEquals(booleanArray13, new java.lang.Boolean[] { true, true, true, false, true });
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test194");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        org.apache.commons.lang3.ArrayUtils.shift(charArray17, (int) 'a', 4, (int) (short) -1);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray17);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "10) test194(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "8) test194(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', ' ', '#' });
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test195");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray4, (int) (short) 1);
        byte[] byteArray16 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray4, 2147483639, 0);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 0, (byte) -1, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test196");
        java.lang.Boolean[] booleanArray4 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        byte[] byteArray9 = new byte[] { (byte) 0 };
        byte[] byteArray11 = new byte[] { (byte) 0 };
        byte[] byteArray13 = new byte[] { (byte) 0 };
        byte[] byteArray15 = new byte[] { (byte) 0 };
        byte[][] byteArray16 = new byte[][] { byteArray9, byteArray11, byteArray13, byteArray15 };
        byte[][] byteArray18 = org.apache.commons.lang3.ArrayUtils.remove(byteArray16, 1);
        int int20 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) booleanArray4, (java.lang.Object) byteArray18, 0);
        java.lang.Class<?> wildcardClass21 = byteArray18.getClass();
        org.junit.Assert.assertNotNull(booleanArray4);
        org.junit.Assert.assertArrayEquals(booleanArray4, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test197");
        boolean[] booleanArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray0, false);
        boolean boolean3 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray2);
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { false });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test198");
        java.lang.Boolean[] booleanArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BOOLEAN_OBJECT_ARRAY;
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new java.lang.Boolean[] {});
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test199");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        java.util.Random random6 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random6);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(booleanArray5);
        java.lang.Boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray5);
        java.lang.Boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray9);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(booleanArray9);
        org.junit.Assert.assertArrayEquals(booleanArray9, new java.lang.Boolean[] { true, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertArrayEquals(booleanArray10, new java.lang.Boolean[] { true, true, true, false });
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test200");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Character[] charArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray4);
        org.apache.commons.lang3.ArrayUtils.reverse((java.lang.Object[]) charArray5, 0, (int) ' ');
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new java.lang.Character[] { ' ', ' ', ' ' });
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test201");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Comparable<java.lang.String>[] strComparableArray8 = org.apache.commons.lang3.ArrayUtils.add((java.lang.Comparable<java.lang.String>[]) strArray4, (int) (short) 10, (java.lang.Comparable<java.lang.String>) "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test202");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        int int13 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray11, (double) 0.0f);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray11, 5, (int) 'a', (int) (byte) 100);
        java.util.BitSet bitSet20 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray11, (double) (short) 1, (double) (-2));
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(bitSet20);
        org.junit.Assert.assertEquals(bitSet20.toString(), "{}");
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test203");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray19 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray19, (int) '#', 1);
        short[] shortArray25 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, (int) 'a', (int) (byte) 100);
        short[] shortArray28 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray19, 1, (int) (byte) 100);
        short[] shortArray29 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray19);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray6, shortArray19);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray32 = org.apache.commons.lang3.ArrayUtils.remove(shortArray6, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] {});
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test204");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray4);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray23);
        byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray4, byteArray17);
        byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray4, (byte) 0);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test205");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test206");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, false, 1);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray1, true);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] {});
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test207");
        int[] intArray0 = null;
        int[] intArray2 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray0, 0);
        org.junit.Assert.assertNull(intArray2);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test208");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((java.lang.Number) (short) 1);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test209");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        int int9 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray3, (long) 2);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test210");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) 100, 1);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray8, (int) '#', 9);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) 2);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) (short) 100, (double) 2147483639);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test211");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        double[] doubleArray25 = org.apache.commons.lang3.ArrayUtils.add(doubleArray6, (double) 10L);
        double[] doubleArray32 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray32, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray42 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray44 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray42, (double) 10L);
        double[] doubleArray45 = new double[] {};
        boolean boolean47 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray45, 0.0d);
        double[] doubleArray48 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray42, doubleArray45);
        double[] doubleArray49 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray32, doubleArray42);
        int int52 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray42, (double) (-2), (double) 0.0f);
        double[] doubleArray53 = org.apache.commons.lang3.ArrayUtils.removeElements(doubleArray6, doubleArray42);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray25);
        org.junit.Assert.assertArrayEquals(doubleArray25, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray32);
        org.junit.Assert.assertArrayEquals(doubleArray32, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray44);
        org.junit.Assert.assertArrayEquals(doubleArray44, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray45);
        org.junit.Assert.assertArrayEquals(doubleArray45, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(doubleArray48);
        org.junit.Assert.assertArrayEquals(doubleArray48, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray49);
        org.junit.Assert.assertArrayEquals(doubleArray49, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + (-1) + "'", int52 == (-1));
        org.junit.Assert.assertNotNull(doubleArray53);
        org.junit.Assert.assertArrayEquals(doubleArray53, new double[] { 0.0d, 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test212");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray14, (long) 1);
        long[] longArray20 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, (int) (byte) 100);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray20, (long) (byte) 1);
        long[] longArray28 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray28, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray28);
        org.apache.commons.lang3.ArrayUtils.shift(longArray31, 10);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray14, longArray31);
        boolean boolean35 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray14);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] {});
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test213");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray4 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray1, true);
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.contains(booleanArray4, true);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray4);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray4, true);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test214");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        java.util.BitSet bitSet11 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray6, false);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.contains(booleanArray6, false);
        int int16 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, 9);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(bitSet11);
        org.junit.Assert.assertEquals(bitSet11.toString(), "{3}");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 3 + "'", int16 == 3);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test215");
        java.lang.Byte[] byteArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray0);
        java.util.BitSet bitSet4 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray1, (byte) -1, (-1));
        byte[] byteArray6 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray1, (byte) 6);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet4);
        org.junit.Assert.assertEquals(bitSet4.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test216");
        boolean[] booleanArray0 = null;
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray0, (int) ' ', (int) ' ', 9);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test217");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        java.lang.Object[] objArray14 = org.apache.commons.lang3.ArrayUtils.remove((java.lang.Object[]) doubleArray12, 5);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(objArray14);
        org.junit.Assert.assertArrayEquals(objArray14, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d });
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test218");
        char[] charArray6 = new char[] { '#', '4', ' ' };
        char[] charArray12 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray6, charArray12);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray6);
        char[] charArray17 = new char[] { ' ', 'a' };
        char[] charArray18 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray6, charArray17);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray18);
        char[] charArray25 = new char[] { '#', '4', ' ' };
        char[] charArray31 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray32 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray25, charArray31);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray25);
        char[] charArray36 = new char[] { ' ', 'a' };
        char[] charArray37 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray25, charArray36);
        int int40 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray36, '4', (int) 'a');
        char[] charArray42 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray36, '4');
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray43 = org.apache.commons.lang3.ArrayUtils.insert(100, charArray18, charArray42);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray6);
// flaky "9) test218(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray18);
// flaky "4) test218(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray18, new char[] { ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(charArray25);
// flaky "11) test218(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray25, new char[] { '4', '#', ' ' });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray32);
        org.junit.Assert.assertArrayEquals(charArray32, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray36);
        org.junit.Assert.assertArrayEquals(charArray36, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray37);
// flaky "5) test218(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray37, new char[] { '4', ' ', 'a', '#', ' ' });
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
        org.junit.Assert.assertNotNull(charArray42);
        org.junit.Assert.assertArrayEquals(charArray42, new char[] { ' ', 'a' });
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test219");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray22);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray17, byteArray22);
        java.util.Random random25 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(byteArray22, random25);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test220");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray10);
        org.apache.commons.lang3.ArrayUtils.shift(shortArray11, 3, 3, 2147483639);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test221");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isSorted(longArray3);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test222");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        java.util.Random random6 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random6);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray5, 6, 10, 1);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.add(booleanArray5, 2147483639, true);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 2147483639, Length: 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false });
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test223");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        java.lang.Boolean[] booleanArray13 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray13);
        java.io.Serializable[] serializableArray15 = org.apache.commons.lang3.ArrayUtils.removeElement((java.io.Serializable[]) strArray2, (java.lang.Object) booleanArray13);
        java.lang.Class<?>[] wildcardClassArray16 = org.apache.commons.lang3.ArrayUtils.EMPTY_CLASS_ARRAY;
        boolean boolean17 = org.apache.commons.lang3.ArrayUtils.isSameLength((java.lang.Object[]) strArray2, (java.lang.Object[]) wildcardClassArray16);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(booleanArray13);
        org.junit.Assert.assertArrayEquals(booleanArray13, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(serializableArray15);
        org.junit.Assert.assertArrayEquals(serializableArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClassArray16);
        org.junit.Assert.assertArrayEquals(wildcardClassArray16, new java.lang.Class[] {});
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test224");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        java.lang.Double[] doubleArray10 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray9);
        int int13 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray9, (double) 9, (-2));
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray10);
        org.junit.Assert.assertArrayEquals(doubleArray10, new java.lang.Double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) });
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test225");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        double[] doubleArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray7);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray10);
        org.junit.Assert.assertArrayEquals(doubleArray10, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test226");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.Double[] doubleArray12 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray19 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray26 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray33 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[][] doubleArray34 = new java.lang.Double[][] { doubleArray12, doubleArray19, doubleArray26, doubleArray33 };
        java.lang.Double[] doubleArray42 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray44 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray42, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray42, 4, (int) (short) 0);
        java.lang.Double[] doubleArray48 = org.apache.commons.lang3.ArrayUtils.get(doubleArray34, (int) '#', doubleArray42);
        boolean boolean50 = org.apache.commons.lang3.ArrayUtils.isArrayIndexValid(doubleArray34, 2);
        java.io.Serializable[] serializableArray51 = org.apache.commons.lang3.ArrayUtils.removeElements((java.io.Serializable[]) strArray4, (java.io.Serializable[]) doubleArray34);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray26);
        org.junit.Assert.assertArrayEquals(doubleArray26, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray33);
        org.junit.Assert.assertArrayEquals(doubleArray33, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray44);
        org.junit.Assert.assertArrayEquals(doubleArray44, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray48);
        org.junit.Assert.assertArrayEquals(doubleArray48, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNull(serializableArray51);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test227");
        java.lang.Object[] objArray0 = null;
        java.lang.Short[] shortArray1 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        boolean boolean2 = org.apache.commons.lang3.ArrayUtils.containsAny(objArray0, (java.lang.Object[]) shortArray1);
        java.lang.Short[] shortArray3 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray1);
        org.junit.Assert.assertNotNull(shortArray1);
        org.junit.Assert.assertArrayEquals(shortArray1, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new java.lang.Short[] {});
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test228");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        byte[] byteArray14 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray10, (int) (byte) 0, (int) (short) 10, (-2));
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1 });
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test229");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        int int11 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray5, (float) (short) 100, (-2));
        float[] floatArray13 = org.apache.commons.lang3.ArrayUtils.add(floatArray5, (float) (byte) 10);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 3 + "'", int11 == 3);
        org.junit.Assert.assertNotNull(floatArray13);
        org.junit.Assert.assertArrayEquals(floatArray13, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f, 10.0f }, (float) 1.0E-15);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test230");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray4);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray23);
        byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray4, byteArray17);
        byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.add(byteArray25, (byte) 1);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 1 });
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test231");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        int int4 = mutableInt1.getAndAdd((java.lang.Number) 100);
        byte byte5 = mutableInt1.byteValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + byte5 + "' != '" + (byte) 101 + "'", byte5 == (byte) 101);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test232");
        long[] longArray3 = new long[] { 100, (byte) 1, 1L };
        long[] longArray7 = new long[] { 100, (byte) 1, 1L };
        long[] longArray11 = new long[] { 100, (byte) 1, 1L };
        long[] longArray15 = new long[] { 100, (byte) 1, 1L };
        long[] longArray19 = new long[] { 100, (byte) 1, 1L };
        long[][] longArray20 = new long[][] { longArray3, longArray7, longArray11, longArray15, longArray19 };
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.concat(longArray20);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray15);
        org.junit.Assert.assertArrayEquals(longArray15, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray19);
        org.junit.Assert.assertArrayEquals(longArray19, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L });
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test233");
        float[] floatArray0 = null;
        float[] floatArray6 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (short) 0, (int) (short) -1);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray10, 10, (int) (short) 0);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray6, floatArray10);
        float[] floatArray16 = org.apache.commons.lang3.ArrayUtils.remove(floatArray6, 3);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray6, 0, (int) (short) -1, 10);
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray0, floatArray6);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray6);
        float[] floatArray24 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray6, (float) 2147483639);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 0.0f, 100.0f, 10.0f, 0.0f, 3.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(floatArray16);
        org.junit.Assert.assertArrayEquals(floatArray16, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(floatArray24);
        org.junit.Assert.assertArrayEquals(floatArray24, new float[] { 0.0f, 100.0f, 10.0f, 0.0f, 3.0f }, (float) 1.0E-15);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test234");
        long[] longArray4 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 100);
        long[] longArray10 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray10, (int) (byte) 100);
        java.lang.Long[] longArray13 = org.apache.commons.lang3.ArrayUtils.toObject(longArray10);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray10);
        long[] longArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray10, 1L);
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray17 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 10, longArray4, longArray16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(longArray16);
        org.junit.Assert.assertArrayEquals(longArray16, new long[] { 10L, 10L });
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test235");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isEmpty(byteArray10);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test236");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        int int15 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray11, '4');
        int[] intArray17 = new int[] { (short) 10 };
        java.util.Random random18 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray17, random18);
        int[] intArray21 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray17, (int) (short) 10);
        char[] charArray22 = org.apache.commons.lang3.ArrayUtils.removeAll(charArray11, intArray21);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 6 + "'", int15 == 6);
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new int[] {});
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test237");
        double[] doubleArray0 = null;
        boolean boolean1 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(doubleArray0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test238");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(booleanArray5);
        java.lang.Boolean[] booleanArray8 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray5);
        int int11 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray5, true, 0);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(booleanArray8);
        org.junit.Assert.assertArrayEquals(booleanArray8, new java.lang.Boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test239");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.getAndIncrement();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        mutableInt6.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number10 = mutableInt6.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int13 = mutableInt12.intValue();
        mutableInt12.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number16 = mutableInt12.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt18 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int19 = mutableInt18.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt23 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int24 = mutableInt23.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt31 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray33 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray34 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray33;
        numberMutableArray34[0] = mutableInt21;
        numberMutableArray34[1] = mutableInt23;
        numberMutableArray34[2] = mutableInt26;
        numberMutableArray34[3] = mutableInt29;
        numberMutableArray34[4] = mutableInt31;
        org.apache.commons.lang3.mutable.MutableInt mutableInt46 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int47 = mutableInt46.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray48 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray34, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt46);
        int int49 = mutableInt18.compareTo(mutableInt46);
        double double50 = mutableInt18.doubleValue();
        java.lang.Integer int51 = mutableInt18.getValue();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray52 = new org.apache.commons.lang3.mutable.MutableInt[] { mutableInt3, mutableInt6, mutableInt12, mutableInt18 };
        org.apache.commons.lang3.mutable.MutableInt mutableInt54 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt54.decrement();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray56 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray52, mutableInt54);
        int int57 = mutableInt1.addAndGet((java.lang.Number) mutableInt54);
        long long58 = mutableInt1.longValue();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertEquals("'" + number10 + "' != '" + (-1) + "'", number10, (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertEquals("'" + number16 + "' != '" + (-1) + "'", number16, (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 1 + "'", int24 == 1);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(mutableArray33);
        org.junit.Assert.assertNotNull(numberMutableArray34);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 1 + "'", int47 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray48);
        org.junit.Assert.assertArrayEquals(numberMutableArray48, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertTrue("'" + double50 + "' != '" + 1.0d + "'", double50 == 1.0d);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 1 + "'", int51 == 1);
        org.junit.Assert.assertNotNull(mutableIntArray52);
        org.junit.Assert.assertNotNull(mutableIntArray56);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 1 + "'", int57 == 1);
        org.junit.Assert.assertTrue("'" + long58 + "' != '" + 1L + "'", long58 == 1L);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test240");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray7);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test241");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, 0.0d);
        double[] doubleArray17 = org.apache.commons.lang3.ArrayUtils.subarray(doubleArray14, (int) (byte) -1, (int) (short) 10);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test242");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        mutableInt1.setValue((java.lang.Number) (byte) -1);
        int int6 = mutableInt1.addAndGet((java.lang.Number) (byte) -1);
        mutableInt1.add((int) 'a');
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-2) + "'", int6 == (-2));
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test243");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(doubleArray8);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test244");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, 0.0d);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test245");
        short[] shortArray5 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray5);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 0);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(shortArray8);
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) -1, (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test246");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray11, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.add(doubleArray11, 100.0d);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray11);
        java.util.BitSet bitSet20 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray11, (double) '4', (int) (byte) -1, (double) 10);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray13);
        org.junit.Assert.assertArrayEquals(doubleArray13, new double[] { 97.0d, (-1.0d), (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet20);
        org.junit.Assert.assertEquals(bitSet20.toString(), "{}");
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test247");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, (long) 4);
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3, random10);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test248");
        java.lang.Double[] doubleArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_DOUBLE_OBJECT_ARRAY;
        double[] doubleArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray0, (double) (-1.0f));
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new java.lang.Double[] {});
        org.junit.Assert.assertNotNull(doubleArray2);
        org.junit.Assert.assertArrayEquals(doubleArray2, new double[] {}, 1.0E-15);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test249");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        java.lang.Class<?> wildcardClass9 = charSequenceArray7.getClass();
        java.lang.String[] strArray11 = new java.lang.String[] { "" };
        java.lang.String[] strArray12 = new java.lang.String[] {};
        java.lang.String[] strArray13 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray11, strArray12);
        java.lang.String[] strArray14 = null;
        java.lang.String[] strArray15 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray12, strArray14);
        java.lang.CharSequence[] charSequenceArray17 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray18 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray12, charSequenceArray17);
        java.lang.Class<?> wildcardClass19 = charSequenceArray17.getClass();
        java.lang.reflect.Type[] typeArray20 = new java.lang.reflect.Type[] { wildcardClass9, wildcardClass19 };
        java.lang.String[] strArray22 = new java.lang.String[] { "" };
        java.lang.String[] strArray23 = new java.lang.String[] {};
        java.lang.String[] strArray24 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray22, strArray23);
        java.lang.String[] strArray25 = null;
        java.lang.String[] strArray26 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray23, strArray25);
        java.lang.CharSequence[] charSequenceArray28 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray29 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray23, charSequenceArray28);
        java.lang.Class<?> wildcardClass30 = charSequenceArray28.getClass();
        java.lang.reflect.Type[] typeArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray20, (java.lang.reflect.Type) wildcardClass30);
        java.lang.String[] strArray33 = new java.lang.String[] { "" };
        java.lang.String[] strArray34 = new java.lang.String[] {};
        java.lang.String[] strArray35 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray33, strArray34);
        java.lang.String[] strArray36 = null;
        java.lang.String[] strArray37 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray34, strArray36);
        java.lang.CharSequence[] charSequenceArray39 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray40 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray34, charSequenceArray39);
        java.lang.Class<?> wildcardClass41 = charSequenceArray39.getClass();
        java.lang.String[] strArray43 = new java.lang.String[] { "" };
        java.lang.String[] strArray44 = new java.lang.String[] {};
        java.lang.String[] strArray45 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray43, strArray44);
        java.lang.String[] strArray46 = null;
        java.lang.String[] strArray47 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray44, strArray46);
        java.lang.CharSequence[] charSequenceArray49 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray50 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray44, charSequenceArray49);
        java.lang.Class<?> wildcardClass51 = charSequenceArray49.getClass();
        java.lang.Class[] classArray53 = new java.lang.Class[3];
        @SuppressWarnings("unchecked")
        java.lang.Class<?>[] wildcardClassArray54 = (java.lang.Class<?>[]) classArray53;
        wildcardClassArray54[0] = wildcardClass30;
        wildcardClassArray54[1] = wildcardClass41;
        wildcardClassArray54[2] = wildcardClass51;
        java.lang.Class<?>[] wildcardClassArray61 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(wildcardClassArray54);
        java.lang.String[] strArray63 = new java.lang.String[] { "" };
        java.lang.String[] strArray64 = new java.lang.String[] {};
        java.lang.String[] strArray65 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray63, strArray64);
        java.lang.String[] strArray66 = null;
        java.lang.String[] strArray67 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray64, strArray66);
        java.lang.CharSequence[] charSequenceArray69 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray70 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray64, charSequenceArray69);
        java.lang.Class<?> wildcardClass71 = charSequenceArray69.getClass();
        java.lang.String[] strArray73 = new java.lang.String[] { "" };
        java.lang.String[] strArray74 = new java.lang.String[] {};
        java.lang.String[] strArray75 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray73, strArray74);
        java.lang.String[] strArray76 = null;
        java.lang.String[] strArray77 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray74, strArray76);
        java.lang.CharSequence[] charSequenceArray79 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray80 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray74, charSequenceArray79);
        java.lang.Class<?> wildcardClass81 = charSequenceArray79.getClass();
        java.lang.reflect.Type[] typeArray82 = new java.lang.reflect.Type[] { wildcardClass71, wildcardClass81 };
        java.lang.String[] strArray84 = new java.lang.String[] { "" };
        java.lang.String[] strArray85 = new java.lang.String[] {};
        java.lang.String[] strArray86 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray84, strArray85);
        java.lang.String[] strArray87 = null;
        java.lang.String[] strArray88 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray85, strArray87);
        java.lang.CharSequence[] charSequenceArray90 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray91 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray85, charSequenceArray90);
        java.lang.Class<?> wildcardClass92 = charSequenceArray90.getClass();
        java.lang.reflect.Type[] typeArray93 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(typeArray82, (java.lang.reflect.Type) wildcardClass92);
        java.lang.reflect.GenericDeclaration[] genericDeclarationArray94 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences((java.lang.reflect.GenericDeclaration[]) wildcardClassArray54, (java.lang.reflect.GenericDeclaration) wildcardClass92);
        java.lang.String str95 = org.apache.commons.lang3.ArrayUtils.toString((java.lang.Object) genericDeclarationArray94);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray17);
        org.junit.Assert.assertNotNull(charSequenceArray18);
        org.junit.Assert.assertArrayEquals(charSequenceArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertNotNull(typeArray20);
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray26);
        org.junit.Assert.assertArrayEquals(strArray26, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray28);
        org.junit.Assert.assertNotNull(charSequenceArray29);
        org.junit.Assert.assertArrayEquals(charSequenceArray29, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertNotNull(typeArray31);
        org.junit.Assert.assertArrayEquals(typeArray31, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(strArray33);
        org.junit.Assert.assertArrayEquals(strArray33, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray34);
        org.junit.Assert.assertArrayEquals(strArray34, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertArrayEquals(strArray35, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray37);
        org.junit.Assert.assertArrayEquals(strArray37, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray39);
        org.junit.Assert.assertNotNull(charSequenceArray40);
        org.junit.Assert.assertArrayEquals(charSequenceArray40, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass41);
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray44);
        org.junit.Assert.assertArrayEquals(strArray44, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray47);
        org.junit.Assert.assertArrayEquals(strArray47, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray49);
        org.junit.Assert.assertNotNull(charSequenceArray50);
        org.junit.Assert.assertArrayEquals(charSequenceArray50, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass51);
        org.junit.Assert.assertNotNull(classArray53);
        org.junit.Assert.assertArrayEquals(classArray53, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray54);
        org.junit.Assert.assertArrayEquals(wildcardClassArray54, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(wildcardClassArray61);
        org.junit.Assert.assertArrayEquals(wildcardClassArray61, new java.lang.Class[] { java.lang.CharSequence[].class, java.lang.CharSequence[].class, java.lang.CharSequence[].class });
        org.junit.Assert.assertNotNull(strArray63);
        org.junit.Assert.assertArrayEquals(strArray63, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray64);
        org.junit.Assert.assertArrayEquals(strArray64, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray65);
        org.junit.Assert.assertArrayEquals(strArray65, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray67);
        org.junit.Assert.assertArrayEquals(strArray67, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray69);
        org.junit.Assert.assertNotNull(charSequenceArray70);
        org.junit.Assert.assertArrayEquals(charSequenceArray70, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass71);
        org.junit.Assert.assertNotNull(strArray73);
        org.junit.Assert.assertArrayEquals(strArray73, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray74);
        org.junit.Assert.assertArrayEquals(strArray74, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray75);
        org.junit.Assert.assertArrayEquals(strArray75, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray77);
        org.junit.Assert.assertArrayEquals(strArray77, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray79);
        org.junit.Assert.assertNotNull(charSequenceArray80);
        org.junit.Assert.assertArrayEquals(charSequenceArray80, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass81);
        org.junit.Assert.assertNotNull(typeArray82);
        org.junit.Assert.assertNotNull(strArray84);
        org.junit.Assert.assertArrayEquals(strArray84, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray85);
        org.junit.Assert.assertArrayEquals(strArray85, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray86);
        org.junit.Assert.assertArrayEquals(strArray86, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray88);
        org.junit.Assert.assertArrayEquals(strArray88, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray90);
        org.junit.Assert.assertNotNull(charSequenceArray91);
        org.junit.Assert.assertArrayEquals(charSequenceArray91, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(wildcardClass92);
        org.junit.Assert.assertNotNull(typeArray93);
        org.junit.Assert.assertArrayEquals(typeArray93, new java.lang.reflect.Type[] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray94);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray94, new java.lang.Class[] {});
        org.junit.Assert.assertEquals("'" + str95 + "' != '" + "{}" + "'", str95, "{}");
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test250");
        java.lang.Long[] longArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray0, (long) 100);
        byte[] byteArray7 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray13 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray7, byteArray13);
        java.lang.Byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray7);
        java.util.BitSet bitSet17 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) longArray0, (java.lang.Object) byteArray15, (int) (short) 0);
        java.lang.Byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray15);
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet17);
        org.junit.Assert.assertEquals(bitSet17.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test251");
        java.lang.Short[] shortArray1 = new java.lang.Short[] { (short) 100 };
        short[] shortArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray1);
        java.lang.Short[] shortArray3 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray2);
        org.junit.Assert.assertNotNull(shortArray1);
        org.junit.Assert.assertArrayEquals(shortArray1, new java.lang.Short[] { (short) 100 });
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] { (short) 100 });
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new java.lang.Short[] { (short) 100 });
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test252");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        org.apache.commons.lang3.mutable.MutableInt mutableInt4 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int5 = mutableInt4.intValue();
        mutableInt4.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number8 = mutableInt4.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        mutableInt10.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number14 = mutableInt10.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int17 = mutableInt16.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt19 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int22 = mutableInt21.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt24 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int25 = mutableInt24.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt27 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray31 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray32 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray31;
        numberMutableArray32[0] = mutableInt19;
        numberMutableArray32[1] = mutableInt21;
        numberMutableArray32[2] = mutableInt24;
        numberMutableArray32[3] = mutableInt27;
        numberMutableArray32[4] = mutableInt29;
        org.apache.commons.lang3.mutable.MutableInt mutableInt44 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int45 = mutableInt44.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray46 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray32, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt44);
        int int47 = mutableInt16.compareTo(mutableInt44);
        double double48 = mutableInt16.doubleValue();
        java.lang.Integer int49 = mutableInt16.getValue();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray50 = new org.apache.commons.lang3.mutable.MutableInt[] { mutableInt1, mutableInt4, mutableInt10, mutableInt16 };
        org.apache.commons.lang3.mutable.MutableInt mutableInt52 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt52.decrement();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray54 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray50, mutableInt52);
        java.lang.Object[] objArray55 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) mutableIntArray50);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertEquals("'" + number8 + "' != '" + (-1) + "'", number8, (-1));
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertEquals("'" + number14 + "' != '" + (-1) + "'", number14, (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
        org.junit.Assert.assertNotNull(mutableArray31);
        org.junit.Assert.assertNotNull(numberMutableArray32);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 1 + "'", int45 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray46);
        org.junit.Assert.assertArrayEquals(numberMutableArray46, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + double48 + "' != '" + 1.0d + "'", double48 == 1.0d);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 1 + "'", int49 == 1);
        org.junit.Assert.assertNotNull(mutableIntArray50);
        org.junit.Assert.assertNotNull(mutableIntArray54);
        org.junit.Assert.assertNotNull(objArray55);
        org.junit.Assert.assertEquals(java.util.Arrays.deepToString(objArray55), "[2, -1, -1, 1]");
        org.junit.Assert.assertEquals(java.util.Arrays.toString(objArray55), "[2, -1, -1, 1]");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test253");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(strArray4);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test254");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt3 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int4 = mutableInt3.getAndIncrement();
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int7 = mutableInt6.intValue();
        mutableInt6.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number10 = mutableInt6.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt12 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int13 = mutableInt12.intValue();
        mutableInt12.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number16 = mutableInt12.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt18 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int19 = mutableInt18.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt23 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int24 = mutableInt23.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt26 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int27 = mutableInt26.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt29 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt31 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray33 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray34 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray33;
        numberMutableArray34[0] = mutableInt21;
        numberMutableArray34[1] = mutableInt23;
        numberMutableArray34[2] = mutableInt26;
        numberMutableArray34[3] = mutableInt29;
        numberMutableArray34[4] = mutableInt31;
        org.apache.commons.lang3.mutable.MutableInt mutableInt46 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int47 = mutableInt46.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray48 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray34, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt46);
        int int49 = mutableInt18.compareTo(mutableInt46);
        double double50 = mutableInt18.doubleValue();
        java.lang.Integer int51 = mutableInt18.getValue();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray52 = new org.apache.commons.lang3.mutable.MutableInt[] { mutableInt3, mutableInt6, mutableInt12, mutableInt18 };
        org.apache.commons.lang3.mutable.MutableInt mutableInt54 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt54.decrement();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray56 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray52, mutableInt54);
        int int57 = mutableInt1.addAndGet((java.lang.Number) mutableInt54);
        int int58 = mutableInt1.decrementAndGet();
        org.apache.commons.lang3.mutable.MutableInt mutableInt60 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt60.decrement();
        java.lang.Integer int62 = mutableInt60.getValue();
        int int63 = mutableInt1.compareTo(mutableInt60);
        int int65 = mutableInt1.getAndAdd((java.lang.Number) 0.0f);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertEquals("'" + number10 + "' != '" + (-1) + "'", number10, (-1));
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertEquals("'" + number16 + "' != '" + (-1) + "'", number16, (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 1 + "'", int24 == 1);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 1 + "'", int27 == 1);
        org.junit.Assert.assertNotNull(mutableArray33);
        org.junit.Assert.assertNotNull(numberMutableArray34);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 1 + "'", int47 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray48);
        org.junit.Assert.assertArrayEquals(numberMutableArray48, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertTrue("'" + double50 + "' != '" + 1.0d + "'", double50 == 1.0d);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 1 + "'", int51 == 1);
        org.junit.Assert.assertNotNull(mutableIntArray52);
        org.junit.Assert.assertNotNull(mutableIntArray56);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 1 + "'", int57 == 1);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test255");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        double[] doubleArray25 = org.apache.commons.lang3.ArrayUtils.add(doubleArray6, (double) (byte) 0);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray25);
        org.junit.Assert.assertArrayEquals(doubleArray25, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 0.0d }, 1.0E-15);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test256");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        int int13 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray11, (double) 0.0f);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray11, 5, (int) 'a', (int) (byte) 100);
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.clone(doubleArray11);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test257");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray6);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray6, 9, (int) 'a', (int) 'a');
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray6);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { (-1.0f), 32.0f, 100.0f, 1.0f, (-1.0f), 2.1474836E9f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test258");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, 10, (int) (short) 0);
        boolean boolean5 = org.apache.commons.lang3.ArrayUtils.contains(floatArray0, (float) (-2));
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test259");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray17, '4');
        char[] charArray23 = org.apache.commons.lang3.ArrayUtils.add(charArray17, (int) (byte) 1, ' ');
        char[] charArray26 = org.apache.commons.lang3.ArrayUtils.subarray(charArray17, (int) '#', (int) ' ');
        boolean boolean27 = org.apache.commons.lang3.ArrayUtils.isEmpty(charArray17);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "12) test259(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "5) test259(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', ' ', '4' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { '#', ' ', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray23);
// flaky "4) test259(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray23, new char[] { '#', ' ', ' ', 'a', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertArrayEquals(charArray26, new char[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test260");
        short[] shortArray0 = null;
        java.util.BitSet bitSet3 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray0, (short) 0, 2);
        org.junit.Assert.assertNotNull(bitSet3);
        org.junit.Assert.assertEquals(bitSet3.toString(), "{}");
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test261");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray7);
        org.apache.commons.lang3.ArrayUtils.reverse(doubleArray7);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 100.0d, (-1.0d), 1.0d, (-1.0d), 97.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test262");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        int int15 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) '4', 100, (double) 2);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test263");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray6, (short) 0);
        short[] shortArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(shortArray18, (short) (byte) 101);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test264");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        char[] charArray15 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray11, '#');
        java.util.BitSet bitSet18 = org.apache.commons.lang3.ArrayUtils.indexesOf(charArray15, '4', 2147483639);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray15);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { '#', '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(bitSet18);
        org.junit.Assert.assertEquals(bitSet18.toString(), "{}");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test265");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray22);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray17, byteArray22);
        java.lang.Byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray22);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new java.lang.Byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test266");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, 100);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test267");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray12);
        double[] doubleArray20 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray20, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray30 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray32 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray30, (double) 10L);
        double[] doubleArray33 = new double[] {};
        boolean boolean35 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray33, 0.0d);
        double[] doubleArray36 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray30, doubleArray33);
        double[] doubleArray37 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray20, doubleArray30);
        double[] doubleArray39 = org.apache.commons.lang3.ArrayUtils.add(doubleArray20, (double) 10L);
        int int40 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) shortArray13, (java.lang.Object) doubleArray20);
        org.apache.commons.lang3.ArrayUtils.reverse(doubleArray20, 10, 4);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray30);
        org.junit.Assert.assertArrayEquals(doubleArray30, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray32);
        org.junit.Assert.assertArrayEquals(doubleArray32, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray33);
        org.junit.Assert.assertArrayEquals(doubleArray33, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertArrayEquals(doubleArray37, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray39);
        org.junit.Assert.assertArrayEquals(doubleArray39, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test268");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        char[] charArray19 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray5, '#');
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray21 = org.apache.commons.lang3.ArrayUtils.remove(charArray19, 6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 6, Length: 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray5);
// flaky "6) test268(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "5) test268(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] { '4', ' ' });
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test269");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        long[] longArray8 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray3, (long) (byte) 1);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new long[] { 1L, 1L, 10L, 10L });
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test270");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, 10, (int) (short) 0);
        float[] floatArray5 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray0, (float) (short) -1);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { (-1.0f) }, (float) 1.0E-15);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test271");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        mutableInt1.decrement();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test272");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Object[] objArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) charArray3);
        int[] intArray11 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray11, (int) (short) 1);
        java.util.BitSet bitSet16 = org.apache.commons.lang3.ArrayUtils.indexesOf(intArray11, 100, (int) (byte) 100);
        int int17 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) charArray3, (java.lang.Object) 100);
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(objArray5);
        org.junit.Assert.assertArrayEquals(objArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertNotNull(bitSet16);
        org.junit.Assert.assertEquals(bitSet16.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test273");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        java.util.Random random7 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3, random7);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test274");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test275");
        java.lang.String[] strArray1 = new java.lang.String[] { "" };
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray1, strArray2);
        java.lang.String[] strArray4 = null;
        java.lang.String[] strArray5 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray2, strArray4);
        java.lang.CharSequence[] charSequenceArray7 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray8 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray2, charSequenceArray7);
        int int9 = org.apache.commons.lang3.ArrayUtils.getDimensions((java.lang.Object) strArray2);
        java.lang.String[] strArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(strArray2);
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray7);
        org.junit.Assert.assertNotNull(charSequenceArray8);
        org.junit.Assert.assertArrayEquals(charSequenceArray8, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test276");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        int int19 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray16, '4');
        org.junit.Assert.assertNotNull(charArray5);
// flaky "10) test276(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "6) test276(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', '4', ' ' });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test277");
        java.lang.Boolean[] booleanArray4 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray4);
        java.lang.Boolean[] booleanArray10 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray10);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray10);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(booleanArray5, booleanArray12);
        java.lang.Boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray12);
        org.junit.Assert.assertNotNull(booleanArray4);
        org.junit.Assert.assertArrayEquals(booleanArray4, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertArrayEquals(booleanArray10, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(booleanArray14);
        org.junit.Assert.assertArrayEquals(booleanArray14, new java.lang.Boolean[] { false, true, false, true });
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test278");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, 0.0d);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray14, (double) (byte) 100);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 0.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test279");
        char[] charArray6 = new char[] { '#', '4', ' ' };
        char[] charArray12 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray6, charArray12);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray6);
        char[] charArray17 = new char[] { ' ', 'a' };
        char[] charArray18 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray6, charArray17);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray18);
        char[] charArray21 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray18, '4');
        char[] charArray24 = org.apache.commons.lang3.ArrayUtils.add(charArray18, (int) (byte) 1, ' ');
        char[] charArray29 = new char[] { '#', '4', ' ' };
        char[] charArray35 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray36 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray29, charArray35);
        char[] charArray38 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray36, 'a');
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray36);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray40 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 100, charArray24, charArray36);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray6);
// flaky "13) test279(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray18);
// flaky "11) test279(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray18, new char[] { ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(charArray21);
// flaky "7) test279(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray21, new char[] { ' ', ' ', 'a', '#' });
        org.junit.Assert.assertNotNull(charArray24);
// flaky "6) test279(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray24, new char[] { ' ', ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray35);
        org.junit.Assert.assertArrayEquals(charArray35, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray36);
// flaky "7) test279(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray36, new char[] { 'a', '4', '#', '#', ' ', ' ', '4', '4' });
        org.junit.Assert.assertNotNull(charArray38);
        org.junit.Assert.assertArrayEquals(charArray38, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test280");
        float[][] floatArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.concat(floatArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local2>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test281");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        int[] intArray10 = org.apache.commons.lang3.ArrayUtils.subarray(intArray5, 2147483639, 0);
        int[] intArray12 = org.apache.commons.lang3.ArrayUtils.add(intArray5, (int) (byte) 1);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(intArray12, 4, 10);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new int[] {});
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new int[] { (-1), 35, (-1), 1, 1, 1 });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test282");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt("{false,true,false,true}");
            org.junit.Assert.fail("Expected exception of type java.lang.NumberFormatException; message: For input string: \"{false,true,false,true}\"");
        } catch (java.lang.NumberFormatException e) {
            // Expected exception.
        }
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test283");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray6);
        int int13 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray6, (short) (byte) 1, (int) (byte) 0);
        java.util.BitSet bitSet16 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray6, (short) (byte) 6, (int) (short) -1);
        int int18 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray6, (short) 1);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(bitSet16);
        org.junit.Assert.assertEquals(bitSet16.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 5 + "'", int18 == 5);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test284");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray4);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray23);
        byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray4, byteArray17);
        byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray4, (byte) 10);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test285");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        java.util.Random random6 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random6);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(booleanArray5);
        boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray5, false);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] { true, true, true });
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test286");
        char[] charArray6 = new char[] { '#', '4', ' ' };
        char[] charArray12 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray6, charArray12);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray6);
        char[] charArray17 = new char[] { ' ', 'a' };
        char[] charArray18 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray6, charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray6, '#');
        char[] charArray25 = new char[] { '#', '4', ' ' };
        char[] charArray31 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray32 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray25, charArray31);
        char[] charArray34 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray32, 'a');
        char[] charArray37 = org.apache.commons.lang3.ArrayUtils.subarray(charArray34, 5, (int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray38 = org.apache.commons.lang3.ArrayUtils.insert((int) 'a', charArray20, charArray37);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 97, Length: 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray6);
// flaky "14) test286(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray18);
// flaky "12) test286(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray18, new char[] { ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertNotNull(charArray20);
// flaky "8) test286(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray20, new char[] { ' ', '4' });
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray32);
        org.junit.Assert.assertArrayEquals(charArray32, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray37);
        org.junit.Assert.assertArrayEquals(charArray37, new char[] { '4', ' ' });
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test287");
        long[] longArray0 = null;
        long[] longArray3 = org.apache.commons.lang3.ArrayUtils.subarray(longArray0, (int) '#', (int) (byte) -1);
        org.junit.Assert.assertNull(longArray3);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test288");
        int[] intArray5 = new int[] { (-1), '#', (byte) -1, (byte) 1, (byte) 1 };
        int[] intArray7 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray5, (int) (short) 1);
        int int10 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(intArray5, (int) 'a', (int) (byte) 1);
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(intArray5, (int) (byte) 101);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] { (-1), 35, (-1), 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new int[] { (-1), 35, (-1), 1 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{}");
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test289");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        mutableInt1.setValue(3);
        double double5 = mutableInt1.doubleValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + double5 + "' != '" + 3.0d + "'", double5 == 3.0d);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test290");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        org.apache.commons.lang3.ArrayUtils.reverse(charArray5);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray5);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "15) test290(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "9) test290(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '4', '#' });
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test291");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray6);
        short[] shortArray17 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray17, (int) '#', 1);
        short[] shortArray23 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray17, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray24 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray23);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isEquals((java.lang.Object) shortArray6, (java.lang.Object) shortArray24);
        org.junit.Assert.assertNotNull(shortArray6);
// flaky "16) test291(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 1, (short) -1, (short) -1, (short) 1, (short) 100, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] {});
        org.junit.Assert.assertNotNull(shortArray24);
        org.junit.Assert.assertArrayEquals(shortArray24, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test292");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray4 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray1, true);
        boolean[][] booleanArray5 = new boolean[][] {};
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray5);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray6);
        int int10 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray6, true, (int) '4');
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray6);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.removeElements(booleanArray1, booleanArray6);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray5);
        org.junit.Assert.assertArrayEquals(booleanArray5, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test293");
        long[] longArray2 = new long[] { 100, 2147483639 };
        org.apache.commons.lang3.ArrayUtils.shift(longArray2, (int) (byte) 0);
        long[] longArray8 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray8, (int) (byte) 100);
        java.lang.Long[] longArray11 = org.apache.commons.lang3.ArrayUtils.toObject(longArray8);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray8);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray8, 1L);
        long[] longArray15 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray2, longArray14);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray15);
        org.junit.Assert.assertArrayEquals(longArray15, new long[] { 100L, 2147483639L });
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test294");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isSorted(longArray14);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test295");
        int[] intArray6 = new int[] { (byte) 100, (byte) 0, (short) 100, 2147483639, (short) 1, (byte) 1 };
        int[][] intArray7 = new int[][] { intArray6 };
        int[] intArray9 = new int[] { (short) 10 };
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray9, random10);
        int[][] intArray12 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray7, intArray9);
        int[] intArray14 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray9, (int) '#');
        int int17 = org.apache.commons.lang3.ArrayUtils.indexOf(intArray9, 10, 6);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 100, 0, 100, 2147483639, 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new int[] { 10 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test296");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray10);
        short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(shortArray10, (short) (byte) 0);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test297");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray17, '4');
        char[] charArray23 = org.apache.commons.lang3.ArrayUtils.add(charArray17, (int) (byte) 1, ' ');
        org.apache.commons.lang3.ArrayUtils.reverse(charArray17, (int) (byte) 1, (int) (short) 100);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "13) test297(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "10) test297(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', '4', '#', 'a', ' ' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(charArray20);
// flaky "8) test297(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray20, new char[] { ' ', ' ', 'a', '#' });
        org.junit.Assert.assertNotNull(charArray23);
// flaky "7) test297(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray23, new char[] { ' ', ' ', ' ', 'a', '#', '4' });
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test298");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.add(shortArray6, (short) (byte) 10);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray18, (int) (short) 0, 10);
        short[] shortArray24 = org.apache.commons.lang3.ArrayUtils.add(shortArray18, (int) (byte) 1, (short) 100);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray21);
        org.junit.Assert.assertArrayEquals(shortArray21, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray24);
        org.junit.Assert.assertArrayEquals(shortArray24, new short[] { (short) -1, (short) 100, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10 });
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test299");
        int[] intArray1 = new int[] { (short) 10 };
        java.util.Random random2 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray1, random2);
        int[] intArray5 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray1, (int) (short) 10);
        int[] intArray8 = org.apache.commons.lang3.ArrayUtils.subarray(intArray1, (int) (byte) 101, (int) '#');
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] {});
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] {});
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test300");
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray5, byteArray11);
        java.lang.Byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray5);
        byte[] byteArray18 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray24 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray18, byteArray24);
        java.lang.Byte[] byteArray26 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray18);
        byte[] byteArray31 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray37 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean38 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray31, byteArray37);
        byte[] byteArray39 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray18, byteArray31);
        byte[] byteArray40 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 0, byteArray5, byteArray18);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray18, (int) (short) 1, (-1), (int) '4');
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) -1, (byte) 100, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0, (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test301");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isEmpty(floatArray6);
        // The following exception was thrown during execution in test generation
        try {
            float[] floatArray13 = org.apache.commons.lang3.ArrayUtils.remove(floatArray6, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 100, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test302");
        java.lang.Float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_OBJECT_ARRAY;
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new java.lang.Float[] {});
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test303");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray5, (float) 2147483639);
        float[] floatArray17 = org.apache.commons.lang3.ArrayUtils.add(floatArray15, (float) 9);
        java.util.BitSet bitSet19 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray17, (float) (short) 0);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray17);
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f, 9.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet19);
        org.junit.Assert.assertEquals(bitSet19.toString(), "{1, 4}");
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test304");
        double[] doubleArray0 = null;
        int int3 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray0, (double) 10L, (double) (short) 100);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test305");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.remove(floatArray5, 3);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray5, 0, (int) (short) -1, 10);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray5, 6, (int) (byte) 1);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test306");
        float[] floatArray0 = null;
        int int2 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray0, (float) 5);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test307");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        java.util.BitSet bitSet16 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray10, (byte) 0, 10);
        java.util.BitSet bitSet18 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray10, (byte) 1);
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 0);
        byte[] byteArray25 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray31 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean32 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray25, byteArray31);
        byte[] byteArray34 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray31, (byte) 10);
        int int36 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray31, (byte) 10);
        byte[] byteArray38 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray31, (byte) 10);
        byte[] byteArray43 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean44 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray43);
        boolean boolean45 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray38, byteArray43);
        int int47 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray38, (byte) -1);
        byte[] byteArray48 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray20, byteArray38);
        java.util.BitSet bitSet50 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray48, (byte) 100);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet16);
        org.junit.Assert.assertEquals(bitSet16.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet18);
        org.junit.Assert.assertEquals(bitSet18.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 3 + "'", int47 == 3);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet50);
        org.junit.Assert.assertEquals(bitSet50.toString(), "{1, 6}");
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test308");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray6);
        float[] floatArray17 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet20 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray17, (float) (short) 0, (int) (short) -1);
        float[] floatArray21 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray21, 10, (int) (short) 0);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray17, floatArray21);
        float[] floatArray27 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray17, (float) 2147483639);
        float[] floatArray29 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray27, (float) 'a');
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray6, floatArray29);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(floatArray17);
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet20);
        org.junit.Assert.assertEquals(bitSet20.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray21);
        org.junit.Assert.assertArrayEquals(floatArray21, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(floatArray27);
        org.junit.Assert.assertArrayEquals(floatArray27, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray29);
        org.junit.Assert.assertArrayEquals(floatArray29, new float[] { 97.0f, 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test309");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((java.lang.Number) 100.0d);
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test310");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.contains(charArray17, ' ');
        org.junit.Assert.assertNotNull(charArray5);
// flaky "17) test310(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '4', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "14) test310(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '4', '#' });
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test311");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int26 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) (short) 1, (int) '4');
        int int29 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) 100.0f, 9);
        double[] doubleArray32 = org.apache.commons.lang3.ArrayUtils.subarray(doubleArray16, 3, 10);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 2 + "'", int26 == 2);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 4 + "'", int29 == 4);
        org.junit.Assert.assertNotNull(doubleArray32);
        org.junit.Assert.assertArrayEquals(doubleArray32, new double[] { (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test312");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray7);
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray7, (double) 10L, 0, (double) (byte) 10);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{2}");
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test313");
        float[] floatArray3 = new float[] { 1L, 100, 4 };
        float[] floatArray7 = new float[] { 1L, 100, 4 };
        float[][] floatArray8 = new float[][] { floatArray3, floatArray7 };
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.concat(floatArray8);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] { 1.0f, 100.0f, 4.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] { 1.0f, 100.0f, 4.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray8);
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] { 1.0f, 100.0f, 4.0f, 1.0f, 100.0f, 4.0f }, (float) 1.0E-15);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test314");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(charArray17, '4');
        int int22 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray20, 'a');
        org.junit.Assert.assertNotNull(charArray5);
// flaky "15) test314(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "11) test314(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', ' ', '#' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(charArray20);
// flaky "9) test314(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray20, new char[] { ' ', 'a', ' ', '#' });
// flaky "8) test314(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test315");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        byte[] byteArray14 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray10);
        int int17 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) -1, 0);
        org.apache.commons.lang3.ArrayUtils.reverse(byteArray10, (int) (short) 100, 0);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 3 + "'", int17 == 3);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test316");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        java.lang.Double[] doubleArray24 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray6);
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray24, 9, 0, (int) (byte) 0);
        org.apache.commons.lang3.ArrayUtils.reverse((java.lang.Object[]) doubleArray24);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray24);
        org.junit.Assert.assertArrayEquals(doubleArray24, new java.lang.Double[] { (-1.0d), 10.0d, 10.0d, 0.0d, 100.0d, 1.0d });
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test317");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray6);
        java.util.BitSet bitSet13 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (byte) 10);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray6, (float) (byte) -1);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(bitSet13);
        org.junit.Assert.assertEquals(bitSet13.toString(), "{}");
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] { 2.1474836E9f, 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test318");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        java.lang.Double[] doubleArray10 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray9);
        int int14 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray9, (double) (byte) 6, (int) (byte) 101, 1.0d);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray10);
        org.junit.Assert.assertArrayEquals(doubleArray10, new java.lang.Double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test319");
        short[] shortArray0 = new short[] {};
        short[] shortArray1 = new short[] {};
        short[] shortArray2 = new short[] {};
        short[] shortArray3 = new short[] {};
        short[] shortArray4 = new short[] {};
        short[] shortArray5 = new short[] {};
        short[][] shortArray6 = new short[][] { shortArray0, shortArray1, shortArray2, shortArray3, shortArray4, shortArray5 };
        short[] shortArray7 = org.apache.commons.lang3.ArrayUtils.concat(shortArray6);
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertNotNull(shortArray1);
        org.junit.Assert.assertArrayEquals(shortArray1, new short[] {});
        org.junit.Assert.assertNotNull(shortArray2);
        org.junit.Assert.assertArrayEquals(shortArray2, new short[] {});
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new short[] {});
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] {});
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] {});
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test320");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        int int4 = mutableInt1.addAndGet((-2));
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test321");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray12);
        short[] shortArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray13);
        java.util.Random random15 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) shortArray13, random15);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new short[] {});
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test322");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        char[] charArray22 = new char[] { '#', '4', ' ' };
        char[] charArray28 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray29 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray22, charArray28);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(charArray17, charArray29);
        org.apache.commons.lang3.ArrayUtils.swap(charArray29, 3, 2147483639);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray36 = org.apache.commons.lang3.ArrayUtils.add(charArray29, (int) (short) 10, '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 10, Length: 8");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray5);
// flaky "16) test322(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "12) test322(org.apache.commons.lang3.ArrayUtilsRandoopTest0)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', ' ', 'a', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray28);
        org.junit.Assert.assertArrayEquals(charArray28, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test323");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        java.lang.Boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray6);
        java.util.Random random11 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray6, random11);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertArrayEquals(booleanArray10, new java.lang.Boolean[] { true, true, true, false, true });
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test324");
        double[] doubleArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_DOUBLE_ARRAY;
        org.junit.Assert.assertNotNull(doubleArray0);
        org.junit.Assert.assertArrayEquals(doubleArray0, new double[] {}, 1.0E-15);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test325");
        java.lang.String[] strArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_STRING_ARRAY;
        int int1 = org.apache.commons.lang3.ArrayUtils.getLength((java.lang.Object) strArray0);
        org.junit.Assert.assertNotNull(strArray0);
        org.junit.Assert.assertArrayEquals(strArray0, new java.lang.String[] {});
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test326");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray4 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray1, true);
        boolean[][] booleanArray5 = new boolean[][] {};
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray5);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray6);
        int int10 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray6, true, (int) '4');
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray6);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.removeElements(booleanArray1, booleanArray6);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.remove(booleanArray6, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 0, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray5);
        org.junit.Assert.assertArrayEquals(booleanArray5, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] {});
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test327");
        long[] longArray1 = new long[] { (byte) 10 };
        long[] longArray3 = new long[] { (byte) 10 };
        long[] longArray5 = new long[] { (byte) 10 };
        long[] longArray7 = new long[] { (byte) 10 };
        long[] longArray9 = new long[] { (byte) 10 };
        long[][] longArray10 = new long[][] { longArray1, longArray3, longArray5, longArray7, longArray9 };
        long[] longArray15 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray15, (int) (byte) 100);
        long[] longArray19 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray15, (long) (byte) 1);
        long[] longArray23 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray23, (int) (byte) 100);
        long[] longArray26 = org.apache.commons.lang3.ArrayUtils.addAll(longArray19, longArray23);
        int int28 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray26, (long) 1);
        long[] longArray32 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray32, (int) (byte) 100);
        long[] longArray36 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray32, (long) (byte) 1);
        long[] longArray40 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray40, (int) (byte) 100);
        long[] longArray43 = org.apache.commons.lang3.ArrayUtils.addAll(longArray36, longArray40);
        org.apache.commons.lang3.ArrayUtils.shift(longArray43, 10);
        long[] longArray46 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray26, longArray43);
        long[][] longArray47 = org.apache.commons.lang3.ArrayUtils.add(longArray10, (int) (short) 1, longArray46);
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertNotNull(longArray15);
        org.junit.Assert.assertArrayEquals(longArray15, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray19);
        org.junit.Assert.assertArrayEquals(longArray19, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray23);
        org.junit.Assert.assertArrayEquals(longArray23, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray26);
        org.junit.Assert.assertArrayEquals(longArray26, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 2 + "'", int28 == 2);
        org.junit.Assert.assertNotNull(longArray32);
        org.junit.Assert.assertArrayEquals(longArray32, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray36);
        org.junit.Assert.assertArrayEquals(longArray36, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray40);
        org.junit.Assert.assertArrayEquals(longArray40, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray43);
        org.junit.Assert.assertArrayEquals(longArray43, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray46);
        org.junit.Assert.assertArrayEquals(longArray46, new long[] {});
        org.junit.Assert.assertNotNull(longArray47);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test328");
        short[] shortArray5 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray5);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 0);
        org.apache.commons.lang3.ArrayUtils.shift(shortArray5, 3);
        // The following exception was thrown during execution in test generation
        try {
            short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 2147483639);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 2147483639, Length: 5");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 10, (short) -1, (short) 100, (short) -1, (short) -1 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test329");
        short[] shortArray7 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray7, (int) '#', 1);
        short[] shortArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray7);
        short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(shortArray11, (short) 10);
        java.util.Random random14 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray13, random14);
        short[] shortArray22 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray22, (int) '#', 1);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray22);
        int int29 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray22, (short) (byte) 1, (int) (byte) 0);
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray22, (int) (byte) -1, (int) (short) 0);
        short[] shortArray33 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 0, shortArray13, shortArray22);
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] { (short) 10, (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10, (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test330");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray4, (int) (short) 1);
        byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray4, (byte) 100);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 0, (byte) -1, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 0, (byte) -1 });
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test331");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray6);
        java.util.BitSet bitSet13 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (byte) 10);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.add(floatArray6, (float) 10);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(bitSet13);
        org.junit.Assert.assertEquals(bitSet13.toString(), "{}");
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f), 10.0f }, (float) 1.0E-15);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test332");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        java.util.Random random12 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray10, random12);
        long[] longArray17 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray17, (int) (byte) 100);
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray17, (long) (byte) 1);
        long[] longArray25 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray25, (int) (byte) 100);
        long[] longArray28 = org.apache.commons.lang3.ArrayUtils.addAll(longArray21, longArray25);
        int int30 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray28, (long) 1);
        long[] longArray34 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray34, (int) (byte) 100);
        long[] longArray38 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray34, (long) (byte) 1);
        long[] longArray42 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray42, (int) (byte) 100);
        long[] longArray45 = org.apache.commons.lang3.ArrayUtils.addAll(longArray38, longArray42);
        org.apache.commons.lang3.ArrayUtils.shift(longArray45, 10);
        long[] longArray48 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray28, longArray45);
        int int50 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray45, (long) (short) 100);
        boolean boolean51 = org.apache.commons.lang3.ArrayUtils.isSameType((java.lang.Object) charArray10, (java.lang.Object) longArray45);
        java.util.BitSet bitSet53 = org.apache.commons.lang3.ArrayUtils.indexesOf(charArray10, 'a');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 2 + "'", int30 == 2);
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray38);
        org.junit.Assert.assertArrayEquals(longArray38, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray42);
        org.junit.Assert.assertArrayEquals(longArray42, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray45);
        org.junit.Assert.assertArrayEquals(longArray45, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray48);
        org.junit.Assert.assertArrayEquals(longArray48, new long[] {});
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + (-1) + "'", int50 == (-1));
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(bitSet53);
        org.junit.Assert.assertEquals(bitSet53.toString(), "{1}");
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test333");
        long[] longArray4 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 100);
        long[] longArray8 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray4, (long) (byte) 1);
        long[] longArray12 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray12, (int) (byte) 100);
        long[] longArray15 = org.apache.commons.lang3.ArrayUtils.addAll(longArray8, longArray12);
        long[] longArray19 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray19, (int) (byte) 100);
        java.lang.Long[] longArray22 = org.apache.commons.lang3.ArrayUtils.toObject(longArray19);
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray19);
        long[] longArray25 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray19, 1L);
        long[] longArray26 = org.apache.commons.lang3.ArrayUtils.insert(0, longArray15, longArray19);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray12);
        org.junit.Assert.assertArrayEquals(longArray12, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray15);
        org.junit.Assert.assertArrayEquals(longArray15, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray19);
        org.junit.Assert.assertArrayEquals(longArray19, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray22);
        org.junit.Assert.assertArrayEquals(longArray22, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray26);
        org.junit.Assert.assertArrayEquals(longArray26, new long[] { 1L, 10L, 10L, 10L, 10L, 1L, 10L, 10L });
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test334");
        java.lang.Object[] objArray0 = null;
        java.util.Map<java.lang.Object, java.lang.Object> objMap1 = org.apache.commons.lang3.ArrayUtils.toMap(objArray0);
        org.junit.Assert.assertNull(objMap1);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest0.test335");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        org.apache.commons.lang3.ArrayUtils.shift(shortArray15, 4, (-1), (int) (byte) 0);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
    }
}
