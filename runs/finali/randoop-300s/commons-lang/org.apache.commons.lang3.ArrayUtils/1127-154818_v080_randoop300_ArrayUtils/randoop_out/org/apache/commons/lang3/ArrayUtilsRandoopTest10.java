package org.apache.commons.lang3;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ArrayUtilsRandoopTest10 {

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
    public void test5001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5001");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray4, (int) (short) 1);
        byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray4, (byte) 100);
        org.apache.commons.lang3.ArrayUtils.reverse(byteArray15);
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray21);
        byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray21, (int) (short) 0, 2147483639);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray21, (-3), (int) (short) -1, 56);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray15, byteArray21);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 0, (byte) -1, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) -1, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test5002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5002");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.remove(shortArray6, 5);
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray12);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray12, (-2147483635), 57);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
// flaky "1) test5002(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 10, (short) 1, (short) -1, (short) -1, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray16);
// flaky "1) test5002(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(shortArray16, new short[] { (short) 10, (short) 1, (short) -1, (short) -1, (short) 100 });
    }

    @Test
    public void test5003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5003");
        java.lang.Float[] floatArray0 = null;
        java.lang.Float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new java.lang.Float[] {});
    }

    @Test
    public void test5004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5004");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        java.lang.Long[] longArray14 = org.apache.commons.lang3.ArrayUtils.toObject(longArray11);
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray11);
        long[] longArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray11, 1L);
        java.util.BitSet bitSet19 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray11, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray11, (int) ' ', 4, 2);
        long[] longArray27 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray27, (int) (byte) 100);
        long[] longArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray27, (long) (byte) 1);
        java.util.BitSet bitSet33 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray27, (long) 4);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.addAll(longArray11, longArray27);
        long[] longArray35 = org.apache.commons.lang3.ArrayUtils.addAll(longArray3, longArray11);
        java.util.Random random36 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray11, random36);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet19);
        org.junit.Assert.assertEquals(bitSet19.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet33);
        org.junit.Assert.assertEquals(bitSet33.toString(), "{}");
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] { 1L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray35);
        org.junit.Assert.assertArrayEquals(longArray35, new long[] { 1L, 10L, 10L, 1L, 10L, 10L });
    }

    @Test
    public void test5005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5005");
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
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(booleanArray12);
        int int16 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray12, false, 9);
        boolean[] booleanArray17 = null;
        boolean[] booleanArray19 = org.apache.commons.lang3.ArrayUtils.add(booleanArray17, true);
        int int22 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray19, false, 1);
        boolean[] booleanArray25 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray19, (int) (byte) 5, 1);
        boolean[] booleanArray26 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray12, booleanArray19);
        java.util.BitSet bitSet28 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray19, false);
        boolean[] booleanArray30 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray19, false);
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
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true });
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertNotNull(booleanArray25);
        assertBooleanArrayEquals(booleanArray25, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { true });
        org.junit.Assert.assertNotNull(bitSet28);
        org.junit.Assert.assertEquals(bitSet28.toString(), "{}");
        org.junit.Assert.assertNotNull(booleanArray30);
        assertBooleanArrayEquals(booleanArray30, new boolean[] { true });
    }

    @Test
    public void test5006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5006");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        java.util.Random random6 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random6);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray5, 6, 10, 1);
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
// flaky "2) test5006(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, false, true });
    }

    @Test
    public void test5007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5007");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt1.decrement();
        java.lang.Integer int3 = mutableInt1.getValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt5 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int6 = mutableInt5.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt8 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt13 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int14 = mutableInt13.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt18 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray20 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray21 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray20;
        numberMutableArray21[0] = mutableInt8;
        numberMutableArray21[1] = mutableInt10;
        numberMutableArray21[2] = mutableInt13;
        numberMutableArray21[3] = mutableInt16;
        numberMutableArray21[4] = mutableInt18;
        org.apache.commons.lang3.mutable.MutableInt mutableInt33 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int34 = mutableInt33.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray35 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray21, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt33);
        int int36 = mutableInt5.compareTo(mutableInt33);
        int int37 = mutableInt1.compareTo(mutableInt33);
        int int38 = mutableInt1.getAndIncrement();
        int int40 = mutableInt1.getAndAdd(102);
        mutableInt1.add(0);
        double double43 = mutableInt1.doubleValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt45 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int46 = mutableInt45.getAndIncrement();
        mutableInt45.subtract((java.lang.Number) 6);
        mutableInt45.subtract(1);
        mutableInt45.add(0);
        int int53 = mutableInt45.getAndDecrement();
        java.lang.Integer int54 = mutableInt45.toInteger();
        int int55 = mutableInt45.decrementAndGet();
        mutableInt1.setValue((java.lang.Number) int55);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertNotNull(mutableArray20);
        org.junit.Assert.assertNotNull(numberMutableArray21);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 1 + "'", int34 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray35);
        org.junit.Assert.assertArrayEquals(numberMutableArray35, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 1 + "'", int40 == 1);
        org.junit.Assert.assertTrue("'" + double43 + "' != '" + 103.0d + "'", double43 == 103.0d);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 1 + "'", int46 == 1);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + (-5) + "'", int53 == (-5));
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-6) + "'", int54 == (-6));
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + (-7) + "'", int55 == (-7));
    }

    @Test
    public void test5008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5008");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) 100, 1);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray8, (int) '#', 9);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) 2);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) (short) 100, (double) 2147483639);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) (short) 1, (double) '4');
        double[] doubleArray28 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray30 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray28, (double) 10L);
        double[] doubleArray32 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray30, 4);
        boolean boolean33 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray30);
        double[] doubleArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(doubleArray8, doubleArray30);
        double[] doubleArray36 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray30, (double) 99);
        int int38 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray36, (double) 112);
        java.util.BitSet bitSet41 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray36, (double) 98, (int) (short) 4);
        double[] doubleArray42 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray36);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray30);
        org.junit.Assert.assertArrayEquals(doubleArray30, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray32);
        org.junit.Assert.assertArrayEquals(doubleArray32, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 10.0d, 0.0d, 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + (-1) + "'", int38 == (-1));
        org.junit.Assert.assertNotNull(bitSet41);
        org.junit.Assert.assertEquals(bitSet41.toString(), "{}");
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test5009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5009");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        char[] charArray16 = org.apache.commons.lang3.ArrayUtils.subarray(charArray13, 5, (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray16);
        org.apache.commons.lang3.ArrayUtils.swap(charArray16, 112, (-3), (int) (short) 100);
        char[] charArray23 = org.apache.commons.lang3.ArrayUtils.add(charArray16, 'a');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
// flaky "2) test5009(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', '4' });
        org.junit.Assert.assertNotNull(charArray23);
// flaky "1) test5009(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray23, new char[] { ' ', '4', 'a' });
    }

    @Test
    public void test5010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5010");
        java.lang.Float[] floatArray0 = new java.lang.Float[] {};
        java.lang.Float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        float[] floatArray3 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray0, (float) (byte) -1);
        java.lang.Float[] floatArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        float[] floatArray5 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray4);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray5, 100, (int) '#');
        int int11 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray5, (float) (short) -55, 189);
        float[] floatArray14 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray5, (int) (byte) 2, 43);
        float[] floatArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(floatArray14, (float) 203);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray4);
        org.junit.Assert.assertArrayEquals(floatArray4, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(floatArray14);
        org.junit.Assert.assertArrayEquals(floatArray14, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray16);
        org.junit.Assert.assertArrayEquals(floatArray16, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test5011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5011");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, true, (int) '4');
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray1);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isEmpty(booleanArray1);
        boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray1, (int) (byte) 1, 0);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray1);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(booleanArray10);
        assertBooleanArrayEquals(booleanArray10, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test5012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5012");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        java.util.BitSet bitSet11 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray6, false);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.contains(booleanArray6, false);
        int int16 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, 9);
        boolean[] booleanArray18 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray6, false);
        boolean[] booleanArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray6, false);
        boolean[] booleanArray22 = org.apache.commons.lang3.ArrayUtils.add(booleanArray20, true);
        org.apache.commons.lang3.ArrayUtils.reverse(booleanArray20, (int) (short) -55, 3);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(bitSet11);
        org.junit.Assert.assertEquals(bitSet11.toString(), "{3}");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 3 + "'", int16 == 3);
        org.junit.Assert.assertNotNull(booleanArray18);
        assertBooleanArrayEquals(booleanArray18, new boolean[] { false, true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { true, true, true, true });
        org.junit.Assert.assertNotNull(booleanArray22);
        assertBooleanArrayEquals(booleanArray22, new boolean[] { true, true, true, true, true });
    }

    @Test
    public void test5013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5013");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt(5);
        float float2 = mutableInt1.floatValue();
        mutableInt1.setValue(54);
        org.apache.commons.lang3.mutable.MutableInt mutableInt6 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt6.decrement();
        mutableInt6.decrement();
        int int9 = mutableInt6.getAndDecrement();
        mutableInt1.setValue((java.lang.Number) int9);
        org.junit.Assert.assertTrue("'" + float2 + "' != '" + 5.0f + "'", float2 == 5.0f);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
    }

    @Test
    public void test5014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5014");
        java.lang.reflect.GenericDeclaration[][][][][] genericDeclarationArray0 = new java.lang.reflect.GenericDeclaration[][][][][] {};
        java.lang.reflect.GenericDeclaration[][][][][] genericDeclarationArray1 = new java.lang.reflect.GenericDeclaration[][][][][] {};
        java.lang.reflect.GenericDeclaration[][][][][] genericDeclarationArray2 = new java.lang.reflect.GenericDeclaration[][][][][] {};
        java.lang.reflect.GenericDeclaration[][][][][][] genericDeclarationArray3 = new java.lang.reflect.GenericDeclaration[][][][][][] { genericDeclarationArray0, genericDeclarationArray1, genericDeclarationArray2 };
        java.lang.reflect.GenericDeclaration[][][][][][] genericDeclarationArray4 = org.apache.commons.lang3.ArrayUtils.toArray(genericDeclarationArray3);
        org.junit.Assert.assertNotNull(genericDeclarationArray0);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray0, new java.lang.reflect.GenericDeclaration[][][][][] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray1);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray1, new java.lang.reflect.GenericDeclaration[][][][][] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray2);
        org.junit.Assert.assertArrayEquals(genericDeclarationArray2, new java.lang.reflect.GenericDeclaration[][][][][] {});
        org.junit.Assert.assertNotNull(genericDeclarationArray3);
        org.junit.Assert.assertNotNull(genericDeclarationArray4);
    }

    @Test
    public void test5015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5015");
        boolean[] booleanArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray0, false);
        boolean[] booleanArray4 = org.apache.commons.lang3.ArrayUtils.remove(booleanArray2, (int) (short) 0);
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray4, true);
        org.apache.commons.lang3.ArrayUtils.swap(booleanArray4, 85, 101);
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true });
    }

    @Test
    public void test5016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5016");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray5, (float) 2147483639);
        float[] floatArray17 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray5, (float) 2147483640);
        java.lang.Float[] floatArray18 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray5);
        java.lang.Float[] floatArray19 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray18);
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
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray18);
        org.junit.Assert.assertArrayEquals(floatArray18, new java.lang.Float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f });
        org.junit.Assert.assertNotNull(floatArray19);
        org.junit.Assert.assertArrayEquals(floatArray19, new java.lang.Float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f });
    }

    @Test
    public void test5017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5017");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) 100, 1);
        double[] doubleArray18 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray18, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray28 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray30 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray28, (double) 10L);
        double[] doubleArray31 = new double[] {};
        boolean boolean33 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray31, 0.0d);
        double[] doubleArray34 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray28, doubleArray31);
        double[] doubleArray35 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray18, doubleArray28);
        java.util.BitSet bitSet38 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray35, (double) 0L, 0.0d);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray35, 2147483640);
        double[] doubleArray42 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray35, (double) (-1));
        double[] doubleArray43 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray8, doubleArray42);
        boolean boolean44 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray42);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray42, 6);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray30);
        org.junit.Assert.assertArrayEquals(doubleArray30, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray31);
        org.junit.Assert.assertArrayEquals(doubleArray31, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray35);
        org.junit.Assert.assertArrayEquals(doubleArray35, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet38);
        org.junit.Assert.assertEquals(bitSet38.toString(), "{2}");
        org.junit.Assert.assertNotNull(doubleArray42);
        org.junit.Assert.assertArrayEquals(doubleArray42, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray43);
        org.junit.Assert.assertArrayEquals(doubleArray43, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d, 97.0d, 1.0d, (-1.0d), 100.0d, 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test5018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5018");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, 10, (int) (short) 0);
        float[] floatArray5 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray0, (float) (short) -1);
        float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.add(floatArray0, (float) 5);
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray7, (float) 95);
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray7, random10);
        float[] floatArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray7, (float) 4);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray7, (int) (byte) -5, 7);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] { 5.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
        org.junit.Assert.assertNotNull(floatArray13);
        org.junit.Assert.assertArrayEquals(floatArray13, new float[] { 4.0f, 5.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5019");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray11, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.add(doubleArray11, 100.0d);
        double[] doubleArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray15, (double) 0.0f);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray17, (double) 4);
        double[] doubleArray20 = org.apache.commons.lang3.ArrayUtils.clone(doubleArray17);
        java.lang.Double[] doubleArray21 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray20);
        double[] doubleArray22 = null;
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isSameLength(doubleArray20, doubleArray22);
        int int27 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray22, (-2.0d), 9, (double) 102);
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
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray21);
        org.junit.Assert.assertArrayEquals(doubleArray21, new java.lang.Double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 100.0d });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
    }

    @Test
    public void test5020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5020");
        org.apache.commons.lang3.ArrayUtils arrayUtils0 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils1 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils2 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils3 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray4 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils0, arrayUtils1, arrayUtils2, arrayUtils3 };
        org.apache.commons.lang3.ArrayUtils arrayUtils5 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils6 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils7 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils8 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray9 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils5, arrayUtils6, arrayUtils7, arrayUtils8 };
        org.apache.commons.lang3.ArrayUtils[][] arrayUtilsArray10 = new org.apache.commons.lang3.ArrayUtils[][] { arrayUtilsArray4, arrayUtilsArray9 };
        org.apache.commons.lang3.ArrayUtils arrayUtils11 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils12 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils13 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils14 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray15 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils11, arrayUtils12, arrayUtils13, arrayUtils14 };
        org.apache.commons.lang3.ArrayUtils arrayUtils16 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils17 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils18 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils19 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray20 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils16, arrayUtils17, arrayUtils18, arrayUtils19 };
        org.apache.commons.lang3.ArrayUtils[][] arrayUtilsArray21 = new org.apache.commons.lang3.ArrayUtils[][] { arrayUtilsArray15, arrayUtilsArray20 };
        org.apache.commons.lang3.ArrayUtils arrayUtils22 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils23 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils24 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils25 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray26 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils22, arrayUtils23, arrayUtils24, arrayUtils25 };
        org.apache.commons.lang3.ArrayUtils arrayUtils27 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils28 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils29 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils30 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray31 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils27, arrayUtils28, arrayUtils29, arrayUtils30 };
        org.apache.commons.lang3.ArrayUtils[][] arrayUtilsArray32 = new org.apache.commons.lang3.ArrayUtils[][] { arrayUtilsArray26, arrayUtilsArray31 };
        org.apache.commons.lang3.ArrayUtils arrayUtils33 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils34 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils35 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils36 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray37 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils33, arrayUtils34, arrayUtils35, arrayUtils36 };
        org.apache.commons.lang3.ArrayUtils arrayUtils38 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils39 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils40 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils arrayUtils41 = new org.apache.commons.lang3.ArrayUtils();
        org.apache.commons.lang3.ArrayUtils[] arrayUtilsArray42 = new org.apache.commons.lang3.ArrayUtils[] { arrayUtils38, arrayUtils39, arrayUtils40, arrayUtils41 };
        org.apache.commons.lang3.ArrayUtils[][] arrayUtilsArray43 = new org.apache.commons.lang3.ArrayUtils[][] { arrayUtilsArray37, arrayUtilsArray42 };
        org.apache.commons.lang3.ArrayUtils[][][] arrayUtilsArray44 = new org.apache.commons.lang3.ArrayUtils[][][] { arrayUtilsArray10, arrayUtilsArray21, arrayUtilsArray32, arrayUtilsArray43 };
        org.apache.commons.lang3.ArrayUtils[][][] arrayUtilsArray47 = org.apache.commons.lang3.ArrayUtils.subarray(arrayUtilsArray44, 104, 13);
        org.apache.commons.lang3.mutable.MutableInt mutableInt49 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int50 = mutableInt49.getAndIncrement();
        mutableInt49.subtract((java.lang.Number) 6);
        mutableInt49.subtract(1);
        mutableInt49.add(0);
        int int57 = mutableInt49.getAndDecrement();
        java.lang.Integer int58 = mutableInt49.toInteger();
        java.util.BitSet bitSet59 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) arrayUtilsArray44, (java.lang.Object) mutableInt49);
        org.junit.Assert.assertNotNull(arrayUtilsArray4);
        org.junit.Assert.assertNotNull(arrayUtilsArray9);
        org.junit.Assert.assertNotNull(arrayUtilsArray10);
        org.junit.Assert.assertNotNull(arrayUtilsArray15);
        org.junit.Assert.assertNotNull(arrayUtilsArray20);
        org.junit.Assert.assertNotNull(arrayUtilsArray21);
        org.junit.Assert.assertNotNull(arrayUtilsArray26);
        org.junit.Assert.assertNotNull(arrayUtilsArray31);
        org.junit.Assert.assertNotNull(arrayUtilsArray32);
        org.junit.Assert.assertNotNull(arrayUtilsArray37);
        org.junit.Assert.assertNotNull(arrayUtilsArray42);
        org.junit.Assert.assertNotNull(arrayUtilsArray43);
        org.junit.Assert.assertNotNull(arrayUtilsArray44);
        org.junit.Assert.assertNotNull(arrayUtilsArray47);
        org.junit.Assert.assertArrayEquals(arrayUtilsArray47, new org.apache.commons.lang3.ArrayUtils[][][] {});
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 1 + "'", int50 == 1);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-5) + "'", int57 == (-5));
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + (-6) + "'", int58 == (-6));
        org.junit.Assert.assertNotNull(bitSet59);
        org.junit.Assert.assertEquals(bitSet59.toString(), "{}");
    }

    @Test
    public void test5021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5021");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray7, (double) ' ');
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray7, (double) '4');
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray7, (int) '4', (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray7, 200, 1);
        int int19 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray7, (double) 4);
        double[] doubleArray21 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray7, (double) (byte) 94);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(doubleArray21);
        org.junit.Assert.assertArrayEquals(doubleArray21, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test5022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5022");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        mutableInt1.setValue(3);
        mutableInt1.add((-2147483646));
        org.apache.commons.lang3.mutable.MutableInt mutableInt8 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int9 = mutableInt8.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt11 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt13 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int14 = mutableInt13.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int17 = mutableInt16.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt19 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray23 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray24 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray23;
        numberMutableArray24[0] = mutableInt11;
        numberMutableArray24[1] = mutableInt13;
        numberMutableArray24[2] = mutableInt16;
        numberMutableArray24[3] = mutableInt19;
        numberMutableArray24[4] = mutableInt21;
        org.apache.commons.lang3.mutable.MutableInt mutableInt36 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int37 = mutableInt36.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray38 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray24, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt36);
        int int39 = mutableInt8.compareTo(mutableInt36);
        double double40 = mutableInt8.doubleValue();
        java.lang.Integer int41 = mutableInt8.getValue();
        java.lang.Integer int42 = mutableInt8.toInteger();
        java.lang.Integer int43 = mutableInt8.getValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt45 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int46 = mutableInt45.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt48 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt50 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int51 = mutableInt50.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt53 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int54 = mutableInt53.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt56 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt58 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray60 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray61 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray60;
        numberMutableArray61[0] = mutableInt48;
        numberMutableArray61[1] = mutableInt50;
        numberMutableArray61[2] = mutableInt53;
        numberMutableArray61[3] = mutableInt56;
        numberMutableArray61[4] = mutableInt58;
        org.apache.commons.lang3.mutable.MutableInt mutableInt73 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int74 = mutableInt73.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray75 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray61, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt73);
        int int76 = mutableInt45.compareTo(mutableInt73);
        double double77 = mutableInt45.doubleValue();
        mutableInt45.increment();
        java.lang.String str79 = mutableInt45.toString();
        int int80 = mutableInt8.compareTo(mutableInt45);
        mutableInt8.add(112);
        int int83 = mutableInt1.getAndAdd((java.lang.Number) mutableInt8);
        java.lang.Number number84 = mutableInt8.get();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertNotNull(mutableArray23);
        org.junit.Assert.assertNotNull(numberMutableArray24);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 1 + "'", int37 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray38);
        org.junit.Assert.assertArrayEquals(numberMutableArray38, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + double40 + "' != '" + 1.0d + "'", double40 == 1.0d);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 1 + "'", int42 == 1);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 1 + "'", int43 == 1);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 1 + "'", int46 == 1);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 1 + "'", int51 == 1);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 1 + "'", int54 == 1);
        org.junit.Assert.assertNotNull(mutableArray60);
        org.junit.Assert.assertNotNull(numberMutableArray61);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 1 + "'", int74 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray75);
        org.junit.Assert.assertArrayEquals(numberMutableArray75, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertTrue("'" + double77 + "' != '" + 1.0d + "'", double77 == 1.0d);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "2" + "'", str79, "2");
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + (-1) + "'", int80 == (-1));
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + (-2147483643) + "'", int83 == (-2147483643));
        org.junit.Assert.assertEquals("'" + number84 + "' != '" + 113 + "'", number84, 113);
    }

    @Test
    public void test5023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5023");
        long[] longArray0 = null;
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.add(longArray0, (long) 0);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { 0L });
    }

    @Test
    public void test5024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5024");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, true);
        boolean[][] booleanArray12 = new boolean[][] {};
        boolean[] booleanArray13 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray12);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray13);
        boolean[] booleanArray15 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray11, booleanArray13);
        boolean[] booleanArray17 = org.apache.commons.lang3.ArrayUtils.add(booleanArray13, false);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray17, 189);
        int int22 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray17, false, 57);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray17, 0, 51, 96);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray12);
        org.junit.Assert.assertArrayEquals(booleanArray12, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false });
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
    }

    @Test
    public void test5025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5025");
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
        int int42 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray18, (byte) 2);
        byte[] byteArray44 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray18, (byte) 3);
        byte[] byteArray46 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(byteArray44, (byte) 2);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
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
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + (-1) + "'", int42 == (-1));
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test5026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5026");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        int int4 = mutableInt1.getAndAdd((java.lang.Number) 100);
        mutableInt1.add((int) (byte) 0);
        mutableInt1.subtract(100);
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt(0);
        int int11 = mutableInt1.compareTo(mutableInt10);
        org.apache.commons.lang3.mutable.MutableInt mutableInt13 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int14 = mutableInt13.intValue();
        mutableInt13.setValue((java.lang.Number) (byte) -1);
        int int18 = mutableInt13.getAndAdd((int) (short) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt20 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int21 = mutableInt20.intValue();
        mutableInt20.setValue((java.lang.Number) (byte) -1);
        mutableInt20.add((java.lang.Number) 3);
        int int26 = mutableInt13.compareTo(mutableInt20);
        int int27 = mutableInt10.getAndAdd((java.lang.Number) mutableInt13);
        org.apache.commons.lang3.mutable.MutableInt mutableInt28 = new org.apache.commons.lang3.mutable.MutableInt((java.lang.Number) mutableInt10);
        java.lang.Integer int29 = mutableInt28.toInteger();
        float float30 = mutableInt28.floatValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 1 + "'", int21 == 1);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + float30 + "' != '" + 0.0f + "'", float30 == 0.0f);
    }

    @Test
    public void test5027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5027");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) 1, 0.0d);
        java.util.BitSet bitSet14 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray8, (double) 96, (double) (byte) -5);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray8);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(bitSet14);
        org.junit.Assert.assertEquals(bitSet14.toString(), "{}");
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test5028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5028");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray7);
        java.util.Random random16 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray7, random16);
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray7);
        long[] longArray21 = new long[] { 100, 2147483639 };
        org.apache.commons.lang3.ArrayUtils.shift(longArray21, (int) (byte) 0);
        long[] longArray27 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray27, (int) (byte) 100);
        java.lang.Long[] longArray30 = org.apache.commons.lang3.ArrayUtils.toObject(longArray27);
        boolean boolean31 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray27);
        long[] longArray33 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray27, 1L);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray21, longArray33);
        org.apache.commons.lang3.ArrayUtils.shift(longArray21, (-1), (-5), (int) (byte) 1);
        java.util.Random random39 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray21, random39);
        long[] longArray41 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray7, longArray21);
        int int44 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray21, 0L, (int) (byte) 0);
        java.lang.Long[] longArray45 = org.apache.commons.lang3.ArrayUtils.toObject(longArray21);
        long[] longArray47 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray45, (long) 54);
        float[] floatArray48 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray48, 10, (int) (short) 0);
        float[] floatArray53 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray48, (float) (short) -1);
        int int55 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray53, (float) (byte) 10);
        java.util.Random random56 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray53, random56);
        boolean boolean58 = org.apache.commons.lang3.ArrayUtils.contains((java.lang.Object[]) longArray45, (java.lang.Object) random56);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray30);
        org.junit.Assert.assertArrayEquals(longArray30, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(longArray33);
        org.junit.Assert.assertArrayEquals(longArray33, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray34);
        org.junit.Assert.assertArrayEquals(longArray34, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray41);
        org.junit.Assert.assertArrayEquals(longArray41, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + (-1) + "'", int44 == (-1));
        org.junit.Assert.assertNotNull(longArray45);
        org.junit.Assert.assertArrayEquals(longArray45, new java.lang.Long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray47);
        org.junit.Assert.assertArrayEquals(longArray47, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(floatArray48);
        org.junit.Assert.assertArrayEquals(floatArray48, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray53);
        org.junit.Assert.assertArrayEquals(floatArray53, new float[] { (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + (-1) + "'", int55 == (-1));
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
    }

    @Test
    public void test5029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5029");
        double[] doubleArray7 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray7, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray17 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray19 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray17, (double) 10L);
        double[] doubleArray20 = new double[] {};
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray20, 0.0d);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray17, doubleArray20);
        double[] doubleArray24 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray7, doubleArray17);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isSameType((java.lang.Object) 100.0d, (java.lang.Object) doubleArray17);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(doubleArray17);
        double[] doubleArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray17, (double) 313);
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
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test5030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5030");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        int int13 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray11, (double) 0.0f);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray11, 5, (int) 'a', (int) (byte) 100);
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.clone(doubleArray11);
        double[] doubleArray19 = null;
        double[] doubleArray20 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray18, doubleArray19);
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
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test5031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5031");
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
        long[] longArray48 = org.apache.commons.lang3.ArrayUtils.concat(longArray10);
        long[][] longArray49 = org.apache.commons.lang3.ArrayUtils.clone(longArray10);
        long[] longArray54 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray54, (int) (byte) 100);
        long[] longArray58 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray54, (long) (byte) 1);
        long[] longArray62 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray62, (int) (byte) 100);
        long[] longArray65 = org.apache.commons.lang3.ArrayUtils.addAll(longArray58, longArray62);
        long[] longArray69 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray69, (int) (byte) 100);
        java.lang.Long[] longArray72 = org.apache.commons.lang3.ArrayUtils.toObject(longArray69);
        boolean boolean73 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray69);
        long[] longArray75 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray69, 1L);
        long[] longArray76 = org.apache.commons.lang3.ArrayUtils.insert(0, longArray65, longArray69);
        long[] longArray80 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray80, (int) (byte) 100);
        long[] longArray84 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray80, (long) (byte) 1);
        long[] longArray88 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray88, (int) (byte) 100);
        long[] longArray91 = org.apache.commons.lang3.ArrayUtils.addAll(longArray84, longArray88);
        boolean boolean93 = org.apache.commons.lang3.ArrayUtils.contains(longArray84, (long) (short) 10);
        long[] longArray94 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray69, longArray84);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray84);
        boolean boolean96 = org.apache.commons.lang3.ArrayUtils.contains((java.lang.Object[]) longArray10, (java.lang.Object) longArray84);
        long[] longArray97 = org.apache.commons.lang3.ArrayUtils.concat(longArray10);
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
        org.junit.Assert.assertNotNull(longArray48);
        org.junit.Assert.assertArrayEquals(longArray48, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray49);
        org.junit.Assert.assertNotNull(longArray54);
        org.junit.Assert.assertArrayEquals(longArray54, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray58);
        org.junit.Assert.assertArrayEquals(longArray58, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray62);
        org.junit.Assert.assertArrayEquals(longArray62, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray65);
        org.junit.Assert.assertArrayEquals(longArray65, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray69);
        org.junit.Assert.assertArrayEquals(longArray69, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray72);
        org.junit.Assert.assertArrayEquals(longArray72, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertNotNull(longArray75);
        org.junit.Assert.assertArrayEquals(longArray75, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray76);
        org.junit.Assert.assertArrayEquals(longArray76, new long[] { 1L, 10L, 10L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray80);
        org.junit.Assert.assertArrayEquals(longArray80, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray84);
        org.junit.Assert.assertArrayEquals(longArray84, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray88);
        org.junit.Assert.assertArrayEquals(longArray88, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray91);
        org.junit.Assert.assertArrayEquals(longArray91, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(longArray94);
        org.junit.Assert.assertArrayEquals(longArray94, new long[] { 1L });
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
        org.junit.Assert.assertNotNull(longArray97);
        org.junit.Assert.assertArrayEquals(longArray97, new long[] { 10L, 10L, 10L, 10L, 10L });
    }

    @Test
    public void test5032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5032");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        double[] doubleArray15 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray15, (double) 10L);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray17);
        java.util.BitSet bitSet22 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray17, (double) 10L, 0, (double) (byte) 10);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.removeElements(doubleArray7, doubleArray17);
        int int26 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray17, (double) 10.0f, (double) 1.0f);
        double[] doubleArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray17, (double) 2147483640);
        boolean boolean29 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray17);
        java.lang.Double[] doubleArray36 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray38 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray36, (double) (-1));
        int int41 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray38, (double) 100, 1);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray38, (int) '#', 9);
        boolean boolean46 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray38, (double) 2);
        boolean boolean49 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray38, (double) (short) 100, (double) 2147483639);
        int int53 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray38, 10.0d, 100, (double) 2147483639);
        int int57 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray38, (double) 2147483640, (int) (short) 10, (double) ' ');
        int int60 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray38, (double) 1, (int) '4');
        int int63 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray38, (double) (byte) 5, 56);
        double[] doubleArray64 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray17, doubleArray38);
        boolean boolean65 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(doubleArray38);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(bitSet22);
        org.junit.Assert.assertEquals(bitSet22.toString(), "{2}");
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertArrayEquals(doubleArray38, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 5 + "'", int53 == 5);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + (-1) + "'", int57 == (-1));
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + (-1) + "'", int60 == (-1));
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + (-1) + "'", int63 == (-1));
        org.junit.Assert.assertNotNull(doubleArray64);
        org.junit.Assert.assertArrayEquals(doubleArray64, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
    }

    @Test
    public void test5033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5033");
        byte[] byteArray1 = new byte[] { (byte) 0 };
        byte[] byteArray3 = new byte[] { (byte) 0 };
        byte[] byteArray5 = new byte[] { (byte) 0 };
        byte[] byteArray7 = new byte[] { (byte) 0 };
        byte[][] byteArray8 = new byte[][] { byteArray1, byteArray3, byteArray5, byteArray7 };
        byte[][] byteArray10 = org.apache.commons.lang3.ArrayUtils.remove(byteArray8, 1);
        byte[] byteArray11 = org.apache.commons.lang3.ArrayUtils.concat(byteArray8);
        byte[] byteArray14 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray11, 1, 100);
        byte[] byteArray19 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray19, byteArray25);
        java.lang.Byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray19);
        byte[] byteArray32 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray38 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean39 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray32, byteArray38);
        byte[] byteArray40 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray19, byteArray32);
        byte[] byteArray43 = org.apache.commons.lang3.ArrayUtils.add(byteArray40, 0, (byte) 1);
        byte[] byteArray44 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray11, byteArray43);
        byte[] byteArray45 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray44);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 1 });
    }

    @Test
    public void test5034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5034");
        long[] longArray2 = new long[] { (byte) 6, (-1) };
        long[][] longArray3 = new long[][] { longArray2 };
        long[] longArray4 = org.apache.commons.lang3.ArrayUtils.concat(longArray3);
        long[] longArray5 = org.apache.commons.lang3.ArrayUtils.concat(longArray3);
        long[][] longArray6 = org.apache.commons.lang3.ArrayUtils.toArray(longArray3);
        byte[] byteArray7 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_ARRAY;
        byte[] byteArray9 = org.apache.commons.lang3.ArrayUtils.add(byteArray7, (byte) 1);
        int int11 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) longArray3, (java.lang.Object) (byte) 1, 112);
        long[] longArray16 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray16, (int) (byte) 100);
        long[] longArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray16, (long) (byte) 1);
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray16);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isSorted(longArray16);
        long[] longArray24 = org.apache.commons.lang3.ArrayUtils.removeElement(longArray16, (long) (byte) 10);
        org.apache.commons.lang3.ArrayUtils.shift(longArray24, 0);
        long[] longArray27 = org.apache.commons.lang3.ArrayUtils.clone(longArray24);
        long[] longArray28 = org.apache.commons.lang3.ArrayUtils.get(longArray3, 112, longArray24);
        long[] longArray30 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray24, (long) (-2147483579));
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { 6L, (-1L) });
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 6L, (-1L) });
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 6L, (-1L) });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 1 });
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(longArray16);
        org.junit.Assert.assertArrayEquals(longArray16, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray30);
        org.junit.Assert.assertArrayEquals(longArray30, new long[] { 1L, 10L });
    }

    @Test
    public void test5035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5035");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, true);
        boolean[][] booleanArray12 = new boolean[][] {};
        boolean[] booleanArray13 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray12);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray13);
        boolean[] booleanArray15 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray11, booleanArray13);
        boolean[] booleanArray17 = org.apache.commons.lang3.ArrayUtils.add(booleanArray13, false);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray17, 189);
        // The following exception was thrown during execution in test generation
        try {
            boolean[] booleanArray21 = org.apache.commons.lang3.ArrayUtils.remove(booleanArray17, 297);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 297, Length: 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray12);
        org.junit.Assert.assertArrayEquals(booleanArray12, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray13);
        assertBooleanArrayEquals(booleanArray13, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray15);
        assertBooleanArrayEquals(booleanArray15, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] { false });
    }

    @Test
    public void test5036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5036");
        java.lang.Object[] objArray0 = null;
        java.lang.Short[] shortArray1 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        boolean boolean2 = org.apache.commons.lang3.ArrayUtils.containsAny(objArray0, (java.lang.Object[]) shortArray1);
        java.lang.Short[] shortArray3 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray1);
        short[] shortArray4 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray3);
        org.apache.commons.lang3.ArrayUtils.reverse((java.lang.Object[]) shortArray3);
        short[] shortArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray3);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray3, (short) 10);
        org.junit.Assert.assertNotNull(shortArray1);
        org.junit.Assert.assertArrayEquals(shortArray1, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] {});
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
    }

    @Test
    public void test5037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5037");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        char[] charArray15 = org.apache.commons.lang3.ArrayUtils.add(charArray13, 'a');
        int int18 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray13, 'a', (int) (short) 0);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(charArray13, 'a');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { '4', '4', ' ', '#', '#', '4', ' ', 'a' });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
    }

    @Test
    public void test5038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5038");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray10);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray10, 100, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray10, (byte) 0);
        java.lang.Byte[] byteArray21 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray20);
        byte[] byteArray22 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray21);
        org.apache.commons.lang3.ArrayUtils.reverse(byteArray22);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new java.lang.Byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) -1, (byte) 1, (byte) 1, (byte) 100 });
    }

    @Test
    public void test5039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5039");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        int int15 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray11, '4');
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.add(charArray11, ' ');
        org.apache.commons.lang3.ArrayUtils.shift(charArray17, (-1));
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 6 + "'", int15 == 6);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { 'a', '4', ' ', '#', '#', '4', ' ', ' ', '4' });
    }

    @Test
    public void test5040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5040");
        float[] floatArray0 = null;
        float[] floatArray6 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (short) 0, (int) (short) -1);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray10, 10, (int) (short) 0);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray6, floatArray10);
        float[] floatArray16 = org.apache.commons.lang3.ArrayUtils.remove(floatArray6, 3);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray6, 0, (int) (short) -1, 10);
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray0, floatArray6);
        float[] floatArray22 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        int int24 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray22, 100.0f);
        float[] floatArray26 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(floatArray22, (float) 5);
        float[] floatArray27 = org.apache.commons.lang3.ArrayUtils.removeElements(floatArray0, floatArray26);
        java.lang.Float[] floatArray34 = new java.lang.Float[] { 1.0f, 0.0f, 10.0f, 10.0f, (-1.0f), 1.0f };
        float[] floatArray35 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray34);
        boolean boolean36 = org.apache.commons.lang3.ArrayUtils.isSorted(floatArray35);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray35, (int) (byte) 100);
        float[] floatArray39 = org.apache.commons.lang3.ArrayUtils.removeElements(floatArray26, floatArray35);
        int int41 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray26, (float) '#');
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray26, (int) (byte) 94, (int) ' ');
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
        org.junit.Assert.assertNotNull(floatArray22);
        org.junit.Assert.assertArrayEquals(floatArray22, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertNotNull(floatArray26);
        org.junit.Assert.assertArrayEquals(floatArray26, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNull(floatArray27);
        org.junit.Assert.assertNotNull(floatArray34);
        org.junit.Assert.assertArrayEquals(floatArray34, new java.lang.Float[] { 1.0f, 0.0f, 10.0f, 10.0f, (-1.0f), 1.0f });
        org.junit.Assert.assertNotNull(floatArray35);
        org.junit.Assert.assertArrayEquals(floatArray35, new float[] { 10.0f, 10.0f, (-1.0f), 1.0f, 1.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(floatArray39);
        org.junit.Assert.assertArrayEquals(floatArray39, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + (-1) + "'", int41 == (-1));
    }

    @Test
    public void test5041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5041");
        java.lang.Integer[] intArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
        int[] intArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(intArray0, (-5));
        int[] intArray3 = org.apache.commons.lang3.ArrayUtils.toPrimitive(intArray0);
        org.junit.Assert.assertNotNull(intArray0);
        org.junit.Assert.assertArrayEquals(intArray0, new java.lang.Integer[] {});
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] {});
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new int[] {});
    }

    @Test
    public void test5042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5042");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        int int19 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray16, '4');
        org.apache.commons.lang3.ArrayUtils.swap(charArray16, 2147483639, 6);
        int int25 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray16, 'a', (-2147483646));
        org.apache.commons.lang3.ArrayUtils.swap(charArray16, 102, (int) (short) 1);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "3) test5042(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "3) test5042(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', ' ', '4' });
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
    }

    @Test
    public void test5043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5043");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray6, (int) (byte) 0, (int) (byte) 0, 2147483639);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.contains(booleanArray6, false);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test5044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5044");
        java.lang.Long[] longArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray0, (long) 100);
        byte[] byteArray7 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray13 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray7, byteArray13);
        java.lang.Byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray7);
        java.util.BitSet bitSet17 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) longArray0, (java.lang.Object) byteArray15, (int) (short) 0);
        java.lang.Long[] longArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray0);
        long[] longArray20 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray18, (long) 2147483639);
        long[] longArray22 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray18, (long) (byte) 6);
        java.util.Random random23 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray22, random23);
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
        org.junit.Assert.assertNotNull(longArray18);
        org.junit.Assert.assertArrayEquals(longArray18, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] {});
        org.junit.Assert.assertNotNull(longArray22);
        org.junit.Assert.assertArrayEquals(longArray22, new long[] {});
    }

    @Test
    public void test5045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5045");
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
        int int36 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) 10.0f, 11, (double) (-5));
        java.util.BitSet bitSet38 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray16, (double) 92);
        int int39 = org.apache.commons.lang3.ArrayUtils.getDimensions((java.lang.Object) doubleArray16);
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
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
        org.junit.Assert.assertNotNull(bitSet38);
        org.junit.Assert.assertEquals(bitSet38.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 1 + "'", int39 == 1);
    }

    @Test
    public void test5046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5046");
        short[] shortArray5 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray5);
        short[] shortArray8 = org.apache.commons.lang3.ArrayUtils.remove(shortArray5, 0);
        short[] shortArray14 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray14);
        int int18 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray14, (short) (byte) -1, 1);
        boolean boolean20 = org.apache.commons.lang3.ArrayUtils.contains(shortArray14, (short) (byte) -1);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray8, shortArray14);
        short[] shortArray28 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray28, (int) '#', 1);
        short[] shortArray34 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray28, (int) 'a', (int) (byte) 100);
        short[] shortArray37 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray28, 1, (int) (byte) 100);
        short[] shortArray38 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray28);
        short[] shortArray40 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray28, (short) 0);
        java.util.BitSet bitSet43 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray40, (short) (byte) 6, (int) ' ');
        boolean boolean44 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray21, shortArray40);
        java.util.BitSet bitSet47 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray40, (short) (byte) 1, 0);
        short[] shortArray48 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray40);
        org.apache.commons.lang3.ArrayUtils.swap(shortArray40, 8, 4, 194);
        short[] shortArray54 = org.apache.commons.lang3.ArrayUtils.add(shortArray40, (short) (byte) 3);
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
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray34);
        org.junit.Assert.assertArrayEquals(shortArray34, new short[] {});
        org.junit.Assert.assertNotNull(shortArray37);
        org.junit.Assert.assertArrayEquals(shortArray37, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(bitSet43);
        org.junit.Assert.assertEquals(bitSet43.toString(), "{}");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(bitSet47);
        org.junit.Assert.assertEquals(bitSet47.toString(), "{2, 5}");
        org.junit.Assert.assertNotNull(shortArray48);
        org.junit.Assert.assertArrayEquals(shortArray48, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray54);
        org.junit.Assert.assertArrayEquals(shortArray54, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 3 });
    }

    @Test
    public void test5047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5047");
        long[] longArray1 = null;
        long[] longArray5 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray5, (int) (byte) 100);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.toObject(longArray5);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray5);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray5, (long) (short) 0);
        long[] longArray12 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 100, longArray1, longArray5);
        long[] longArray16 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray16, (int) (byte) 100);
        long[] longArray20 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray16, (long) (byte) 1);
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.addAll(longArray1, longArray20);
        java.util.Random random22 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray21, random22);
        long[] longArray25 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray21, 10L);
        java.util.Random random26 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray25, random26);
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 0L, 1L, 10L, 10L });
        org.junit.Assert.assertNull(longArray12);
        org.junit.Assert.assertNotNull(longArray16);
        org.junit.Assert.assertArrayEquals(longArray16, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] {});
    }

    @Test
    public void test5048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5048");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        org.apache.commons.lang3.ArrayUtils.swap(booleanArray5, (-1), (-5));
        java.lang.Boolean[] booleanArray13 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray13);
        java.lang.Boolean[] booleanArray19 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray20 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray19);
        boolean[] booleanArray21 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray19);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isSameLength(booleanArray14, booleanArray21);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray14, (-1), (int) (short) 2, 95);
        boolean[] booleanArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray14, true);
        boolean[] booleanArray29 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray5, booleanArray28);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray13);
        org.junit.Assert.assertArrayEquals(booleanArray13, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, false, false, true });
        org.junit.Assert.assertNotNull(booleanArray19);
        org.junit.Assert.assertArrayEquals(booleanArray19, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray21);
        assertBooleanArrayEquals(booleanArray21, new boolean[] { false, true, false, true });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(booleanArray28);
        assertBooleanArrayEquals(booleanArray28, new boolean[] { false, false });
        org.junit.Assert.assertNotNull(booleanArray29);
        assertBooleanArrayEquals(booleanArray29, new boolean[] { true, true, true, false, false, false });
    }

    @Test
    public void test5049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5049");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.isEmpty(charArray17);
        int int21 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray17, '4', 4);
        java.util.Random random22 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray17, random22);
        int int26 = org.apache.commons.lang3.ArrayUtils.indexOf(charArray17, '4', (int) (byte) 0);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "4) test5049(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '#', '4' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "1) test5049(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { ' ', ' ', 'a', '#', '4' });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
// flaky "2) test5049(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
// flaky "1) test5049(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
    }

    @Test
    public void test5050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5050");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        long[] longArray8 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray3, (long) (byte) 1);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.subarray(longArray8, 0, 96);
        java.lang.Long[] longArray12 = org.apache.commons.lang3.ArrayUtils.toObject(longArray11);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray11, (long) 92);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new long[] { 1L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray12);
        org.junit.Assert.assertArrayEquals(longArray12, new java.lang.Long[] { 1L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 1L, 1L, 10L, 10L });
    }

    @Test
    public void test5051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5051");
        int[] intArray1 = new int[] { 100 };
        org.apache.commons.lang3.ArrayUtils.swap(intArray1, (int) (byte) 0, (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.shift(intArray1, (int) (byte) 10, 0, 101);
        java.lang.Class<?> wildcardClass9 = intArray1.getClass();
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 100 });
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test5052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5052");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray5, false);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray5, (int) (short) 1, 5, 95);
        java.util.Random random12 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random12);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { true, true, true });
    }

    @Test
    public void test5053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5053");
        double[] doubleArray4 = new double[] { 100.0d, 100L, 1 };
        double[] doubleArray8 = new double[] { 100.0d, 100L, 1 };
        double[] doubleArray12 = new double[] { 100.0d, 100L, 1 };
        double[] doubleArray16 = new double[] { 100.0d, 100L, 1 };
        double[] doubleArray20 = new double[] { 100.0d, 100L, 1 };
        double[][] doubleArray21 = new double[][] { doubleArray4, doubleArray8, doubleArray12, doubleArray16, doubleArray20 };
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray21);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray21);
        double[] doubleArray29 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray35 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray41 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray47 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray53 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray59 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[][] doubleArray60 = new double[][] { doubleArray29, doubleArray35, doubleArray41, doubleArray47, doubleArray53, doubleArray59 };
        double[] doubleArray61 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray60);
        double[][] doubleArray62 = org.apache.commons.lang3.ArrayUtils.insert(0, doubleArray21, doubleArray60);
        double[] doubleArray63 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray60);
        double[] doubleArray64 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray60);
        boolean boolean67 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray64, (double) (-5), (double) (short) 85);
        org.junit.Assert.assertNotNull(doubleArray4);
        org.junit.Assert.assertArrayEquals(doubleArray4, new double[] { 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new double[] { 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray20);
        org.junit.Assert.assertArrayEquals(doubleArray20, new double[] { 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray21);
        org.junit.Assert.assertNotNull(doubleArray22);
        org.junit.Assert.assertArrayEquals(doubleArray22, new double[] { 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d, 100.0d, 100.0d, 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray29);
        org.junit.Assert.assertArrayEquals(doubleArray29, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray35);
        org.junit.Assert.assertArrayEquals(doubleArray35, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray41);
        org.junit.Assert.assertArrayEquals(doubleArray41, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray47);
        org.junit.Assert.assertArrayEquals(doubleArray47, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray53);
        org.junit.Assert.assertArrayEquals(doubleArray53, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray59);
        org.junit.Assert.assertArrayEquals(doubleArray59, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray60);
        org.junit.Assert.assertNotNull(doubleArray61);
        org.junit.Assert.assertNotNull(doubleArray62);
        org.junit.Assert.assertNotNull(doubleArray63);
        org.junit.Assert.assertNotNull(doubleArray64);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
    }

    @Test
    public void test5054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5054");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        long[] longArray9 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray3, 1L);
        java.util.BitSet bitSet11 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray3, (int) ' ', 4, 2);
        long[] longArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray3, (long) 200);
        long[] longArray19 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray3, (long) (byte) 6);
        boolean boolean20 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        int int22 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray3, (long) 99);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet11);
        org.junit.Assert.assertEquals(bitSet11.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray19);
        org.junit.Assert.assertArrayEquals(longArray19, new long[] { 6L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
    }

    @Test
    public void test5055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5055");
        org.apache.commons.lang3.mutable.MutableInt mutableInt5 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int6 = mutableInt5.getAndIncrement();
        mutableInt5.subtract((java.lang.Number) 6);
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt13 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt15 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int16 = mutableInt15.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt18 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int19 = mutableInt18.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt21 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt23 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray25 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray26 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray25;
        numberMutableArray26[0] = mutableInt13;
        numberMutableArray26[1] = mutableInt15;
        numberMutableArray26[2] = mutableInt18;
        numberMutableArray26[3] = mutableInt21;
        numberMutableArray26[4] = mutableInt23;
        org.apache.commons.lang3.mutable.MutableInt mutableInt38 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int39 = mutableInt38.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray40 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray26, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt38);
        int int41 = mutableInt10.compareTo(mutableInt38);
        double double42 = mutableInt10.doubleValue();
        mutableInt10.increment();
        java.lang.String str44 = mutableInt10.toString();
        int int45 = mutableInt5.compareTo(mutableInt10);
        mutableInt5.increment();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Number number47 = org.apache.commons.lang3.ArrayUtils.arraycopy((java.lang.Number) 490, 95, 13, 297, (java.util.function.Supplier<java.lang.Number>) mutableInt5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayStoreException; message: arraycopy: source type java.lang.Integer is not an array");
        } catch (java.lang.ArrayStoreException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertNotNull(mutableArray25);
        org.junit.Assert.assertNotNull(numberMutableArray26);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 1 + "'", int39 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray40);
        org.junit.Assert.assertArrayEquals(numberMutableArray40, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + double42 + "' != '" + 1.0d + "'", double42 == 1.0d);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "2" + "'", str44, "2");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + (-1) + "'", int45 == (-1));
    }

    @Test
    public void test5056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5056");
        short[] shortArray0 = new short[] {};
        short[] shortArray1 = new short[] {};
        short[] shortArray2 = new short[] {};
        short[] shortArray3 = new short[] {};
        short[] shortArray4 = new short[] {};
        short[] shortArray5 = new short[] {};
        short[][] shortArray6 = new short[][] { shortArray0, shortArray1, shortArray2, shortArray3, shortArray4, shortArray5 };
        short[] shortArray7 = org.apache.commons.lang3.ArrayUtils.concat(shortArray6);
        short[] shortArray8 = new short[] {};
        short[] shortArray9 = new short[] {};
        short[] shortArray10 = new short[] {};
        short[] shortArray11 = new short[] {};
        short[] shortArray12 = new short[] {};
        short[] shortArray13 = new short[] {};
        short[][] shortArray14 = new short[][] { shortArray8, shortArray9, shortArray10, shortArray11, shortArray12, shortArray13 };
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        short[][] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullTo(shortArray6, shortArray14);
        short[] shortArray17 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        short[] shortArray25 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray25, (int) '#', 1);
        short[] shortArray31 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray25, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray32 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray31);
        double[] doubleArray39 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray39, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray49 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray51 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray49, (double) 10L);
        double[] doubleArray52 = new double[] {};
        boolean boolean54 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray52, 0.0d);
        double[] doubleArray55 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray49, doubleArray52);
        double[] doubleArray56 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray39, doubleArray49);
        double[] doubleArray58 = org.apache.commons.lang3.ArrayUtils.add(doubleArray39, (double) 10L);
        int int59 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) shortArray32, (java.lang.Object) doubleArray39);
        short[] shortArray61 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray32, (short) (byte) 100);
        short[] shortArray64 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray61, 6, (int) (byte) 101);
        short[][] shortArray65 = org.apache.commons.lang3.ArrayUtils.add(shortArray14, (int) (byte) 1, shortArray61);
        short[] shortArray66 = org.apache.commons.lang3.ArrayUtils.concat(shortArray65);
        short[] shortArray67 = org.apache.commons.lang3.ArrayUtils.concat(shortArray65);
        short[] shortArray68 = org.apache.commons.lang3.ArrayUtils.concat(shortArray65);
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
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
        org.junit.Assert.assertNotNull(shortArray9);
        org.junit.Assert.assertArrayEquals(shortArray9, new short[] {});
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] {});
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] {});
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] {});
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] {});
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(doubleArray39);
        org.junit.Assert.assertArrayEquals(doubleArray39, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray49);
        org.junit.Assert.assertArrayEquals(doubleArray49, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray51);
        org.junit.Assert.assertArrayEquals(doubleArray51, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray52);
        org.junit.Assert.assertArrayEquals(doubleArray52, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(doubleArray55);
        org.junit.Assert.assertArrayEquals(doubleArray55, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray56);
        org.junit.Assert.assertArrayEquals(doubleArray56, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray58);
        org.junit.Assert.assertArrayEquals(doubleArray58, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertNotNull(shortArray61);
        org.junit.Assert.assertArrayEquals(shortArray61, new short[] {});
        org.junit.Assert.assertNotNull(shortArray64);
        org.junit.Assert.assertArrayEquals(shortArray64, new short[] {});
        org.junit.Assert.assertNotNull(shortArray65);
        org.junit.Assert.assertNotNull(shortArray66);
        org.junit.Assert.assertArrayEquals(shortArray66, new short[] {});
        org.junit.Assert.assertNotNull(shortArray67);
        org.junit.Assert.assertArrayEquals(shortArray67, new short[] {});
        org.junit.Assert.assertNotNull(shortArray68);
        org.junit.Assert.assertArrayEquals(shortArray68, new short[] {});
    }

    @Test
    public void test5057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5057");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray13 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray12);
        short[] shortArray20 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray20, (int) '#', 1);
        short[] shortArray26 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray20, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray27 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray26);
        double[] doubleArray34 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray34, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray44 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray46 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray44, (double) 10L);
        double[] doubleArray47 = new double[] {};
        boolean boolean49 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray47, 0.0d);
        double[] doubleArray50 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray44, doubleArray47);
        double[] doubleArray51 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray34, doubleArray44);
        double[] doubleArray53 = org.apache.commons.lang3.ArrayUtils.add(doubleArray34, (double) 10L);
        int int54 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) shortArray27, (java.lang.Object) doubleArray34);
        short[] shortArray56 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray27, (short) (byte) 100);
        short[] shortArray59 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray56, 6, (int) (byte) 101);
        short[] shortArray61 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray59, (short) (byte) 6);
        short[] shortArray63 = org.apache.commons.lang3.ArrayUtils.add(shortArray61, (short) (byte) 1);
        short[] shortArray65 = org.apache.commons.lang3.ArrayUtils.add(shortArray61, (short) -1);
        java.util.BitSet bitSet67 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray65, (short) (byte) 5);
        short[] shortArray68 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray12, shortArray65);
        int int70 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray65, (short) 197);
        int int72 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray65, (short) 0);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(shortArray20);
        org.junit.Assert.assertArrayEquals(shortArray20, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray26);
        org.junit.Assert.assertArrayEquals(shortArray26, new short[] {});
        org.junit.Assert.assertNotNull(shortArray27);
        org.junit.Assert.assertArrayEquals(shortArray27, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray44);
        org.junit.Assert.assertArrayEquals(doubleArray44, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray46);
        org.junit.Assert.assertArrayEquals(doubleArray46, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray47);
        org.junit.Assert.assertArrayEquals(doubleArray47, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(doubleArray50);
        org.junit.Assert.assertArrayEquals(doubleArray50, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray51);
        org.junit.Assert.assertArrayEquals(doubleArray51, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray53);
        org.junit.Assert.assertArrayEquals(doubleArray53, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + (-1) + "'", int54 == (-1));
        org.junit.Assert.assertNotNull(shortArray56);
        org.junit.Assert.assertArrayEquals(shortArray56, new short[] {});
        org.junit.Assert.assertNotNull(shortArray59);
        org.junit.Assert.assertArrayEquals(shortArray59, new short[] {});
        org.junit.Assert.assertNotNull(shortArray61);
        org.junit.Assert.assertArrayEquals(shortArray61, new short[] {});
        org.junit.Assert.assertNotNull(shortArray63);
        org.junit.Assert.assertArrayEquals(shortArray63, new short[] { (short) 1 });
        org.junit.Assert.assertNotNull(shortArray65);
        org.junit.Assert.assertArrayEquals(shortArray65, new short[] { (short) -1 });
        org.junit.Assert.assertNotNull(bitSet67);
        org.junit.Assert.assertEquals(bitSet67.toString(), "{}");
        org.junit.Assert.assertNotNull(shortArray68);
        org.junit.Assert.assertArrayEquals(shortArray68, new short[] { (short) -1 });
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + (-1) + "'", int70 == (-1));
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + (-1) + "'", int72 == (-1));
    }

    @Test
    public void test5058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5058");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray12, (double) (byte) 6);
        java.lang.Double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray12);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray15);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
        org.junit.Assert.assertArrayEquals(doubleArray15, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test5059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5059");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, (long) 4);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.removeElement(longArray3, (long) '#');
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray3, 0L, (int) (short) 1);
        long[] longArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray3);
        boolean boolean17 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        org.junit.Assert.assertNotNull(longArray3);
// flaky "4) test5059(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray3, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(longArray16);
// flaky "5) test5059(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray16, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test5060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5060");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray6, (short) 0);
        short[] shortArray19 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_ARRAY;
        java.util.Random random20 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray19, random20);
        short[] shortArray22 = org.apache.commons.lang3.ArrayUtils.clone(shortArray19);
        short[] shortArray23 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray6, shortArray22);
        short[] shortArray30 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray30, (int) '#', 1);
        boolean boolean34 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray30);
        int int37 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray30, (short) (byte) 1, (int) (byte) 0);
        java.util.BitSet bitSet40 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray30, (short) (byte) 6, (int) (short) -1);
        int int42 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray30, (short) 1);
        boolean boolean43 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray30);
        short[] shortArray50 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray50, (int) '#', 1);
        short[] shortArray56 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray50, (int) 'a', (int) (byte) 100);
        short[] shortArray59 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray50, 1, (int) (byte) 100);
        short[] shortArray60 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray50);
        short[] shortArray62 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray50, (short) 0);
        short[] shortArray63 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray30, shortArray62);
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray62);
        short[] shortArray65 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray22, shortArray62);
        short[] shortArray66 = org.apache.commons.lang3.ArrayUtils.clone(shortArray62);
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
        org.junit.Assert.assertNotNull(shortArray19);
        org.junit.Assert.assertArrayEquals(shortArray19, new short[] {});
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] {});
        org.junit.Assert.assertNotNull(shortArray23);
        org.junit.Assert.assertArrayEquals(shortArray23, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(bitSet40);
        org.junit.Assert.assertEquals(bitSet40.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 5 + "'", int42 == 5);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(shortArray50);
        org.junit.Assert.assertArrayEquals(shortArray50, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray56);
        org.junit.Assert.assertArrayEquals(shortArray56, new short[] {});
        org.junit.Assert.assertNotNull(shortArray59);
        org.junit.Assert.assertArrayEquals(shortArray59, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray60);
        org.junit.Assert.assertArrayEquals(shortArray60, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray62);
// flaky "5) test5060(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(shortArray62, new short[] { (short) -1, (short) 100, (short) 1, (short) 1, (short) 10, (short) -1 });
        org.junit.Assert.assertNotNull(shortArray63);
        org.junit.Assert.assertArrayEquals(shortArray63, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray65);
// flaky "6) test5060(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(shortArray65, new short[] { (short) -1, (short) 100, (short) 1, (short) 1, (short) 10, (short) -1 });
        org.junit.Assert.assertNotNull(shortArray66);
// flaky "1) test5060(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(shortArray66, new short[] { (short) -1, (short) 100, (short) 1, (short) 1, (short) 10, (short) -1 });
    }

    @Test
    public void test5061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5061");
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
        int int30 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray17, (byte) 100, 0);
        int int33 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray17, (byte) -1, (int) (short) 100);
        int int35 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray17, (byte) 0);
        byte[] byteArray40 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray46 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean47 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray40, byteArray46);
        byte[] byteArray49 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray46, (byte) 10);
        boolean boolean50 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray46);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray46, 100, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray56 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray46, (byte) 0);
        java.util.Random random57 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(byteArray46, random57);
        java.util.BitSet bitSet61 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray46, (byte) 10, 3);
        byte[] byteArray62 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray17, byteArray46);
        java.util.BitSet bitSet64 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray62, (byte) 101);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray62, 40, 0, (int) (byte) 100);
        java.util.BitSet bitSet70 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray62, (byte) -1);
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
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 3 + "'", int33 == 3);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 4 + "'", int35 == 4);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1 });
        org.junit.Assert.assertNotNull(bitSet61);
        org.junit.Assert.assertEquals(bitSet61.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet64);
        org.junit.Assert.assertEquals(bitSet64.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet70);
        org.junit.Assert.assertEquals(bitSet70.toString(), "{3, 8}");
    }

    @Test
    public void test5062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5062");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        int int5 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray1, true, (int) '4');
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray1, (int) ' ', 10, (int) (byte) 100);
        int int12 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray1, false, 200);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray1, true);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] {});
    }

    @Test
    public void test5063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5063");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray11);
        char[] charArray15 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray11);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
// flaky "6) test5063(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', '4', '#', '#', '4', ' ', 'a', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray15);
// flaky "7) test5063(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray15, new char[] { '4', '4', '#', '#', '4', ' ', 'a', ' ' });
    }

    @Test
    public void test5064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5064");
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
        long[] longArray48 = org.apache.commons.lang3.ArrayUtils.concat(longArray10);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray48, 0, 94);
        long[] longArray52 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray48);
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
        org.junit.Assert.assertNotNull(longArray48);
        org.junit.Assert.assertArrayEquals(longArray48, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray52);
        org.junit.Assert.assertArrayEquals(longArray52, new long[] { 10L, 10L, 10L, 10L, 10L });
    }

    @Test
    public void test5065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5065");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray0, (int) (short) -1, (int) (short) 1);
        int int6 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray0, (float) 1L, 2147483639);
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray0, (float) (short) -1, (int) (byte) 6);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, (int) (byte) 100, 3, (int) (short) -1);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray0, 194);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray0, (-7), (int) '#');
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
    }

    @Test
    public void test5066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5066");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray6, (int) (byte) 0, (int) (byte) 0, 2147483639);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, false);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray6, false);
        boolean[] booleanArray17 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray14, 95, 0);
        boolean[] booleanArray19 = org.apache.commons.lang3.ArrayUtils.add(booleanArray14, false);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray12);
        assertBooleanArrayEquals(booleanArray12, new boolean[] { true, true, true, true });
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { true, true, true, true });
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] { true, true, true, true, false });
    }

    @Test
    public void test5067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5067");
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
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray12, false, 3);
        boolean[] booleanArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray12, false);
        boolean[] booleanArray19 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray17, false);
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
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + (-1) + "'", int15 == (-1));
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] {});
    }

    @Test
    public void test5068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5068");
        long[] longArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_ARRAY;
        java.lang.Long[] longArray1 = org.apache.commons.lang3.ArrayUtils.toObject(longArray0);
        long[] longArray3 = new long[] { (byte) 10 };
        long[] longArray5 = new long[] { (byte) 10 };
        long[] longArray7 = new long[] { (byte) 10 };
        long[] longArray9 = new long[] { (byte) 10 };
        long[] longArray11 = new long[] { (byte) 10 };
        long[][] longArray12 = new long[][] { longArray3, longArray5, longArray7, longArray9, longArray11 };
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
        long[][] longArray49 = org.apache.commons.lang3.ArrayUtils.add(longArray12, (int) (short) 1, longArray48);
        long[] longArray50 = org.apache.commons.lang3.ArrayUtils.concat(longArray12);
        long[] longArray51 = org.apache.commons.lang3.ArrayUtils.addAll(longArray0, longArray50);
        java.lang.Long[] longArray52 = org.apache.commons.lang3.ArrayUtils.toObject(longArray50);
        long[] longArray54 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray52, (long) (short) -55);
        long[] longArray55 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray52);
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new long[] {});
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray12);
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
        org.junit.Assert.assertNotNull(longArray49);
        org.junit.Assert.assertNotNull(longArray50);
        org.junit.Assert.assertArrayEquals(longArray50, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray51);
        org.junit.Assert.assertArrayEquals(longArray51, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray52);
        org.junit.Assert.assertArrayEquals(longArray52, new java.lang.Long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray54);
        org.junit.Assert.assertArrayEquals(longArray54, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray55);
        org.junit.Assert.assertArrayEquals(longArray55, new long[] { 10L, 10L, 10L, 10L, 10L });
    }

    @Test
    public void test5069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5069");
        java.lang.Long[] longArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        long[] longArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray0);
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray0);
        long[] longArray4 = org.apache.commons.lang3.ArrayUtils.add(longArray2, (long) 14);
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new long[] {});
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] {});
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 14L });
    }

    @Test
    public void test5070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5070");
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
        java.lang.String str35 = mutableInt1.toString();
        int int37 = mutableInt1.addAndGet((java.lang.Number) (-1L));
        org.apache.commons.lang3.mutable.MutableInt mutableInt39 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int40 = mutableInt39.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt42 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt44 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int45 = mutableInt44.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt47 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int48 = mutableInt47.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt50 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt52 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray54 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray55 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray54;
        numberMutableArray55[0] = mutableInt42;
        numberMutableArray55[1] = mutableInt44;
        numberMutableArray55[2] = mutableInt47;
        numberMutableArray55[3] = mutableInt50;
        numberMutableArray55[4] = mutableInt52;
        org.apache.commons.lang3.mutable.MutableInt mutableInt67 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int68 = mutableInt67.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray69 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray55, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt67);
        int int70 = mutableInt39.compareTo(mutableInt67);
        double double71 = mutableInt39.doubleValue();
        java.lang.Integer int72 = mutableInt39.getValue();
        java.lang.Integer int73 = mutableInt39.toInteger();
        double double74 = mutableInt39.doubleValue();
        mutableInt1.setValue((java.lang.Number) mutableInt39);
        int int76 = mutableInt39.incrementAndGet();
        int int78 = mutableInt39.getAndAdd((int) '4');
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
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "2" + "'", str35, "2");
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 1 + "'", int37 == 1);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 1 + "'", int40 == 1);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 1 + "'", int45 == 1);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 1 + "'", int48 == 1);
        org.junit.Assert.assertNotNull(mutableArray54);
        org.junit.Assert.assertNotNull(numberMutableArray55);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 1 + "'", int68 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray69);
        org.junit.Assert.assertArrayEquals(numberMutableArray69, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + 0 + "'", int70 == 0);
        org.junit.Assert.assertTrue("'" + double71 + "' != '" + 1.0d + "'", double71 == 1.0d);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 1 + "'", int72 == 1);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + 1 + "'", int73 == 1);
        org.junit.Assert.assertTrue("'" + double74 + "' != '" + 1.0d + "'", double74 == 1.0d);
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 2 + "'", int76 == 2);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + 2 + "'", int78 == 2);
    }

    @Test
    public void test5071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5071");
        java.lang.reflect.Field[][][][] fieldArray0 = new java.lang.reflect.Field[][][][] {};
        java.lang.reflect.Field[][][] fieldArray1 = null;
        java.lang.reflect.Field[][][][] fieldArray2 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(fieldArray0, fieldArray1);
        org.junit.Assert.assertNotNull(fieldArray0);
        org.junit.Assert.assertArrayEquals(fieldArray0, new java.lang.reflect.Field[][][][] {});
        org.junit.Assert.assertNotNull(fieldArray2);
        org.junit.Assert.assertArrayEquals(fieldArray2, new java.lang.reflect.Field[][][][] {});
    }

    @Test
    public void test5072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5072");
        double[] doubleArray6 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray6, (double) 10L);
        double[] doubleArray10 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray8, 4);
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isEmpty(doubleArray18);
        java.util.BitSet bitSet23 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray18, (double) 10L, 0, (double) (byte) 10);
        double[] doubleArray24 = org.apache.commons.lang3.ArrayUtils.removeElements(doubleArray8, doubleArray18);
        java.lang.Double[] doubleArray25 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray18);
        double[] doubleArray27 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray18, (double) 10L);
        double[] doubleArray28 = null;
        double[] doubleArray29 = org.apache.commons.lang3.ArrayUtils.insert((int) (byte) 101, doubleArray18, doubleArray28);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray29, (-2147483643), 102);
        java.lang.Double[] doubleArray33 = org.apache.commons.lang3.ArrayUtils.toObject(doubleArray29);
        double[] doubleArray34 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray33);
        int int38 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray34, (double) 43, 1, (double) 1);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray10);
        org.junit.Assert.assertArrayEquals(doubleArray10, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(bitSet23);
        org.junit.Assert.assertEquals(bitSet23.toString(), "{2}");
        org.junit.Assert.assertNotNull(doubleArray24);
        org.junit.Assert.assertArrayEquals(doubleArray24, new double[] {}, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray25);
        org.junit.Assert.assertArrayEquals(doubleArray25, new java.lang.Double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d });
        org.junit.Assert.assertNotNull(doubleArray27);
        org.junit.Assert.assertArrayEquals(doubleArray27, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray29);
        org.junit.Assert.assertArrayEquals(doubleArray29, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray33);
        org.junit.Assert.assertArrayEquals(doubleArray33, new java.lang.Double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d });
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + (-1) + "'", int38 == (-1));
    }

    @Test
    public void test5073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5073");
        java.lang.Byte[] byteArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray0);
        java.util.BitSet bitSet4 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray1, (byte) -1, (-1));
        byte[] byteArray6 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray1, (byte) 6);
        byte[] byteArray11 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray17 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray11, byteArray17);
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray17, (byte) 10);
        int int23 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray20, (byte) 0, 5);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray1, byteArray20);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.contains(byteArray1, (byte) 6);
        byte[] byteArray28 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray1, (byte) 2);
        org.apache.commons.lang3.ArrayUtils.swap(byteArray1, 2147483636, (int) '4');
        org.apache.commons.lang3.ArrayUtils.reverse(byteArray1);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet4);
        org.junit.Assert.assertEquals(bitSet4.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 5 + "'", int23 == 5);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 2 });
    }

    @Test
    public void test5074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5074");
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
        int[] intArray14 = null;
        java.lang.Integer[] intArray15 = org.apache.commons.lang3.ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
        int[] intArray17 = org.apache.commons.lang3.ArrayUtils.toPrimitive(intArray15, (-5));
        int[] intArray18 = org.apache.commons.lang3.ArrayUtils.insert(0, intArray14, intArray17);
        boolean[] booleanArray19 = org.apache.commons.lang3.ArrayUtils.removeAll(booleanArray1, intArray14);
        int int22 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray19, true, 113);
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
        org.junit.Assert.assertNotNull(intArray15);
        org.junit.Assert.assertArrayEquals(intArray15, new java.lang.Integer[] {});
        org.junit.Assert.assertNotNull(intArray17);
        org.junit.Assert.assertArrayEquals(intArray17, new int[] {});
        org.junit.Assert.assertNull(intArray18);
        org.junit.Assert.assertNotNull(booleanArray19);
        assertBooleanArrayEquals(booleanArray19, new boolean[] {});
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
    }

    @Test
    public void test5075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5075");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt1.decrement();
        java.lang.Integer int3 = mutableInt1.getValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt5 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int6 = mutableInt5.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt8 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt13 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int14 = mutableInt13.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt18 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray20 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray21 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray20;
        numberMutableArray21[0] = mutableInt8;
        numberMutableArray21[1] = mutableInt10;
        numberMutableArray21[2] = mutableInt13;
        numberMutableArray21[3] = mutableInt16;
        numberMutableArray21[4] = mutableInt18;
        org.apache.commons.lang3.mutable.MutableInt mutableInt33 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int34 = mutableInt33.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray35 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray21, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt33);
        int int36 = mutableInt5.compareTo(mutableInt33);
        int int37 = mutableInt1.compareTo(mutableInt33);
        int int38 = mutableInt33.decrementAndGet();
        float float39 = mutableInt33.floatValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertNotNull(mutableArray20);
        org.junit.Assert.assertNotNull(numberMutableArray21);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 1 + "'", int34 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray35);
        org.junit.Assert.assertArrayEquals(numberMutableArray35, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + float39 + "' != '" + 0.0f + "'", float39 == 0.0f);
    }

    @Test
    public void test5076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5076");
        long[] longArray1 = null;
        long[] longArray4 = new long[] { 100, 2147483639 };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 0);
        long[] longArray10 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray10, (int) (byte) 100);
        java.lang.Long[] longArray13 = org.apache.commons.lang3.ArrayUtils.toObject(longArray10);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray10);
        long[] longArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray10, 1L);
        long[] longArray17 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray4, longArray16);
        long[] longArray21 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray21, (int) (byte) 100);
        long[] longArray25 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray21, (long) (byte) 1);
        long[] longArray29 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray29, (int) (byte) 100);
        long[] longArray32 = org.apache.commons.lang3.ArrayUtils.addAll(longArray25, longArray29);
        long[] longArray33 = org.apache.commons.lang3.ArrayUtils.addAll(longArray4, longArray32);
        long[] longArray34 = org.apache.commons.lang3.ArrayUtils.insert((int) '4', longArray1, longArray32);
        org.apache.commons.lang3.ArrayUtils.shift(longArray32, 54, (-101), 9);
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(longArray16);
        org.junit.Assert.assertArrayEquals(longArray16, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 100L, 2147483639L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray29);
        org.junit.Assert.assertArrayEquals(longArray29, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray32);
        org.junit.Assert.assertArrayEquals(longArray32, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray33);
        org.junit.Assert.assertArrayEquals(longArray33, new long[] { 100L, 2147483639L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNull(longArray34);
    }

    @Test
    public void test5077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5077");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Character[] charArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        char[] charArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(charArray3);
        char[] charArray11 = new char[] { '#', '4', ' ' };
        char[] charArray17 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray18 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray11, charArray17);
        char[] charArray20 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray18, 'a');
        char[] charArray23 = org.apache.commons.lang3.ArrayUtils.subarray(charArray20, 5, (int) (short) 10);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray23);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(charArray23);
        char[] charArray27 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray23, '#');
        char[] charArray28 = org.apache.commons.lang3.ArrayUtils.addAll(charArray6, charArray27);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.contains(charArray28, '4');
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertArrayEquals(charArray18, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray23);
// flaky "8) test5077(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray23, new char[] { '4', ' ' });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(charArray27);
// flaky "3) test5077(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray27, new char[] { '4', ' ' });
        org.junit.Assert.assertNotNull(charArray28);
// flaky "2) test5077(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray28, new char[] { ' ', ' ', ' ', '4', ' ' });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test5078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5078");
        int int2 = org.apache.commons.lang3.ArrayUtils.MathBridge.addExact((int) (byte) -5, (int) (short) 4);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + (-1) + "'", int2 == (-1));
    }

    @Test
    public void test5079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5079");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, true);
        org.apache.commons.lang3.ArrayUtils.reverse(booleanArray11);
        boolean[] booleanArray18 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray19 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray18);
        boolean boolean20 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(booleanArray18);
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray18);
        boolean[] booleanArray22 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray11, booleanArray18);
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(booleanArray18);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false });
        org.junit.Assert.assertNotNull(booleanArray18);
// flaky "9) test5079(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         assertBooleanArrayEquals(booleanArray18, new boolean[] { true, false, true, true, true });
        org.junit.Assert.assertNotNull(booleanArray19);
// flaky "2) test5079(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         assertBooleanArrayEquals(booleanArray19, new boolean[] { true, false, true, true, true });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(booleanArray22);
// flaky "4) test5079(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         assertBooleanArrayEquals(booleanArray22, new boolean[] { false, true, false, true, true, true });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test5080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5080");
        java.lang.Character[] charArray3 = new java.lang.Character[] { ' ', ' ', ' ' };
        java.lang.Character[] charArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray3);
        java.lang.Character[] charArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray4);
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean17 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray10, byteArray16);
        java.lang.Byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray10);
        byte[] byteArray23 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray23, byteArray29);
        byte[] byteArray31 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray10, byteArray23);
        byte[] byteArray32 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray23);
        java.util.BitSet bitSet34 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) charArray5, (java.lang.Object) byteArray23, (int) (byte) 100);
        char[] charArray35 = org.apache.commons.lang3.ArrayUtils.toPrimitive(charArray5);
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.contains(charArray35, '#');
        char[] charArray39 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray35, '#');
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new java.lang.Character[] { ' ', ' ', ' ' });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet34);
        org.junit.Assert.assertEquals(bitSet34.toString(), "{}");
        org.junit.Assert.assertNotNull(charArray35);
        org.junit.Assert.assertArrayEquals(charArray35, new char[] { ' ', ' ', ' ' });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(charArray39);
        org.junit.Assert.assertArrayEquals(charArray39, new char[] { '#', ' ', ' ', ' ' });
    }

    @Test
    public void test5081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5081");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray6);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray6);
        long[] longArray10 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray8, (long) (byte) 6);
        long[] longArray12 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray8, (long) 43);
        long[] longArray13 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray8);
        java.lang.Short[][] shortArray14 = new java.lang.Short[][] {};
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(shortArray14);
        java.util.Random random16 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) shortArray14, random16);
        java.lang.reflect.Field[] fieldArray18 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray19 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[] fieldArray20 = new java.lang.reflect.Field[] {};
        java.lang.reflect.Field[][] fieldArray21 = new java.lang.reflect.Field[][] { fieldArray18, fieldArray19, fieldArray20 };
        java.lang.reflect.Field[] fieldArray23 = org.apache.commons.lang3.ArrayUtils.EMPTY_FIELD_ARRAY;
        java.lang.reflect.Field[][] fieldArray24 = org.apache.commons.lang3.ArrayUtils.add(fieldArray21, (int) (byte) 1, fieldArray23);
        java.lang.Short[][] shortArray25 = new java.lang.Short[][] {};
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(shortArray25);
        java.lang.Object[][] objArray27 = org.apache.commons.lang3.ArrayUtils.nullTo((java.lang.Object[][]) fieldArray24, (java.lang.Object[][]) shortArray25);
        java.lang.Short[][] shortArray28 = org.apache.commons.lang3.ArrayUtils.removeElements(shortArray14, shortArray25);
        boolean boolean29 = org.apache.commons.lang3.ArrayUtils.isEmpty((java.lang.Object[]) shortArray28);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.containsAny((java.lang.Object[]) longArray8, (java.lang.Object[]) shortArray28);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray12);
        org.junit.Assert.assertArrayEquals(longArray12, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertArrayEquals(shortArray14, new java.lang.Short[][] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(fieldArray18);
        org.junit.Assert.assertArrayEquals(fieldArray18, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray19);
        org.junit.Assert.assertArrayEquals(fieldArray19, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray20);
        org.junit.Assert.assertArrayEquals(fieldArray20, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray21);
        org.junit.Assert.assertNotNull(fieldArray23);
        org.junit.Assert.assertArrayEquals(fieldArray23, new java.lang.reflect.Field[] {});
        org.junit.Assert.assertNotNull(fieldArray24);
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new java.lang.Short[][] {});
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(objArray27);
        org.junit.Assert.assertNotNull(shortArray28);
        org.junit.Assert.assertArrayEquals(shortArray28, new java.lang.Short[][] {});
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test5082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5082");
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
        org.apache.commons.lang3.mutable.MutableInt mutableInt57 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int58 = mutableInt57.intValue();
        int int60 = mutableInt57.addAndGet((-2));
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray61 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray50, mutableInt57);
        org.apache.commons.lang3.ArrayUtils.reverse((java.lang.Object[]) mutableIntArray61);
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
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 1 + "'", int58 == 1);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + (-1) + "'", int60 == (-1));
        org.junit.Assert.assertNotNull(mutableIntArray61);
    }

    @Test
    public void test5083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5083");
        java.lang.Object[] objArray0 = null;
        java.lang.Boolean[] booleanArray5 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        boolean[] booleanArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        byte[] byteArray10 = new byte[] { (byte) 0 };
        byte[] byteArray12 = new byte[] { (byte) 0 };
        byte[] byteArray14 = new byte[] { (byte) 0 };
        byte[] byteArray16 = new byte[] { (byte) 0 };
        byte[][] byteArray17 = new byte[][] { byteArray10, byteArray12, byteArray14, byteArray16 };
        byte[][] byteArray19 = org.apache.commons.lang3.ArrayUtils.remove(byteArray17, 1);
        int int21 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) booleanArray5, (java.lang.Object) byteArray19, 0);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isSameLength(objArray0, (java.lang.Object[]) byteArray19);
        java.lang.Long[] longArray23 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_OBJECT_ARRAY;
        long[] longArray25 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray23, (long) 100);
        byte[] byteArray30 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray36 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray30, byteArray36);
        java.lang.Byte[] byteArray38 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray30);
        java.util.BitSet bitSet40 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) longArray23, (java.lang.Object) byteArray38, (int) (short) 0);
        java.lang.Byte[] byteArray41 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray38);
        byte[] byteArray43 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray38, (byte) 0);
        byte[] byteArray48 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray54 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean55 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray48, byteArray54);
        byte[] byteArray57 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray54, (byte) 10);
        java.util.BitSet bitSet60 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray54, (byte) 0, 10);
        java.util.BitSet bitSet62 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray54, (byte) 1);
        byte[] byteArray64 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray54, (byte) 0);
        byte[] byteArray65 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray43, byteArray54);
        byte[] byteArray66 = org.apache.commons.lang3.ArrayUtils.clone(byteArray43);
        java.util.BitSet bitSet67 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) byteArray19, (java.lang.Object) byteArray66);
        byte[] byteArray68 = org.apache.commons.lang3.ArrayUtils.concat(byteArray19);
        org.junit.Assert.assertNotNull(booleanArray5);
        org.junit.Assert.assertArrayEquals(booleanArray5, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(longArray23);
        org.junit.Assert.assertArrayEquals(longArray23, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet40);
        org.junit.Assert.assertEquals(bitSet40.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet60);
        org.junit.Assert.assertEquals(bitSet60.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet62);
        org.junit.Assert.assertEquals(bitSet62.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet67);
        org.junit.Assert.assertEquals(bitSet67.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
    }

    @Test
    public void test5084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5084");
        java.lang.Long[] longArray2 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray5 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray8 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray11 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray14 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray17 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[][] longArray18 = new java.lang.Long[][] { longArray2, longArray5, longArray8, longArray11, longArray14, longArray17 };
        java.lang.Long[] longArray20 = org.apache.commons.lang3.ArrayUtils.get(longArray18, (int) (short) 1);
        java.lang.String[] strArray22 = org.apache.commons.lang3.ArrayUtils.toStringArray((java.lang.Object[]) longArray18, "{}");
        java.lang.String[] strArray23 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(strArray22);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isArrayIndexValid((java.lang.Comparable<java.lang.String>[]) strArray23, (int) (byte) 94);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray18);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(strArray22);
// flaky "7) test5084(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] { "[Ljava.lang.Long;@1f94454c", "[Ljava.lang.Long;@75fe729a", "[Ljava.lang.Long;@3bd6f8ab", "[Ljava.lang.Long;@1a08db9", "[Ljava.lang.Long;@3c2306e4", "[Ljava.lang.Long;@3acfd958" });
        org.junit.Assert.assertNotNull(strArray23);
// flaky "10) test5084(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] { "[Ljava.lang.Long;@1f94454c", "[Ljava.lang.Long;@75fe729a", "[Ljava.lang.Long;@3bd6f8ab", "[Ljava.lang.Long;@1a08db9", "[Ljava.lang.Long;@3c2306e4", "[Ljava.lang.Long;@3acfd958" });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test5085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5085");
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
        double[] doubleArray45 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray43, (double) '#');
        org.apache.commons.lang3.ArrayUtils.reverse(doubleArray45);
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
        org.junit.Assert.assertNotNull(doubleArray45);
        org.junit.Assert.assertArrayEquals(doubleArray45, new double[] { 10.0d, 10.0d, (-1.0d), 100.0d, 0.0d, 100.0d }, 1.0E-15);
    }

    @Test
    public void test5086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5086");
        float[] floatArray0 = null;
        float[] floatArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray0, (float) 56);
        boolean boolean3 = org.apache.commons.lang3.ArrayUtils.isSorted(floatArray2);
        org.junit.Assert.assertNotNull(floatArray2);
        org.junit.Assert.assertArrayEquals(floatArray2, new float[] { 56.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test5087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5087");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray8 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray8);
        int int12 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray9, false, (int) ' ');
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray9, true);
        boolean[] booleanArray15 = org.apache.commons.lang3.ArrayUtils.addAll(booleanArray2, booleanArray9);
        boolean[] booleanArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray2, false);
        boolean[] booleanArray20 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray2, 0, (-100));
        boolean[] booleanArray26 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray27 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray26);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray27, (int) (byte) 0, (int) (byte) 0, 2147483639);
        boolean[] booleanArray33 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray27, false);
        boolean[] booleanArray35 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray27, false);
        org.apache.commons.lang3.ArrayUtils.swap(booleanArray35, 94, (int) (short) 0, 43);
        boolean boolean40 = org.apache.commons.lang3.ArrayUtils.isSorted(booleanArray35);
        boolean[] booleanArray41 = org.apache.commons.lang3.ArrayUtils.removeElements(booleanArray20, booleanArray35);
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
        org.junit.Assert.assertNotNull(booleanArray17);
        assertBooleanArrayEquals(booleanArray17, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray20);
        assertBooleanArrayEquals(booleanArray20, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray26);
        assertBooleanArrayEquals(booleanArray26, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray27);
        assertBooleanArrayEquals(booleanArray27, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { true, true, true, true });
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { true, true, true, true });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(booleanArray41);
        assertBooleanArrayEquals(booleanArray41, new boolean[] {});
    }

    @Test
    public void test5088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5088");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        java.util.BitSet bitSet16 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray10, (byte) 0, 10);
        java.util.BitSet bitSet18 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray10, (byte) 1);
        int int20 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 54);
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
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
    }

    @Test
    public void test5089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5089");
        float[] floatArray7 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray8 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray7);
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray7, (int) (byte) 10, (int) (short) 10);
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray7);
        float[] floatArray18 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet21 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray18, (float) (short) 0, (int) (short) -1);
        float[] floatArray22 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray22, 10, (int) (short) 0);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray18, floatArray22);
        float[] floatArray28 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray18, (float) 2147483639);
        float[] floatArray30 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray28, (float) 'a');
        boolean boolean31 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray7, floatArray30);
        float[] floatArray38 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray39 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray38);
        float[] floatArray42 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray38, (int) (byte) 10, (int) (short) 10);
        boolean boolean43 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray38);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray38, 9, (int) 'a', (int) 'a');
        float[] floatArray48 = org.apache.commons.lang3.ArrayUtils.insert(1, floatArray30, floatArray38);
        int int51 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray38, (float) 200, (int) (short) 2);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray8);
        org.junit.Assert.assertArrayEquals(floatArray8, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(floatArray18);
        org.junit.Assert.assertArrayEquals(floatArray18, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet21);
        org.junit.Assert.assertEquals(bitSet21.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray22);
        org.junit.Assert.assertArrayEquals(floatArray22, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(floatArray28);
        org.junit.Assert.assertArrayEquals(floatArray28, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray30);
        org.junit.Assert.assertArrayEquals(floatArray30, new float[] { 97.0f, 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(floatArray38);
        org.junit.Assert.assertArrayEquals(floatArray38, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray39);
        org.junit.Assert.assertArrayEquals(floatArray39, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray42);
        org.junit.Assert.assertArrayEquals(floatArray42, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(floatArray48);
        org.junit.Assert.assertArrayEquals(floatArray48, new float[] { 97.0f, 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + (-1) + "'", int51 == (-1));
    }

    @Test
    public void test5090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5090");
        int[] intArray1 = new int[] { (short) 10 };
        java.util.Random random2 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray1, random2);
        int[] intArray5 = org.apache.commons.lang3.ArrayUtils.removeElement(intArray1, (int) (short) 10);
        int[] intArray8 = org.apache.commons.lang3.ArrayUtils.subarray(intArray1, (int) (byte) 101, (int) '#');
        java.util.BitSet bitSet10 = org.apache.commons.lang3.ArrayUtils.indexesOf(intArray8, (int) (short) 124);
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new int[] {});
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new int[] {});
        org.junit.Assert.assertNotNull(bitSet10);
        org.junit.Assert.assertEquals(bitSet10.toString(), "{}");
    }

    @Test
    public void test5091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5091");
        java.lang.Byte[] byteArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray0);
        java.util.BitSet bitSet4 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray1, (byte) -1, (-1));
        byte[] byteArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray1);
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray5);
        byte[] byteArray8 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray5, (byte) 0);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet4);
        org.junit.Assert.assertEquals(bitSet4.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0 });
    }

    @Test
    public void test5092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5092");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        double[] doubleArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray11, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.add(doubleArray11, 100.0d);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray11);
        java.util.BitSet bitSet20 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray11, (double) '4', (int) (byte) -1, (double) 10);
        java.util.BitSet bitSet23 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray11, (double) (byte) -1, (int) (byte) 6);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray11, (int) ' ', (int) (byte) 1, 2147483636);
        java.util.BitSet bitSet29 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray11, (double) (-1.0f));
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
        org.junit.Assert.assertNotNull(bitSet23);
        org.junit.Assert.assertEquals(bitSet23.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet29);
        org.junit.Assert.assertEquals(bitSet29.toString(), "{1, 3}");
    }

    @Test
    public void test5093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5093");
        boolean[][] booleanArray0 = new boolean[][] {};
        boolean[] booleanArray1 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray0);
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray1);
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray1, 101, 0);
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray1);
        boolean[] booleanArray8 = org.apache.commons.lang3.ArrayUtils.removeElement(booleanArray6, false);
        org.junit.Assert.assertNotNull(booleanArray0);
        org.junit.Assert.assertArrayEquals(booleanArray0, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray1);
        assertBooleanArrayEquals(booleanArray1, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] {});
    }

    @Test
    public void test5094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5094");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.add(shortArray6, (short) (byte) 10);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray18, (int) (short) 0, 10);
        short[] shortArray24 = org.apache.commons.lang3.ArrayUtils.add(shortArray18, (int) (byte) 1, (short) 100);
        short[] shortArray31 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray31, (int) '#', 1);
        short[] shortArray35 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray31);
        short[] shortArray36 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray35);
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray24, shortArray36);
        short[] shortArray38 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray36);
        short[] shortArray40 = org.apache.commons.lang3.ArrayUtils.add(shortArray38, (short) 198);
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
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 198 });
    }

    @Test
    public void test5095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5095");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        org.apache.commons.lang3.ArrayUtils.shift(floatArray6, (int) 'a', 1, (int) '4');
        boolean boolean12 = org.apache.commons.lang3.ArrayUtils.isSorted(floatArray6);
        java.util.Random random13 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray6, random13);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray6, 207, 14, (int) (byte) 101);
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test5096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5096");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        int int15 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray10, (byte) 10);
        byte[] byteArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 10);
        byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray17);
        int int21 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray17, (byte) 6, (-1));
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isEmpty(byteArray17);
        byte[] byteArray27 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray33 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean34 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray27, byteArray33);
        byte[] byteArray36 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray33, (byte) 10);
        java.util.BitSet bitSet39 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray33, (byte) 0, 10);
        java.util.BitSet bitSet41 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray33, (byte) 1);
        byte[] byteArray43 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray33, (byte) 0);
        byte[] byteArray48 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray54 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean55 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray48, byteArray54);
        byte[] byteArray57 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray54, (byte) 10);
        int int59 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray54, (byte) 10);
        byte[] byteArray61 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray54, (byte) 10);
        byte[] byteArray66 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean67 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray66);
        boolean boolean68 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray61, byteArray66);
        int int70 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray61, (byte) -1);
        byte[] byteArray71 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray43, byteArray61);
        java.util.BitSet bitSet73 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray43, (byte) 6);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray43, 1);
        boolean boolean76 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray17, byteArray43);
        byte[] byteArray78 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray17, (byte) 101);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray80 = org.apache.commons.lang3.ArrayUtils.remove(byteArray17, 43);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 43, Length: 5");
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
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet39);
        org.junit.Assert.assertEquals(bitSet39.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet41);
        org.junit.Assert.assertEquals(bitSet41.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 0, (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + 3 + "'", int70 == 3);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(bitSet73);
        org.junit.Assert.assertEquals(bitSet73.toString(), "{}");
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] { (byte) 101, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
    }

    @Test
    public void test5097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5097");
        char[] charArray5 = new char[] { '#', '4', ' ' };
        char[] charArray11 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray12 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray5, charArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray5);
        char[] charArray16 = new char[] { ' ', 'a' };
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray5, charArray16);
        org.apache.commons.lang3.ArrayUtils.reverse(charArray5);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray5);
        org.apache.commons.lang3.ArrayUtils.swap(charArray5, (int) (byte) 6, 4);
        char[] charArray27 = new char[] { '#', '4', ' ' };
        char[] charArray33 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray34 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray27, charArray33);
        char[] charArray36 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray34, 'a');
        char[] charArray38 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray36, '4');
        org.apache.commons.lang3.ArrayUtils.shift(charArray38, (int) (short) -1);
        char[] charArray42 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray38, 'a');
        char[] charArray43 = org.apache.commons.lang3.ArrayUtils.removeElements(charArray5, charArray42);
        char[] charArray49 = new char[] { '#', '4', ' ' };
        char[] charArray55 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray56 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray49, charArray55);
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray49);
        char[] charArray60 = new char[] { ' ', 'a' };
        char[] charArray61 = org.apache.commons.lang3.ArrayUtils.insert(1, charArray49, charArray60);
        boolean boolean62 = org.apache.commons.lang3.ArrayUtils.isSorted(charArray61);
        char[] charArray67 = new char[] { '#', '4', ' ' };
        char[] charArray73 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray74 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray67, charArray73);
        char[] charArray76 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray74, 'a');
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray74);
        char[] charArray79 = org.apache.commons.lang3.ArrayUtils.remove(charArray74, (int) (byte) 1);
        char[] charArray80 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(charArray79);
        boolean boolean81 = org.apache.commons.lang3.ArrayUtils.isSameLength(charArray61, charArray80);
        boolean boolean82 = org.apache.commons.lang3.ArrayUtils.isSameLength(charArray42, charArray61);
        org.junit.Assert.assertNotNull(charArray5);
// flaky "8) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray5, new char[] { ' ', '4', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "11) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', ' ', 'a', '4', ' ' });
// flaky "1) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(charArray27);
        org.junit.Assert.assertArrayEquals(charArray27, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray33);
        org.junit.Assert.assertArrayEquals(charArray33, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray36);
        org.junit.Assert.assertArrayEquals(charArray36, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray38);
        org.junit.Assert.assertArrayEquals(charArray38, new char[] { '4', '4', ' ', '#', '#', '4', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray42);
        org.junit.Assert.assertArrayEquals(charArray42, new char[] { 'a', '4', '4', ' ', '#', '#', '4', ' ', '4' });
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] {});
        org.junit.Assert.assertNotNull(charArray49);
// flaky "3) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray49, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray55);
        org.junit.Assert.assertArrayEquals(charArray55, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray56);
        org.junit.Assert.assertArrayEquals(charArray56, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray60);
        org.junit.Assert.assertArrayEquals(charArray60, new char[] { ' ', 'a' });
        org.junit.Assert.assertNotNull(charArray61);
// flaky "3) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray61, new char[] { '#', ' ', 'a', '4', ' ' });
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(charArray67);
        org.junit.Assert.assertArrayEquals(charArray67, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray73);
        org.junit.Assert.assertArrayEquals(charArray73, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray74);
// flaky "2) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray74, new char[] { '4', '4', 'a', ' ', '#', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray76);
        org.junit.Assert.assertArrayEquals(charArray76, new char[] { '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray79);
// flaky "5) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray79, new char[] { '4', 'a', ' ', '#', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray80);
// flaky "1) test5097(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray80, new char[] { '4', 'a', ' ', '#', '4', ' ', '#' });
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
    }

    @Test
    public void test5098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5098");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray10, ' ');
        char[] charArray16 = org.apache.commons.lang3.ArrayUtils.add(charArray13, (int) (byte) 3, '4');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { ' ', '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { ' ', '4', 'a', '4', '4', ' ', '#' });
    }

    @Test
    public void test5099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5099");
        float[] floatArray0 = null;
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray0, (-8), (int) (short) 10);
    }

    @Test
    public void test5100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5100");
        long[] longArray4 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 100);
        java.lang.Long[] longArray7 = org.apache.commons.lang3.ArrayUtils.toObject(longArray4);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray4);
        long[] longArray10 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray4, 1L);
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray4, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray4, (int) ' ', 4, 2);
        java.lang.Long[] longArray17 = org.apache.commons.lang3.ArrayUtils.toObject(longArray4);
        long[] longArray21 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray21, (int) (byte) 100);
        java.lang.Long[] longArray24 = org.apache.commons.lang3.ArrayUtils.toObject(longArray21);
        boolean boolean25 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray21);
        long[] longArray27 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray21, 1L);
        java.util.BitSet bitSet29 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray21, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray21, (int) ' ', 4, 2);
        long[] longArray37 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray37, (int) (byte) 100);
        long[] longArray41 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray37, (long) (byte) 1);
        java.util.BitSet bitSet43 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray37, (long) 4);
        long[] longArray44 = org.apache.commons.lang3.ArrayUtils.addAll(longArray21, longArray37);
        org.apache.commons.lang3.ArrayUtils.swap(longArray44, 100, 0);
        long[] longArray51 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray51, (int) (byte) 100);
        long[] longArray55 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray51, (long) (byte) 1);
        long[] longArray59 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray59, (int) (byte) 100);
        long[] longArray62 = org.apache.commons.lang3.ArrayUtils.addAll(longArray55, longArray59);
        int int64 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray62, (long) 1);
        long[] longArray68 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray68, (int) (byte) 100);
        long[] longArray72 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray68, (long) (byte) 1);
        long[] longArray76 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray76, (int) (byte) 100);
        long[] longArray79 = org.apache.commons.lang3.ArrayUtils.addAll(longArray72, longArray76);
        org.apache.commons.lang3.ArrayUtils.shift(longArray79, 10);
        long[] longArray82 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray62, longArray79);
        boolean boolean83 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray62);
        long[] longArray84 = org.apache.commons.lang3.ArrayUtils.clone(longArray62);
        long[] longArray85 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray44, longArray84);
        org.apache.commons.lang3.ArrayUtils.shift(longArray85, 200);
        long[] longArray89 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray85, 0L);
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray90 = org.apache.commons.lang3.ArrayUtils.insert((-1), longArray4, longArray85);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: -1, Length: 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet29);
        org.junit.Assert.assertEquals(bitSet29.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray37);
        org.junit.Assert.assertArrayEquals(longArray37, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray41);
        org.junit.Assert.assertArrayEquals(longArray41, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet43);
        org.junit.Assert.assertEquals(bitSet43.toString(), "{}");
        org.junit.Assert.assertNotNull(longArray44);
        org.junit.Assert.assertArrayEquals(longArray44, new long[] { 1L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray51);
        org.junit.Assert.assertArrayEquals(longArray51, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray55);
        org.junit.Assert.assertArrayEquals(longArray55, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray59);
        org.junit.Assert.assertArrayEquals(longArray59, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray62);
        org.junit.Assert.assertArrayEquals(longArray62, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 2 + "'", int64 == 2);
        org.junit.Assert.assertNotNull(longArray68);
        org.junit.Assert.assertArrayEquals(longArray68, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray72);
        org.junit.Assert.assertArrayEquals(longArray72, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray76);
        org.junit.Assert.assertArrayEquals(longArray76, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray79);
        org.junit.Assert.assertArrayEquals(longArray79, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray82);
        org.junit.Assert.assertArrayEquals(longArray82, new long[] {});
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertNotNull(longArray84);
        org.junit.Assert.assertArrayEquals(longArray84, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray85);
        org.junit.Assert.assertArrayEquals(longArray85, new long[] { 1L });
        org.junit.Assert.assertNotNull(longArray89);
        org.junit.Assert.assertArrayEquals(longArray89, new long[] { 1L });
    }

    @Test
    public void test5101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5101");
        int int2 = org.apache.commons.lang3.ArrayUtils.MathBridge.addExact(490, 91);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 581 + "'", int2 == 581);
    }

    @Test
    public void test5102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5102");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        int int11 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) 100, 1);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray8, (int) '#', 9);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, (double) 2);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray8, 6);
        int int22 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, 0.0d, (int) (short) 102, (double) (short) 101);
        int int24 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray8, (double) 203);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 5 + "'", int22 == 5);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
    }

    @Test
    public void test5103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5103");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray5, (float) 2147483639);
        float[] floatArray17 = org.apache.commons.lang3.ArrayUtils.add(floatArray15, (float) 9);
        int int20 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray15, (float) (short) -1, (int) (short) -2);
        float[] floatArray23 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray15, 0, 2147483636);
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
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(floatArray23);
        org.junit.Assert.assertArrayEquals(floatArray23, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5104");
        float[] floatArray6 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray6);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray6, (int) (byte) 10, (int) (short) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray6);
        java.util.BitSet bitSet13 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray6, (float) (byte) 10);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.add(floatArray6, (float) 10);
        float[] floatArray16 = org.apache.commons.lang3.ArrayUtils.clone(floatArray6);
        float[] floatArray23 = new float[] { 2147483639, (-1), 1L, 100L, ' ', (byte) -1 };
        java.lang.Float[] floatArray24 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray23);
        float[] floatArray27 = org.apache.commons.lang3.ArrayUtils.subarray(floatArray23, (int) (byte) 10, (int) (short) 10);
        float[] floatArray28 = org.apache.commons.lang3.ArrayUtils.clone(floatArray23);
        boolean boolean29 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray16, floatArray23);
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
        org.junit.Assert.assertNotNull(floatArray16);
        org.junit.Assert.assertArrayEquals(floatArray16, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray23);
        org.junit.Assert.assertArrayEquals(floatArray23, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray24);
        org.junit.Assert.assertArrayEquals(floatArray24, new java.lang.Float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) });
        org.junit.Assert.assertNotNull(floatArray27);
        org.junit.Assert.assertArrayEquals(floatArray27, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray28);
        org.junit.Assert.assertArrayEquals(floatArray28, new float[] { 2.1474836E9f, (-1.0f), 1.0f, 100.0f, 32.0f, (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test5105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5105");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        byte[] byteArray14 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray10, (int) (byte) 0, (int) (short) 10, (-2));
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.add(byteArray10, (byte) -1);
        byte[] byteArray22 = org.apache.commons.lang3.ArrayUtils.add(byteArray10, (byte) 2);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.contains(byteArray10, (byte) 6);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1, (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 1, (byte) -1, (byte) 0, (byte) 100, (byte) 1, (byte) 2 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test5106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5106");
        double[] doubleArray5 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray11 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray17 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray23 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray29 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[] doubleArray35 = new double[] { (short) 0, 6L, (short) 10, (byte) 100, 2 };
        double[][] doubleArray36 = new double[][] { doubleArray5, doubleArray11, doubleArray17, doubleArray23, doubleArray29, doubleArray35 };
        double[] doubleArray37 = org.apache.commons.lang3.ArrayUtils.concat(doubleArray36);
        double[] doubleArray39 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray37, 0.0d);
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray17);
        org.junit.Assert.assertArrayEquals(doubleArray17, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray29);
        org.junit.Assert.assertArrayEquals(doubleArray29, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray35);
        org.junit.Assert.assertArrayEquals(doubleArray35, new double[] { 0.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertNotNull(doubleArray39);
        org.junit.Assert.assertArrayEquals(doubleArray39, new double[] { 6.0d, 10.0d, 100.0d, 2.0d, 6.0d, 10.0d, 100.0d, 2.0d, 6.0d, 10.0d, 100.0d, 2.0d, 6.0d, 10.0d, 100.0d, 2.0d, 6.0d, 10.0d, 100.0d, 2.0d, 6.0d, 10.0d, 100.0d, 2.0d }, 1.0E-15);
    }

    @Test
    public void test5107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5107");
        char[][][][] charArray0 = new char[][][][] {};
        char[][][][] charArray1 = new char[][][][] {};
        char[][][][] charArray2 = new char[][][][] {};
        char[][][][] charArray3 = new char[][][][] {};
        char[][][][] charArray4 = new char[][][][] {};
        char[][][][][] charArray5 = new char[][][][][] { charArray0, charArray1, charArray2, charArray3, charArray4 };
        java.lang.Class<char[][][][]> charArrayClass6 = org.apache.commons.lang3.ArrayUtils.getComponentType(charArray5);
        char[][][][][] charArray7 = new char[][][][][] {};
        char[][][][][][] charArray8 = new char[][][][][][] { charArray7 };
        char[][][][] charArray10 = new char[][][][] {};
        char[][][][] charArray11 = new char[][][][] {};
        char[][][][] charArray12 = new char[][][][] {};
        char[][][][] charArray13 = new char[][][][] {};
        char[][][][] charArray14 = new char[][][][] {};
        char[][][][][] charArray15 = new char[][][][][] { charArray10, charArray11, charArray12, charArray13, charArray14 };
        java.lang.Class<char[][][][]> charArrayClass16 = org.apache.commons.lang3.ArrayUtils.getComponentType(charArray15);
        char[][][][][] charArray17 = org.apache.commons.lang3.ArrayUtils.get(charArray8, 103, charArray15);
        char[][][][][] charArray18 = org.apache.commons.lang3.ArrayUtils.nullTo(charArray5, charArray15);
        org.junit.Assert.assertNotNull(charArray0);
        org.junit.Assert.assertArrayEquals(charArray0, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray1);
        org.junit.Assert.assertArrayEquals(charArray1, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertNotNull(charArrayClass6);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[][][][][] {});
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[][][][] {});
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertNotNull(charArrayClass16);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertNotNull(charArray18);
    }

    @Test
    public void test5108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5108");
        float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        boolean boolean2 = org.apache.commons.lang3.ArrayUtils.isSorted(floatArray1);
        float[] floatArray3 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray3, 10, (int) (short) 0);
        int int8 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray3, (float) 2147483640);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 10, floatArray1, floatArray3);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray9);
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray10, (-2.0f));
        org.apache.commons.lang3.ArrayUtils.shift(floatArray10, (int) (byte) 100, (int) (byte) 0, 51);
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{}");
    }

    @Test
    public void test5109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5109");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int26 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, 1.0d, 3);
        int int29 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray16, (double) 102, (int) (byte) 10);
        double[] doubleArray31 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray16, 0.0d);
        java.lang.String str32 = org.apache.commons.lang3.ArrayUtils.toString((java.lang.Object) doubleArray31);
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
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + (-1) + "'", int29 == (-1));
        org.junit.Assert.assertNotNull(doubleArray31);
        org.junit.Assert.assertArrayEquals(doubleArray31, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "{97.0,-1.0,1.0,-1.0,100.0}" + "'", str32, "{97.0,-1.0,1.0,-1.0,100.0}");
    }

    @Test
    public void test5110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5110");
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
        org.apache.commons.lang3.ArrayUtils.shift(shortArray13, (int) (short) 0);
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray13, (int) (short) 198, 2147483636);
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
    public void test5111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5111");
        int[] intArray0 = null;
        int[] intArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(intArray0, 98);
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] { 98 });
    }

    @Test
    public void test5112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5112");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        long[] longArray11 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, (int) (byte) 100);
        long[] longArray14 = org.apache.commons.lang3.ArrayUtils.addAll(longArray7, longArray11);
        java.util.Random random15 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray11, random15);
        long[] longArray19 = org.apache.commons.lang3.ArrayUtils.subarray(longArray11, (int) (short) 91, (-1));
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray19, (long) 12);
        org.apache.commons.lang3.ArrayUtils.shift(longArray21, (-5), 95, (int) (short) 110);
        int int27 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray21, (long) 9);
        java.lang.Long[] longArray28 = org.apache.commons.lang3.ArrayUtils.toObject(longArray21);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray19);
        org.junit.Assert.assertArrayEquals(longArray19, new long[] {});
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] {});
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
        org.junit.Assert.assertNotNull(longArray28);
        org.junit.Assert.assertArrayEquals(longArray28, new java.lang.Long[] {});
    }

    @Test
    public void test5113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5113");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.add(shortArray6, (short) (byte) 10);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray18, (int) (short) 0, 10);
        short[] shortArray24 = org.apache.commons.lang3.ArrayUtils.add(shortArray18, (int) (byte) 1, (short) 100);
        short[] shortArray31 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray31, (int) '#', 1);
        short[] shortArray35 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray31);
        short[] shortArray36 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray35);
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray24, shortArray36);
        java.util.Random random38 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray24, random38);
        java.lang.Short[] shortArray40 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray24);
        short[] shortArray42 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray40, (short) 100);
        java.util.Random random43 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray42, random43);
        boolean boolean45 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray42);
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
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new java.lang.Short[] { (short) -1, (short) 100, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertArrayEquals(shortArray42, new short[] { (short) -1, (short) 100, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1, (short) 10 });
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test5114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5114");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray7, (int) 'a');
        java.util.BitSet bitSet12 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray7, (double) (short) -1, (int) '4');
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.addFirst(doubleArray7, (double) 1);
        int int16 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray14, (double) 6);
        boolean boolean17 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(doubleArray14);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray14, (double) (-55));
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.add(doubleArray14, 95, (double) 97.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 95, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { (-1.0d), 100.0d, 97.0d, (-1.0d), 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet12);
        org.junit.Assert.assertEquals(bitSet12.toString(), "{}");
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 1.0d, (-1.0d), 100.0d, 97.0d, (-1.0d), 1.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + (-1) + "'", int16 == (-1));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test5115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5115");
        long[] longArray0 = null;
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray0, (long) 194);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { 194L });
    }

    @Test
    public void test5116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5116");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray9 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray7, 4);
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray7);
        double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray7, (double) (short) 10);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.addFirst(doubleArray12, 0.0d);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.add(doubleArray12, (double) (-5));
        org.junit.Assert.assertNotNull(doubleArray5);
        org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray9);
        org.junit.Assert.assertArrayEquals(doubleArray9, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 0.0d, 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, (-5.0d) }, 1.0E-15);
    }

    @Test
    public void test5117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5117");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.add(shortArray6, (short) (byte) 10);
        short[] shortArray21 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray18, (int) (short) 0, 10);
        short[] shortArray24 = org.apache.commons.lang3.ArrayUtils.add(shortArray18, (int) (byte) 1, (short) 100);
        short[] shortArray31 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray31, (int) '#', 1);
        short[] shortArray35 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray31);
        short[] shortArray36 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray35);
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.isSameLength(shortArray24, shortArray36);
        short[] shortArray44 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray44, (int) '#', 1);
        short[] shortArray50 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray44, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray51 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray50);
        double[] doubleArray58 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray58, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray68 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray70 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray68, (double) 10L);
        double[] doubleArray71 = new double[] {};
        boolean boolean73 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray71, 0.0d);
        double[] doubleArray74 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray68, doubleArray71);
        double[] doubleArray75 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray58, doubleArray68);
        double[] doubleArray77 = org.apache.commons.lang3.ArrayUtils.add(doubleArray58, (double) 10L);
        int int78 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) shortArray51, (java.lang.Object) doubleArray58);
        short[] shortArray80 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray51, (short) (byte) 100);
        int int83 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray80, (short) 10, (int) (byte) 100);
        short[] shortArray84 = org.apache.commons.lang3.ArrayUtils.removeElements(shortArray36, shortArray80);
        short[] shortArray87 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray80, (int) (byte) 101, (-5));
        java.util.Random random88 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray80, random88);
        int int91 = org.apache.commons.lang3.ArrayUtils.indexOf(shortArray80, (short) (byte) 101);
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
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray36);
        org.junit.Assert.assertArrayEquals(shortArray36, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(shortArray44);
        org.junit.Assert.assertArrayEquals(shortArray44, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray50);
        org.junit.Assert.assertArrayEquals(shortArray50, new short[] {});
        org.junit.Assert.assertNotNull(shortArray51);
        org.junit.Assert.assertArrayEquals(shortArray51, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(doubleArray58);
        org.junit.Assert.assertArrayEquals(doubleArray58, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray68);
        org.junit.Assert.assertArrayEquals(doubleArray68, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray70);
        org.junit.Assert.assertArrayEquals(doubleArray70, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray71);
        org.junit.Assert.assertArrayEquals(doubleArray71, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(doubleArray74);
        org.junit.Assert.assertArrayEquals(doubleArray74, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray75);
        org.junit.Assert.assertArrayEquals(doubleArray75, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray77);
        org.junit.Assert.assertArrayEquals(doubleArray77, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + (-1) + "'", int78 == (-1));
        org.junit.Assert.assertNotNull(shortArray80);
        org.junit.Assert.assertArrayEquals(shortArray80, new short[] {});
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + (-1) + "'", int83 == (-1));
        org.junit.Assert.assertNotNull(shortArray84);
        org.junit.Assert.assertArrayEquals(shortArray84, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray87);
        org.junit.Assert.assertArrayEquals(shortArray87, new short[] {});
        org.junit.Assert.assertTrue("'" + int91 + "' != '" + (-1) + "'", int91 == (-1));
    }

    @Test
    public void test5118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5118");
        java.lang.Object[] objArray0 = null;
        java.lang.Short[] shortArray1 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_OBJECT_ARRAY;
        boolean boolean2 = org.apache.commons.lang3.ArrayUtils.containsAny(objArray0, (java.lang.Object[]) shortArray1);
        java.lang.Short[] shortArray3 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray1);
        short[] shortArray4 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray3);
        java.lang.Short[] shortArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray3);
        boolean boolean6 = org.apache.commons.lang3.ArrayUtils.isEmpty((java.lang.Object[]) shortArray3);
        org.junit.Assert.assertNotNull(shortArray1);
        org.junit.Assert.assertArrayEquals(shortArray1, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(shortArray4);
        org.junit.Assert.assertArrayEquals(shortArray4, new short[] {});
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new java.lang.Short[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test5119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5119");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        int int14 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(charArray11, 'a', (int) 'a');
        char[] charArray16 = org.apache.commons.lang3.ArrayUtils.add(charArray11, '#');
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ', '#' });
    }

    @Test
    public void test5120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5120");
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
        double[] doubleArray30 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray24, (double) 95);
        double[] doubleArray31 = org.apache.commons.lang3.ArrayUtils.clone(doubleArray30);
        double[] doubleArray33 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray30, (double) 490);
        int int36 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray33, (double) (byte) 94, (double) 297);
        double[] doubleArray38 = org.apache.commons.lang3.ArrayUtils.add(doubleArray33, 103.0d);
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
        org.junit.Assert.assertArrayEquals(doubleArray24, new java.lang.Double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) });
        org.junit.Assert.assertNotNull(doubleArray30);
        org.junit.Assert.assertArrayEquals(doubleArray30, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray31);
        org.junit.Assert.assertArrayEquals(doubleArray31, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray33);
        org.junit.Assert.assertArrayEquals(doubleArray33, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertArrayEquals(doubleArray38, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 103.0d }, 1.0E-15);
    }

    @Test
    public void test5121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5121");
        char[] charArray4 = new char[] { '#', '4', ' ' };
        char[] charArray10 = new char[] { '4', 'a', '4', ' ', '#' };
        char[] charArray11 = org.apache.commons.lang3.ArrayUtils.insert(0, charArray4, charArray10);
        char[] charArray13 = org.apache.commons.lang3.ArrayUtils.removeElement(charArray11, 'a');
        char[] charArray15 = org.apache.commons.lang3.ArrayUtils.addFirst(charArray13, '4');
        org.apache.commons.lang3.ArrayUtils.shuffle(charArray13);
        char[] charArray17 = org.apache.commons.lang3.ArrayUtils.clone(charArray13);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '4', 'a', '4', ' ', '#' });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '4', 'a', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray13);
// flaky "9) test5121(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray13, new char[] { '#', '4', ' ', ' ', '4', '#', '4' });
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { '4', '4', '4', ' ', '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray17);
// flaky "12) test5121(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(charArray17, new char[] { '#', '4', ' ', ' ', '4', '#', '4' });
    }

    @Test
    public void test5122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5122");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray5, (-1.0f));
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray10);
        java.lang.Float[] floatArray12 = org.apache.commons.lang3.ArrayUtils.toObject(floatArray11);
        float[] floatArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray12, (float) 10);
        java.lang.String[] strArray16 = org.apache.commons.lang3.ArrayUtils.toStringArray((java.lang.Object[]) floatArray12, "0");
        java.lang.Object[] objArray17 = org.apache.commons.lang3.ArrayUtils.nullToEmpty((java.lang.Object[]) strArray16);
        java.lang.String[] strArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(strArray16);
        short[] shortArray25 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray25, (int) '#', 1);
        short[] shortArray31 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray25, (int) 'a', (int) (byte) 100);
        java.lang.Short[] shortArray32 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray31);
        short[] shortArray33 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray32);
        java.util.Random random34 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) shortArray32, random34);
        short[] shortArray37 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray32, (short) (byte) 10);
        short[] shortArray38 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray32);
        short[] shortArray39 = org.apache.commons.lang3.ArrayUtils.toPrimitive(shortArray32);
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) shortArray32, (-2147483643), 2147483639, 6);
        boolean boolean44 = org.apache.commons.lang3.ArrayUtils.isSameLength((java.lang.Object[]) strArray16, (java.lang.Object[]) shortArray32);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray12);
        org.junit.Assert.assertArrayEquals(floatArray12, new java.lang.Float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f });
        org.junit.Assert.assertNotNull(floatArray14);
        org.junit.Assert.assertArrayEquals(floatArray14, new float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] { "-1.0", "3.0", "0.0", "10.0", "100.0", "0.0" });
        org.junit.Assert.assertNotNull(objArray17);
        org.junit.Assert.assertArrayEquals(objArray17, new java.lang.String[] { "-1.0", "3.0", "0.0", "10.0", "100.0", "0.0" });
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "-1.0", "3.0", "0.0", "10.0", "100.0", "0.0" });
        org.junit.Assert.assertNotNull(shortArray25);
        org.junit.Assert.assertArrayEquals(shortArray25, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertArrayEquals(shortArray31, new short[] {});
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new java.lang.Short[] {});
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] {});
        org.junit.Assert.assertNotNull(shortArray37);
        org.junit.Assert.assertArrayEquals(shortArray37, new short[] {});
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertArrayEquals(shortArray38, new short[] {});
        org.junit.Assert.assertNotNull(shortArray39);
        org.junit.Assert.assertArrayEquals(shortArray39, new short[] {});
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test5123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5123");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray12, (double) (byte) 6);
        double[] doubleArray16 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray12, 0.0d);
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray12, (double) 103);
        org.apache.commons.lang3.ArrayUtils.shift((java.lang.Object[]) doubleArray12, 99);
        org.junit.Assert.assertNotNull(doubleArray6);
        org.junit.Assert.assertArrayEquals(doubleArray6, new java.lang.Double[] { (-1.0d), 10.0d, 10.0d, 100.0d, 0.0d, 100.0d });
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray12);
        org.junit.Assert.assertArrayEquals(doubleArray12, new java.lang.Double[] { (-1.0d), 10.0d, 10.0d, 100.0d, 0.0d, 100.0d });
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray16);
        org.junit.Assert.assertArrayEquals(doubleArray16, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray18);
        org.junit.Assert.assertArrayEquals(doubleArray18, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
    }

    @Test
    public void test5124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5124");
        short[] shortArray6 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray12 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray18 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray24 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray30 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[][] shortArray31 = new short[][] { shortArray6, shortArray12, shortArray18, shortArray24, shortArray30 };
        short[] shortArray32 = org.apache.commons.lang3.ArrayUtils.concat(shortArray31);
        short[] shortArray33 = org.apache.commons.lang3.ArrayUtils.concat(shortArray31);
        short[] shortArray35 = new short[] { (short) 10 };
        int int37 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(shortArray35, (short) (byte) -1);
        short[] shortArray38 = org.apache.commons.lang3.ArrayUtils.insert(9, shortArray33, shortArray35);
        int int41 = org.apache.commons.lang3.ArrayUtils.indexOf(shortArray38, (short) (byte) 100, 11);
        java.lang.Short[] shortArray42 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray38);
        short[] shortArray45 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray38, 0, (int) (short) 3);
        short[] shortArray48 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray45, 91, (int) (byte) 5);
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray18);
        org.junit.Assert.assertArrayEquals(shortArray18, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray24);
        org.junit.Assert.assertArrayEquals(shortArray24, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray30);
        org.junit.Assert.assertArrayEquals(shortArray30, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray31);
        org.junit.Assert.assertNotNull(shortArray32);
        org.junit.Assert.assertArrayEquals(shortArray32, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray33);
        org.junit.Assert.assertArrayEquals(shortArray33, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] { (short) 10 });
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + (-1) + "'", int37 == (-1));
        org.junit.Assert.assertNotNull(shortArray38);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 14 + "'", int41 == 14);
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertNotNull(shortArray45);
        org.junit.Assert.assertArrayEquals(shortArray45, new short[] { (short) 1, (short) 1, (short) 0 });
        org.junit.Assert.assertNotNull(shortArray48);
        org.junit.Assert.assertArrayEquals(shortArray48, new short[] {});
    }

    @Test
    public void test5125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5125");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray6);
        short[] shortArray18 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray6, (short) 0);
        java.util.BitSet bitSet21 = org.apache.commons.lang3.ArrayUtils.indexesOf(shortArray18, (short) (byte) 6, (int) ' ');
        short[] shortArray22 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray18);
        short[] shortArray29 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray29, (int) '#', 1);
        short[] shortArray35 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray29, (int) 'a', (int) (byte) 100);
        short[] shortArray37 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray29, (short) (byte) 100);
        int int39 = org.apache.commons.lang3.ArrayUtils.indexOf(shortArray37, (short) 1);
        short[] shortArray40 = org.apache.commons.lang3.ArrayUtils.removeElements(shortArray18, shortArray37);
        short[] shortArray42 = org.apache.commons.lang3.ArrayUtils.remove(shortArray18, (int) (byte) 3);
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray18, (int) (byte) -1, 0);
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
        org.junit.Assert.assertNotNull(bitSet21);
        org.junit.Assert.assertEquals(bitSet21.toString(), "{}");
        org.junit.Assert.assertNotNull(shortArray22);
        org.junit.Assert.assertArrayEquals(shortArray22, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray29);
        org.junit.Assert.assertArrayEquals(shortArray29, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray35);
        org.junit.Assert.assertArrayEquals(shortArray35, new short[] {});
        org.junit.Assert.assertNotNull(shortArray37);
        org.junit.Assert.assertArrayEquals(shortArray37, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 1 });
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 2 + "'", int39 == 2);
        org.junit.Assert.assertNotNull(shortArray40);
        org.junit.Assert.assertArrayEquals(shortArray40, new short[] { (short) 100 });
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertArrayEquals(shortArray42, new short[] { (short) -1, (short) 10, (short) 1, (short) 100, (short) 1 });
    }

    @Test
    public void test5126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5126");
        java.lang.Long[] longArray2 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray5 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray8 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray11 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray14 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[] longArray17 = new java.lang.Long[] { (-1L), 1L };
        java.lang.Long[][] longArray18 = new java.lang.Long[][] { longArray2, longArray5, longArray8, longArray11, longArray14, longArray17 };
        java.lang.Long[] longArray20 = org.apache.commons.lang3.ArrayUtils.get(longArray18, (int) (short) 1);
        long[] longArray22 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray20, (long) (byte) 0);
        java.lang.Long[] longArray23 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray20);
        long[] longArray25 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray20, (long) (-5));
        java.lang.Long[] longArray26 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray20);
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray5);
        org.junit.Assert.assertArrayEquals(longArray5, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray14);
        org.junit.Assert.assertArrayEquals(longArray14, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray18);
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray22);
        org.junit.Assert.assertArrayEquals(longArray22, new long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray23);
        org.junit.Assert.assertArrayEquals(longArray23, new java.lang.Long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray25);
        org.junit.Assert.assertArrayEquals(longArray25, new long[] { (-1L), 1L });
        org.junit.Assert.assertNotNull(longArray26);
        org.junit.Assert.assertArrayEquals(longArray26, new java.lang.Long[] { (-1L), 1L });
    }

    @Test
    public void test5127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5127");
        short[] shortArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_SHORT_ARRAY;
        java.util.Random random1 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(shortArray0, random1);
        short[] shortArray3 = org.apache.commons.lang3.ArrayUtils.clone(shortArray0);
        short[] shortArray5 = org.apache.commons.lang3.ArrayUtils.add(shortArray0, (short) (byte) 1);
        short[] shortArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(shortArray0, (short) (byte) -5);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(shortArray0);
        short[] shortArray10 = org.apache.commons.lang3.ArrayUtils.removeElement(shortArray0, (short) (byte) -1);
        org.junit.Assert.assertNotNull(shortArray0);
        org.junit.Assert.assertArrayEquals(shortArray0, new short[] {});
        org.junit.Assert.assertNotNull(shortArray3);
        org.junit.Assert.assertArrayEquals(shortArray3, new short[] {});
        org.junit.Assert.assertNotNull(shortArray5);
        org.junit.Assert.assertArrayEquals(shortArray5, new short[] { (short) 1 });
        org.junit.Assert.assertNotNull(shortArray7);
        org.junit.Assert.assertArrayEquals(shortArray7, new short[] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
    }

    @Test
    public void test5128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5128");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int26 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) (short) 1, (int) '4');
        int int29 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) 0, (double) 1.0f);
        double[] doubleArray35 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray37 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray35, (double) 10L);
        double[] doubleArray38 = new double[] {};
        boolean boolean40 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray38, 0.0d);
        double[] doubleArray41 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray35, doubleArray38);
        int int45 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray38, (double) '4', 100, (double) 2);
        boolean boolean47 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray38, (double) 1);
        double[] doubleArray48 = org.apache.commons.lang3.ArrayUtils.removeElements(doubleArray16, doubleArray38);
        boolean boolean49 = org.apache.commons.lang3.ArrayUtils.isSorted(doubleArray38);
        double[] doubleArray51 = org.apache.commons.lang3.ArrayUtils.addFirst(doubleArray38, (double) (-3));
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
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 3 + "'", int29 == 3);
        org.junit.Assert.assertNotNull(doubleArray35);
        org.junit.Assert.assertArrayEquals(doubleArray35, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertArrayEquals(doubleArray37, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray38);
        org.junit.Assert.assertArrayEquals(doubleArray38, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(doubleArray41);
        org.junit.Assert.assertArrayEquals(doubleArray41, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + (-1) + "'", int45 == (-1));
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(doubleArray48);
        org.junit.Assert.assertArrayEquals(doubleArray48, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertNotNull(doubleArray51);
        org.junit.Assert.assertArrayEquals(doubleArray51, new double[] { (-3.0d) }, 1.0E-15);
    }

    @Test
    public void test5129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5129");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        org.apache.commons.lang3.ArrayUtils.swap(longArray3, 5, 5);
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3);
        int int14 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray3, (long) (byte) -5);
        long[] longArray16 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray3, (long) 92);
        long[] longArray18 = new long[] { (byte) 10 };
        long[] longArray20 = new long[] { (byte) 10 };
        long[] longArray22 = new long[] { (byte) 10 };
        long[] longArray24 = new long[] { (byte) 10 };
        long[] longArray26 = new long[] { (byte) 10 };
        long[][] longArray27 = new long[][] { longArray18, longArray20, longArray22, longArray24, longArray26 };
        long[] longArray32 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray32, (int) (byte) 100);
        long[] longArray36 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray32, (long) (byte) 1);
        long[] longArray40 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray40, (int) (byte) 100);
        long[] longArray43 = org.apache.commons.lang3.ArrayUtils.addAll(longArray36, longArray40);
        int int45 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray43, (long) 1);
        long[] longArray49 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray49, (int) (byte) 100);
        long[] longArray53 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray49, (long) (byte) 1);
        long[] longArray57 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray57, (int) (byte) 100);
        long[] longArray60 = org.apache.commons.lang3.ArrayUtils.addAll(longArray53, longArray57);
        org.apache.commons.lang3.ArrayUtils.shift(longArray60, 10);
        long[] longArray63 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray43, longArray60);
        long[][] longArray64 = org.apache.commons.lang3.ArrayUtils.add(longArray27, (int) (short) 1, longArray63);
        long[] longArray65 = org.apache.commons.lang3.ArrayUtils.concat(longArray27);
        boolean boolean66 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray65);
        long[] longArray68 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray65, (long) 9);
        long[] longArray69 = org.apache.commons.lang3.ArrayUtils.addAll(longArray16, longArray68);
        long[] longArray71 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray68, (long) 203);
        java.util.Random random72 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray71, random72);
        org.junit.Assert.assertNotNull(longArray3);
// flaky "13) test5129(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray3, new long[] { 10L, 10L, 1L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(longArray16);
// flaky "4) test5129(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray16, new long[] { 92L, 10L, 10L, 1L });
        org.junit.Assert.assertNotNull(longArray18);
        org.junit.Assert.assertArrayEquals(longArray18, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray22);
        org.junit.Assert.assertArrayEquals(longArray22, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray26);
        org.junit.Assert.assertArrayEquals(longArray26, new long[] { 10L });
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertNotNull(longArray32);
        org.junit.Assert.assertArrayEquals(longArray32, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray36);
        org.junit.Assert.assertArrayEquals(longArray36, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray40);
        org.junit.Assert.assertArrayEquals(longArray40, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray43);
        org.junit.Assert.assertArrayEquals(longArray43, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 2 + "'", int45 == 2);
        org.junit.Assert.assertNotNull(longArray49);
        org.junit.Assert.assertArrayEquals(longArray49, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray53);
        org.junit.Assert.assertArrayEquals(longArray53, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray57);
        org.junit.Assert.assertArrayEquals(longArray57, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray60);
        org.junit.Assert.assertArrayEquals(longArray60, new long[] { 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray63);
        org.junit.Assert.assertArrayEquals(longArray63, new long[] {});
        org.junit.Assert.assertNotNull(longArray64);
        org.junit.Assert.assertNotNull(longArray65);
        org.junit.Assert.assertArrayEquals(longArray65, new long[] { 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(longArray68);
        org.junit.Assert.assertArrayEquals(longArray68, new long[] { 9L, 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray69);
// flaky "6) test5129(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray69, new long[] { 92L, 10L, 10L, 1L, 9L, 10L, 10L, 10L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray71);
        org.junit.Assert.assertArrayEquals(longArray71, new long[] { 9L, 10L, 10L, 10L, 10L, 10L });
    }

    @Test
    public void test5130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5130");
        boolean[] booleanArray3 = new boolean[] { true, true, true };
        boolean[] booleanArray5 = org.apache.commons.lang3.ArrayUtils.add(booleanArray3, false);
        java.util.Random random6 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray5, random6);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(booleanArray5);
        java.lang.Boolean[] booleanArray9 = org.apache.commons.lang3.ArrayUtils.toObject(booleanArray5);
        java.lang.Boolean[] booleanArray10 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray9);
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray10);
        boolean[] booleanArray12 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray11);
        org.apache.commons.lang3.ArrayUtils.shuffle(booleanArray12);
        org.junit.Assert.assertNotNull(booleanArray3);
        assertBooleanArrayEquals(booleanArray3, new boolean[] { true, true, true });
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(booleanArray9);
        org.junit.Assert.assertArrayEquals(booleanArray9, new java.lang.Boolean[] { true, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertArrayEquals(booleanArray10, new java.lang.Boolean[] { true, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray12);
// flaky "10) test5130(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         assertBooleanArrayEquals(booleanArray12, new boolean[] { true, false, true, true });
    }

    @Test
    public void test5131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5131");
        java.lang.Float[] floatArray0 = new java.lang.Float[] {};
        java.lang.Float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        float[] floatArray3 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray0, (float) (byte) -1);
        java.lang.Float[] floatArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        java.util.Map<java.lang.Object, java.lang.Object> objMap5 = org.apache.commons.lang3.ArrayUtils.toMap((java.lang.Object[]) floatArray4);
        java.util.Map[] mapArray7 = new java.util.Map[1];
        @SuppressWarnings("unchecked")
        java.util.Map<java.lang.Object, java.lang.Object>[] objMapArray8 = (java.util.Map<java.lang.Object, java.lang.Object>[]) mapArray7;
        objMapArray8[0] = objMap5;
        java.lang.String[][] strArray12 = new java.lang.String[][] {};
        java.lang.String[] strArray18 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[] strArray24 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[][] strArray25 = new java.lang.String[][] { strArray18, strArray24 };
        java.lang.String[] strArray27 = new java.lang.String[] { "" };
        java.lang.String[] strArray28 = new java.lang.String[] {};
        java.lang.String[] strArray29 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray27, strArray28);
        java.lang.String[] strArray30 = null;
        java.lang.String[] strArray31 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray28, strArray30);
        java.lang.CharSequence[] charSequenceArray33 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray34 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray28, charSequenceArray33);
        java.lang.String[][] strArray35 = org.apache.commons.lang3.ArrayUtils.add(strArray25, strArray28);
        java.lang.String[][] strArray36 = org.apache.commons.lang3.ArrayUtils.addAll(strArray12, strArray35);
        org.apache.commons.lang3.ArrayUtils.shift((java.lang.Object[]) strArray12, 95, 2147483640, 95);
        java.util.Map<java.lang.Object, java.lang.Object> objMap41 = org.apache.commons.lang3.ArrayUtils.toMap((java.lang.Object[]) strArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.util.Map<java.lang.Object, java.lang.Object>[] objMapArray42 = org.apache.commons.lang3.ArrayUtils.add(objMapArray8, 197, objMap41);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 197, Length: 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray4);
        org.junit.Assert.assertArrayEquals(floatArray4, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(objMap5);
        org.junit.Assert.assertNotNull(mapArray7);
        org.junit.Assert.assertNotNull(objMapArray8);
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[][] {});
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertArrayEquals(strArray24, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray25);
        org.junit.Assert.assertNotNull(strArray27);
        org.junit.Assert.assertArrayEquals(strArray27, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray28);
        org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray29);
        org.junit.Assert.assertArrayEquals(strArray29, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray31);
        org.junit.Assert.assertArrayEquals(strArray31, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray33);
        org.junit.Assert.assertNotNull(charSequenceArray34);
        org.junit.Assert.assertArrayEquals(charSequenceArray34, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray35);
        org.junit.Assert.assertNotNull(strArray36);
        org.junit.Assert.assertNotNull(objMap41);
    }

    @Test
    public void test5132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5132");
        byte[][][] byteArray0 = new byte[][][] {};
        byte[] byteArray6 = new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 };
        byte[] byteArray12 = new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 };
        byte[] byteArray18 = new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 };
        byte[] byteArray24 = new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 };
        byte[][] byteArray25 = new byte[][] { byteArray6, byteArray12, byteArray18, byteArray24 };
        byte[][][] byteArray26 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray0, byteArray25);
        java.lang.reflect.Method[] methodArray27 = org.apache.commons.lang3.ArrayUtils.EMPTY_METHOD_ARRAY;
        java.lang.Boolean[] booleanArray32 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray33 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray32);
        boolean[] booleanArray34 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray32);
        boolean[] booleanArray35 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray32);
        byte[] byteArray37 = new byte[] { (byte) 0 };
        byte[] byteArray39 = new byte[] { (byte) 0 };
        byte[] byteArray41 = new byte[] { (byte) 0 };
        byte[] byteArray43 = new byte[] { (byte) 0 };
        byte[][] byteArray44 = new byte[][] { byteArray37, byteArray39, byteArray41, byteArray43 };
        byte[][] byteArray46 = org.apache.commons.lang3.ArrayUtils.remove(byteArray44, 1);
        int int48 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) booleanArray32, (java.lang.Object) byteArray46, 0);
        byte[] byteArray49 = org.apache.commons.lang3.ArrayUtils.concat(byteArray46);
        boolean boolean50 = org.apache.commons.lang3.ArrayUtils.isEquals((java.lang.Object) methodArray27, (java.lang.Object) byteArray46);
        byte[][] byteArray51 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray25, byteArray46);
        byte[] byteArray53 = org.apache.commons.lang3.ArrayUtils.get(byteArray46, 5);
        byte[] byteArray54 = org.apache.commons.lang3.ArrayUtils.concat(byteArray46);
        boolean boolean55 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray54);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[][][] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 6, (byte) 6, (byte) 10, (byte) 10, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[][][] {});
        org.junit.Assert.assertNotNull(methodArray27);
        org.junit.Assert.assertArrayEquals(methodArray27, new java.lang.reflect.Method[] {});
        org.junit.Assert.assertNotNull(booleanArray32);
        org.junit.Assert.assertArrayEquals(booleanArray32, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray33);
        assertBooleanArrayEquals(booleanArray33, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray34);
        assertBooleanArrayEquals(booleanArray34, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray35);
        assertBooleanArrayEquals(booleanArray35, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + (-1) + "'", int48 == (-1));
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertNull(byteArray53);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
    }

    @Test
    public void test5133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5133");
        java.lang.Double[] doubleArray7 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray14 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray21 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[] doubleArray28 = new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d };
        java.lang.Double[][] doubleArray29 = new java.lang.Double[][] { doubleArray7, doubleArray14, doubleArray21, doubleArray28 };
        java.lang.Double[] doubleArray37 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray39 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray37, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray37, 4, (int) (short) 0);
        java.lang.Double[] doubleArray43 = org.apache.commons.lang3.ArrayUtils.get(doubleArray29, (int) '#', doubleArray37);
        double[] doubleArray44 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray43);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray44, 10, 4, (int) '#');
        double[] doubleArray55 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray55, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray65 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray67 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray65, (double) 10L);
        double[] doubleArray68 = new double[] {};
        boolean boolean70 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray68, 0.0d);
        double[] doubleArray71 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray65, doubleArray68);
        double[] doubleArray72 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray55, doubleArray65);
        java.util.BitSet bitSet75 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray72, (double) 0L, 0.0d);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray72, (-1));
        double[] doubleArray79 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray72, 1.0d);
        org.apache.commons.lang3.ArrayUtils.shuffle(doubleArray72);
        // The following exception was thrown during execution in test generation
        try {
            double[] doubleArray81 = org.apache.commons.lang3.ArrayUtils.insert(112, doubleArray44, doubleArray72);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 112, Length: 6");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray14);
        org.junit.Assert.assertArrayEquals(doubleArray14, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray21);
        org.junit.Assert.assertArrayEquals(doubleArray21, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new java.lang.Double[] { (-1.0d), 0.0d, 1.0d, 100.0d, 10.0d, 0.0d });
        org.junit.Assert.assertNotNull(doubleArray29);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertArrayEquals(doubleArray37, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray39);
        org.junit.Assert.assertArrayEquals(doubleArray39, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray43);
        org.junit.Assert.assertArrayEquals(doubleArray43, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray44);
        org.junit.Assert.assertArrayEquals(doubleArray44, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray55);
        org.junit.Assert.assertArrayEquals(doubleArray55, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray65);
        org.junit.Assert.assertArrayEquals(doubleArray65, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray67);
        org.junit.Assert.assertArrayEquals(doubleArray67, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray68);
        org.junit.Assert.assertArrayEquals(doubleArray68, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(doubleArray71);
        org.junit.Assert.assertArrayEquals(doubleArray71, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray72);
// flaky "11) test5133(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(doubleArray72, new double[] { (-1.0d), 100.0d, 97.0d, 1.0d, 1.0d, 10.0d, (-1.0d), 10.0d, 100.0d, 0.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet75);
        org.junit.Assert.assertEquals(bitSet75.toString(), "{2}");
        org.junit.Assert.assertNotNull(doubleArray79);
        org.junit.Assert.assertArrayEquals(doubleArray79, new double[] { 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), (-1.0d), 100.0d }, 1.0E-15);
    }

    @Test
    public void test5134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5134");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, 10, (int) (short) 0);
        float[] floatArray5 = org.apache.commons.lang3.ArrayUtils.add(floatArray0, (float) 102);
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray5);
        float[] floatArray8 = org.apache.commons.lang3.ArrayUtils.add(floatArray5, (float) 189);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 102.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray8);
        org.junit.Assert.assertArrayEquals(floatArray8, new float[] { 102.0f, 189.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5135");
        long[] longArray0 = null;
        long[] longArray2 = org.apache.commons.lang3.ArrayUtils.add(longArray0, (long) (-2147483646));
        boolean boolean4 = org.apache.commons.lang3.ArrayUtils.contains(longArray0, (long) '4');
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new long[] { (-2147483646L) });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test5136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5136");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.getAndIncrement();
        java.lang.String str3 = mutableInt1.toString();
        org.apache.commons.lang3.mutable.MutableInt mutableInt5 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt7 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int8 = mutableInt7.getAndIncrement();
        org.apache.commons.lang3.mutable.MutableInt mutableInt10 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int11 = mutableInt10.intValue();
        mutableInt10.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number14 = mutableInt10.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt16 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int17 = mutableInt16.intValue();
        mutableInt16.setValue((java.lang.Number) (byte) -1);
        java.lang.Number number20 = mutableInt16.get();
        org.apache.commons.lang3.mutable.MutableInt mutableInt22 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int23 = mutableInt22.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt25 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt27 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int28 = mutableInt27.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt30 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int31 = mutableInt30.intValue();
        org.apache.commons.lang3.mutable.MutableInt mutableInt33 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.MutableInt mutableInt35 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        org.apache.commons.lang3.mutable.Mutable[] mutableArray37 = new org.apache.commons.lang3.mutable.Mutable[5];
        @SuppressWarnings("unchecked")
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray38 = (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[]) mutableArray37;
        numberMutableArray38[0] = mutableInt25;
        numberMutableArray38[1] = mutableInt27;
        numberMutableArray38[2] = mutableInt30;
        numberMutableArray38[3] = mutableInt33;
        numberMutableArray38[4] = mutableInt35;
        org.apache.commons.lang3.mutable.MutableInt mutableInt50 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int51 = mutableInt50.intValue();
        org.apache.commons.lang3.mutable.Mutable<java.lang.Number>[] numberMutableArray52 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(numberMutableArray38, (org.apache.commons.lang3.mutable.Mutable<java.lang.Number>) mutableInt50);
        int int53 = mutableInt22.compareTo(mutableInt50);
        double double54 = mutableInt22.doubleValue();
        java.lang.Integer int55 = mutableInt22.getValue();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray56 = new org.apache.commons.lang3.mutable.MutableInt[] { mutableInt7, mutableInt10, mutableInt16, mutableInt22 };
        org.apache.commons.lang3.mutable.MutableInt mutableInt58 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt58.decrement();
        org.apache.commons.lang3.mutable.MutableInt[] mutableIntArray60 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(mutableIntArray56, mutableInt58);
        int int61 = mutableInt5.addAndGet((java.lang.Number) mutableInt58);
        int int62 = mutableInt5.decrementAndGet();
        org.apache.commons.lang3.mutable.MutableInt mutableInt64 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        mutableInt64.decrement();
        java.lang.Integer int66 = mutableInt64.getValue();
        int int67 = mutableInt5.compareTo(mutableInt64);
        int int68 = mutableInt64.getAndDecrement();
        mutableInt64.increment();
        mutableInt1.add((java.lang.Number) mutableInt64);
        byte[] byteArray72 = new byte[] { (byte) -1 };
        byte[] byteArray74 = org.apache.commons.lang3.ArrayUtils.add(byteArray72, (byte) 0);
        byte[] byteArray76 = new byte[] { (byte) -1 };
        byte[] byteArray78 = org.apache.commons.lang3.ArrayUtils.add(byteArray76, (byte) 0);
        int int81 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray76, (byte) 10, (int) (byte) 10);
        boolean boolean82 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray74, byteArray76);
        boolean boolean83 = mutableInt64.equals((java.lang.Object) byteArray74);
        java.lang.String str84 = mutableInt64.toString();
        java.lang.Number number85 = mutableInt64.get();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "2" + "'", str3, "2");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertEquals("'" + number14 + "' != '" + (-1) + "'", number14, (-1));
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertEquals("'" + number20 + "' != '" + (-1) + "'", number20, (-1));
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 1 + "'", int23 == 1);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 1 + "'", int31 == 1);
        org.junit.Assert.assertNotNull(mutableArray37);
        org.junit.Assert.assertNotNull(numberMutableArray38);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 1 + "'", int51 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray52);
        org.junit.Assert.assertArrayEquals(numberMutableArray52, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertTrue("'" + double54 + "' != '" + 1.0d + "'", double54 == 1.0d);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 1 + "'", int55 == 1);
        org.junit.Assert.assertNotNull(mutableIntArray56);
        org.junit.Assert.assertNotNull(mutableIntArray60);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 1 + "'", int61 == 1);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int81 + "' != '" + (-1) + "'", int81 == (-1));
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "0" + "'", str84, "0");
        org.junit.Assert.assertEquals("'" + number85 + "' != '" + 0 + "'", number85, 0);
    }

    @Test
    public void test5137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5137");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        int int26 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) (short) 1, (int) '4');
        int int29 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray16, (double) 0, (double) 1.0f);
        double[] doubleArray31 = org.apache.commons.lang3.ArrayUtils.add(doubleArray16, (double) 2147483636);
        double[] doubleArray33 = org.apache.commons.lang3.ArrayUtils.remove(doubleArray31, 1);
        double[] doubleArray36 = org.apache.commons.lang3.ArrayUtils.add(doubleArray31, 0, (double) 2147483640L);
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
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 3 + "'", int29 == 3);
        org.junit.Assert.assertNotNull(doubleArray31);
        org.junit.Assert.assertArrayEquals(doubleArray31, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 2.147483636E9d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray33);
        org.junit.Assert.assertArrayEquals(doubleArray33, new double[] { 97.0d, 1.0d, (-1.0d), 100.0d, 2.147483636E9d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new double[] { 2.14748364E9d, 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d, 2.147483636E9d }, 1.0E-15);
    }

    @Test
    public void test5138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5138");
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
        org.apache.commons.lang3.ArrayUtils.shift(byteArray5, 9, (int) '4', 5);
        java.lang.Byte[] byteArray45 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray5);
        byte[] byteArray47 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray5, (byte) 1);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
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
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 1, (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
    }

    @Test
    public void test5139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5139");
        int[] intArray6 = new int[] { (byte) 100, (byte) 0, (short) 100, 2147483639, (short) 1, (byte) 1 };
        int[][] intArray7 = new int[][] { intArray6 };
        int[] intArray9 = new int[] { (short) 10 };
        java.util.Random random10 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray9, random10);
        int[][] intArray12 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray7, intArray9);
        int[] intArray19 = new int[] { (byte) 100, (byte) 0, (short) 100, 2147483639, (short) 1, (byte) 1 };
        int[][] intArray20 = new int[][] { intArray19 };
        int[] intArray22 = new int[] { (short) 10 };
        java.util.Random random23 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(intArray22, random23);
        int[][] intArray25 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(intArray20, intArray22);
        int[][] intArray26 = org.apache.commons.lang3.ArrayUtils.nullTo(intArray12, intArray25);
        java.lang.String[] strArray28 = org.apache.commons.lang3.ArrayUtils.toStringArray((java.lang.Object[]) intArray12, "5");
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new int[] { 100, 0, 100, 2147483639, 1, 1 });
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new int[] { 100, 0, 100, 2147483639, 1, 1 });
        org.junit.Assert.assertNotNull(intArray20);
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new int[] { 10 });
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertNotNull(strArray28);
// flaky "12) test5139(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(strArray28, new java.lang.String[] { "[I@31a46b6f" });
    }

    @Test
    public void test5140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5140");
        java.lang.Integer[] intArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
        int[] intArray2 = org.apache.commons.lang3.ArrayUtils.toPrimitive(intArray0, (int) (byte) 10);
        boolean boolean3 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(intArray2);
        org.junit.Assert.assertNotNull(intArray0);
        org.junit.Assert.assertArrayEquals(intArray0, new java.lang.Integer[] {});
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new int[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test5141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5141");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        java.lang.Long[] longArray6 = org.apache.commons.lang3.ArrayUtils.toObject(longArray3);
        boolean boolean7 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray3);
        long[] longArray9 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray3, 1L);
        java.util.BitSet bitSet11 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray3, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray3, (int) ' ', 4, 2);
        long[] longArray17 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray3, (long) 200);
        long[] longArray18 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray3);
        long[] longArray19 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray3);
        org.apache.commons.lang3.ArrayUtils.shuffle(longArray3);
        long[] longArray24 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray24, (int) (byte) 100);
        java.lang.Long[] longArray27 = org.apache.commons.lang3.ArrayUtils.toObject(longArray24);
        boolean boolean28 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray24);
        long[] longArray30 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(longArray24, 1L);
        java.util.BitSet bitSet32 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray24, 10L);
        org.apache.commons.lang3.ArrayUtils.swap(longArray24, (int) ' ', 4, 2);
        long[] longArray40 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray40, (int) (byte) 100);
        long[] longArray44 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray40, (long) (byte) 1);
        java.util.BitSet bitSet46 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray40, (long) 4);
        long[] longArray47 = org.apache.commons.lang3.ArrayUtils.addAll(longArray24, longArray40);
        org.apache.commons.lang3.ArrayUtils.swap(longArray47, 100, 0);
        long[] longArray53 = org.apache.commons.lang3.ArrayUtils.subarray(longArray47, 101, 2147483640);
        long[] longArray54 = org.apache.commons.lang3.ArrayUtils.clone(longArray47);
        long[] longArray58 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray58, (int) (byte) 100);
        java.lang.Long[] longArray61 = org.apache.commons.lang3.ArrayUtils.toObject(longArray58);
        long[] longArray63 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray58, (long) (byte) 1);
        long[] longArray64 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray54, longArray63);
        long[] longArray65 = org.apache.commons.lang3.ArrayUtils.addAll(longArray3, longArray54);
        int int67 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray3, (long) (-2));
        org.junit.Assert.assertNotNull(longArray3);
// flaky "13) test5141(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray3, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet11);
        org.junit.Assert.assertEquals(bitSet11.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray18);
// flaky "5) test5141(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray18, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertNotNull(longArray19);
// flaky "2) test5141(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray19, new long[] { 10L, 1L, 10L });
        org.junit.Assert.assertNotNull(longArray24);
        org.junit.Assert.assertArrayEquals(longArray24, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(longArray30);
        org.junit.Assert.assertArrayEquals(longArray30, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet32);
        org.junit.Assert.assertEquals(bitSet32.toString(), "{1, 2}");
        org.junit.Assert.assertNotNull(longArray40);
        org.junit.Assert.assertArrayEquals(longArray40, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray44);
        org.junit.Assert.assertArrayEquals(longArray44, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet46);
        org.junit.Assert.assertEquals(bitSet46.toString(), "{}");
        org.junit.Assert.assertNotNull(longArray47);
        org.junit.Assert.assertArrayEquals(longArray47, new long[] { 1L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray53);
        org.junit.Assert.assertArrayEquals(longArray53, new long[] {});
        org.junit.Assert.assertNotNull(longArray54);
        org.junit.Assert.assertArrayEquals(longArray54, new long[] { 1L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray58);
        org.junit.Assert.assertArrayEquals(longArray58, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray61);
        org.junit.Assert.assertArrayEquals(longArray61, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray63);
        org.junit.Assert.assertArrayEquals(longArray63, new long[] { 1L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray64);
        org.junit.Assert.assertArrayEquals(longArray64, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray65);
// flaky "4) test5141(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(longArray65, new long[] { 10L, 1L, 10L, 1L, 10L, 10L, 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + (-1) + "'", int67 == (-1));
    }

    @Test
    public void test5142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5142");
        char[] charArray4 = new char[] { '#', '#', '4', ' ' };
        char[][] charArray5 = new char[][] { charArray4 };
        char[] charArray6 = org.apache.commons.lang3.ArrayUtils.concat(charArray5);
        char[] charArray8 = org.apache.commons.lang3.ArrayUtils.add(charArray6, '#');
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(charArray8, 'a');
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isEmpty(charArray8);
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] { '#', '#', '4', ' ' });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '#', '#', '4', ' ', '#' });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test5143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5143");
        boolean[] booleanArray5 = new boolean[] { true, true, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(booleanArray5);
        int int9 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(booleanArray6, false, (int) ' ');
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(booleanArray6, true);
        int int14 = org.apache.commons.lang3.ArrayUtils.indexOf(booleanArray11, false, 197);
        boolean[] booleanArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(booleanArray11, false);
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.contains(booleanArray16, false);
        org.junit.Assert.assertNotNull(booleanArray5);
        assertBooleanArrayEquals(booleanArray5, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { true, true, true, false, true });
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 3 + "'", int9 == 3);
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { false });
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + (-1) + "'", int14 == (-1));
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test5144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5144");
        long[] longArray3 = new long[] { 100, (byte) 1, 1L };
        long[] longArray7 = new long[] { 100, (byte) 1, 1L };
        long[] longArray11 = new long[] { 100, (byte) 1, 1L };
        long[] longArray15 = new long[] { 100, (byte) 1, 1L };
        long[] longArray19 = new long[] { 100, (byte) 1, 1L };
        long[][] longArray20 = new long[][] { longArray3, longArray7, longArray11, longArray15, longArray19 };
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.concat(longArray20);
        int int24 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(longArray21, (long) '#', 4);
        org.apache.commons.lang3.ArrayUtils.reverse(longArray21);
        boolean boolean27 = org.apache.commons.lang3.ArrayUtils.contains(longArray21, (long) 8);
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
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L });
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + (-1) + "'", int24 == (-1));
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test5145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5145");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray9 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray9, 10, (int) (short) 0);
        boolean boolean13 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray5, floatArray9);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.remove(floatArray5, 3);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray5);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 0.0f, 100.0f, 10.0f, 0.0f, 3.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray9);
        org.junit.Assert.assertArrayEquals(floatArray9, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5146");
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
        float[] floatArray27 = new float[] { 1, (byte) 0 };
        boolean boolean28 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray6, floatArray27);
        float[] floatArray30 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray27, (float) (short) 1);
        java.util.Random random31 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray27, random31);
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
        org.junit.Assert.assertNotNull(floatArray27);
        org.junit.Assert.assertArrayEquals(floatArray27, new float[] { 1.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(floatArray30);
        org.junit.Assert.assertArrayEquals(floatArray30, new float[] { 0.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5147");
        float[] floatArray1 = null;
        float[] floatArray7 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet10 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray7, (float) (short) 0, (int) (short) -1);
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray11, 10, (int) (short) 0);
        boolean boolean15 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray7, floatArray11);
        float[] floatArray17 = org.apache.commons.lang3.ArrayUtils.remove(floatArray7, 3);
        org.apache.commons.lang3.ArrayUtils.swap(floatArray7, 0, (int) (short) -1, 10);
        boolean boolean22 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray1, floatArray7);
        java.lang.Float[] floatArray23 = new java.lang.Float[] {};
        java.lang.Float[] floatArray24 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray23);
        float[] floatArray25 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray24);
        float[] floatArray27 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(floatArray25, (-1.0f));
        float[] floatArray28 = org.apache.commons.lang3.ArrayUtils.removeElements(floatArray1, floatArray25);
        boolean boolean29 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(floatArray25);
        float[] floatArray30 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray30, 10, (int) (short) 0);
        boolean boolean35 = org.apache.commons.lang3.ArrayUtils.contains(floatArray30, (float) (-2));
        float[] floatArray37 = org.apache.commons.lang3.ArrayUtils.add(floatArray30, (float) 51);
        // The following exception was thrown during execution in test generation
        try {
            float[] floatArray38 = org.apache.commons.lang3.ArrayUtils.insert((int) (short) 1, floatArray25, floatArray37);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 1, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet10);
        org.junit.Assert.assertEquals(bitSet10.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(floatArray17);
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { 3.0f, 0.0f, 10.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(floatArray23);
        org.junit.Assert.assertArrayEquals(floatArray23, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray24);
        org.junit.Assert.assertArrayEquals(floatArray24, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray25);
        org.junit.Assert.assertArrayEquals(floatArray25, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray27);
        org.junit.Assert.assertArrayEquals(floatArray27, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNull(floatArray28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(floatArray30);
        org.junit.Assert.assertArrayEquals(floatArray30, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(floatArray37);
        org.junit.Assert.assertArrayEquals(floatArray37, new float[] { 51.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5148");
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
        java.lang.Character[][][] charArray43 = org.apache.commons.lang3.ArrayUtils.toArray(charArray42);
        java.lang.Class<java.lang.constant.Constable[][]> constableArrayClass44 = org.apache.commons.lang3.ArrayUtils.getComponentType((java.lang.constant.Constable[][][]) charArray43);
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
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertNotNull(constableArrayClass44);
    }

    @Test
    public void test5149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5149");
        java.lang.reflect.Method[] methodArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_METHOD_ARRAY;
        java.lang.Boolean[] booleanArray5 = new java.lang.Boolean[] { false, true, false, true };
        boolean[] booleanArray6 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        boolean[] booleanArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        boolean[] booleanArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(booleanArray5);
        byte[] byteArray10 = new byte[] { (byte) 0 };
        byte[] byteArray12 = new byte[] { (byte) 0 };
        byte[] byteArray14 = new byte[] { (byte) 0 };
        byte[] byteArray16 = new byte[] { (byte) 0 };
        byte[][] byteArray17 = new byte[][] { byteArray10, byteArray12, byteArray14, byteArray16 };
        byte[][] byteArray19 = org.apache.commons.lang3.ArrayUtils.remove(byteArray17, 1);
        int int21 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) booleanArray5, (java.lang.Object) byteArray19, 0);
        byte[] byteArray22 = org.apache.commons.lang3.ArrayUtils.concat(byteArray19);
        boolean boolean23 = org.apache.commons.lang3.ArrayUtils.isEquals((java.lang.Object) methodArray0, (java.lang.Object) byteArray19);
        int[] intArray28 = new int[] { 10, 6, 10, 0 };
        org.apache.commons.lang3.ArrayUtils.reverse(intArray28);
        int[] intArray32 = org.apache.commons.lang3.ArrayUtils.add(intArray28, 0, (-1));
        int int34 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) byteArray19, (java.lang.Object) (-1), 0);
        byte[] byteArray39 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray45 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean46 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray39, byteArray45);
        byte[] byteArray48 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray45, (byte) 10);
        byte[] byteArray53 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray59 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean60 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray53, byteArray59);
        boolean boolean61 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray45, byteArray53);
        int int63 = org.apache.commons.lang3.ArrayUtils.indexOf((java.lang.Object[]) byteArray19, (java.lang.Object) byteArray53, (int) (byte) -1);
        org.apache.commons.lang3.ArrayUtils.shuffle(byteArray53);
        boolean boolean65 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray53);
        org.junit.Assert.assertNotNull(methodArray0);
        org.junit.Assert.assertArrayEquals(methodArray0, new java.lang.reflect.Method[] {});
        org.junit.Assert.assertNotNull(booleanArray5);
        org.junit.Assert.assertArrayEquals(booleanArray5, new java.lang.Boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray6);
        assertBooleanArrayEquals(booleanArray6, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray7);
        assertBooleanArrayEquals(booleanArray7, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(booleanArray8);
        assertBooleanArrayEquals(booleanArray8, new boolean[] { false, true, false, true });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + (-1) + "'", int21 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(intArray28);
        org.junit.Assert.assertArrayEquals(intArray28, new int[] { 0, 10, 6, 10 });
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new int[] { (-1), 0, 10, 6, 10 });
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + (-1) + "'", int34 == (-1));
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray53);
// flaky "14) test5149(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + (-1) + "'", int63 == (-1));
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
    }

    @Test
    public void test5150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5150");
        double[] doubleArray6 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray6, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray16 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray16, (double) 10L);
        double[] doubleArray19 = new double[] {};
        boolean boolean21 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray19, 0.0d);
        double[] doubleArray22 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray16, doubleArray19);
        double[] doubleArray23 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray6, doubleArray16);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray16, 51, 8, 207);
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
    }

    @Test
    public void test5151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5151");
        java.lang.Byte[][] byteArray0 = new java.lang.Byte[][] {};
        java.lang.Byte[][] byteArray3 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray0, (int) (byte) 10, 2147483639);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray15 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray9, byteArray15);
        byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray15, (byte) 10);
        int int20 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray15, (byte) 10);
        byte[] byteArray22 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray15, (byte) 10);
        byte[] byteArray27 = new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 };
        boolean boolean28 = org.apache.commons.lang3.ArrayUtils.isSorted(byteArray27);
        boolean boolean29 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray22, byteArray27);
        java.lang.Byte[] byteArray30 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray27);
        byte[] byteArray31 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray30);
        java.lang.Byte[] byteArray32 = org.apache.commons.lang3.ArrayUtils.get(byteArray0, (int) (byte) 101, byteArray30);
        byte[] byteArray34 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray32, (byte) -1);
        int int36 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray34, (byte) 2);
        org.apache.commons.lang3.ArrayUtils.shuffle(byteArray34);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[][] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new java.lang.Byte[][] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + (-1) + "'", int20 == (-1));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new java.lang.Byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new java.lang.Byte[] { (byte) 100, (byte) 1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
// flaky "15) test5151(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 0, (byte) 100, (byte) 1, (byte) 100 });
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + (-1) + "'", int36 == (-1));
    }

    @Test
    public void test5152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5152");
        boolean[] booleanArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BOOLEAN_ARRAY;
        boolean[] booleanArray2 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray0, false);
        org.apache.commons.lang3.ArrayUtils.reverse(booleanArray2, 2, 10);
        org.apache.commons.lang3.ArrayUtils.shift(booleanArray2, (-5));
        java.util.BitSet bitSet9 = org.apache.commons.lang3.ArrayUtils.indexesOf(booleanArray2, true);
        boolean[] booleanArray11 = org.apache.commons.lang3.ArrayUtils.addFirst(booleanArray2, true);
        org.junit.Assert.assertNotNull(booleanArray0);
        assertBooleanArrayEquals(booleanArray0, new boolean[] {});
        org.junit.Assert.assertNotNull(booleanArray2);
        assertBooleanArrayEquals(booleanArray2, new boolean[] { false });
        org.junit.Assert.assertNotNull(bitSet9);
        org.junit.Assert.assertEquals(bitSet9.toString(), "{}");
        org.junit.Assert.assertNotNull(booleanArray11);
        assertBooleanArrayEquals(booleanArray11, new boolean[] { true, false });
    }

    @Test
    public void test5153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5153");
        long[] longArray4 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray4, (int) (byte) 100);
        java.lang.Long[] longArray7 = org.apache.commons.lang3.ArrayUtils.toObject(longArray4);
        java.lang.Long[] longArray8 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray7);
        long[] longArray10 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray7, (long) (short) 95);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray7);
        long[] longArray13 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray11, (long) ' ');
        long[] longArray17 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray17, (int) (byte) 100);
        boolean boolean20 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(longArray17);
        long[] longArray22 = org.apache.commons.lang3.ArrayUtils.addFirst(longArray17, (long) (byte) 101);
        long[] longArray23 = org.apache.commons.lang3.ArrayUtils.clone(longArray22);
        long[] longArray27 = new long[] { 100, (byte) 1, 1L };
        long[] longArray31 = new long[] { 100, (byte) 1, 1L };
        long[] longArray35 = new long[] { 100, (byte) 1, 1L };
        long[] longArray39 = new long[] { 100, (byte) 1, 1L };
        long[] longArray43 = new long[] { 100, (byte) 1, 1L };
        long[][] longArray44 = new long[][] { longArray27, longArray31, longArray35, longArray39, longArray43 };
        long[] longArray45 = org.apache.commons.lang3.ArrayUtils.concat(longArray44);
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) longArray44, (int) (byte) 10, 3);
        long[] longArray49 = org.apache.commons.lang3.ArrayUtils.concat(longArray44);
        long[] longArray51 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray49, (long) 197);
        long[] longArray52 = org.apache.commons.lang3.ArrayUtils.removeElements(longArray22, longArray49);
        // The following exception was thrown during execution in test generation
        try {
            long[] longArray53 = org.apache.commons.lang3.ArrayUtils.insert(91, longArray11, longArray22);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: 91, Length: 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray8);
        org.junit.Assert.assertArrayEquals(longArray8, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(longArray22);
        org.junit.Assert.assertArrayEquals(longArray22, new long[] { 101L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray23);
        org.junit.Assert.assertArrayEquals(longArray23, new long[] { 101L, 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray27);
        org.junit.Assert.assertArrayEquals(longArray27, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray31);
        org.junit.Assert.assertArrayEquals(longArray31, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray35);
        org.junit.Assert.assertArrayEquals(longArray35, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray39);
        org.junit.Assert.assertArrayEquals(longArray39, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray43);
        org.junit.Assert.assertArrayEquals(longArray43, new long[] { 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray44);
        org.junit.Assert.assertNotNull(longArray45);
        org.junit.Assert.assertArrayEquals(longArray45, new long[] { 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray49);
        org.junit.Assert.assertArrayEquals(longArray49, new long[] { 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray51);
        org.junit.Assert.assertArrayEquals(longArray51, new long[] { 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L, 100L, 1L, 1L });
        org.junit.Assert.assertNotNull(longArray52);
        org.junit.Assert.assertArrayEquals(longArray52, new long[] { 101L, 10L, 10L });
    }

    @Test
    public void test5154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5154");
        java.lang.Double[] doubleArray6 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray8 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray6, 4, (int) (short) 0);
        java.lang.Double[] doubleArray12 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray6);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray6, 0.0d);
        double[] doubleArray17 = org.apache.commons.lang3.ArrayUtils.subarray(doubleArray14, (int) (byte) -1, (int) (short) 10);
        double[] doubleArray19 = org.apache.commons.lang3.ArrayUtils.removeElement(doubleArray17, (double) (byte) -1);
        java.util.BitSet bitSet23 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray19, (double) (short) 198, (-55), (double) 160);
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
        org.junit.Assert.assertNotNull(doubleArray19);
        org.junit.Assert.assertArrayEquals(doubleArray19, new double[] { 100.0d, 0.0d, 100.0d, 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet23);
        org.junit.Assert.assertEquals(bitSet23.toString(), "{0, 2}");
    }

    @Test
    public void test5155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5155");
        boolean[] booleanArray4 = new boolean[] { false, true, true, false };
        boolean[] booleanArray9 = new boolean[] { false, true, true, false };
        boolean[][] booleanArray10 = new boolean[][] { booleanArray4, booleanArray9 };
        boolean[][] booleanArray13 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray10, (-3), 2147483639);
        boolean[] booleanArray14 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray13);
        boolean[][] booleanArray15 = org.apache.commons.lang3.ArrayUtils.clone(booleanArray13);
        boolean[] booleanArray16 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray13);
        org.junit.Assert.assertNotNull(booleanArray4);
        assertBooleanArrayEquals(booleanArray4, new boolean[] { false, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray9);
        assertBooleanArrayEquals(booleanArray9, new boolean[] { false, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray10);
        org.junit.Assert.assertNotNull(booleanArray13);
        org.junit.Assert.assertNotNull(booleanArray14);
        assertBooleanArrayEquals(booleanArray14, new boolean[] { false, true, true, false, false, true, true, false });
        org.junit.Assert.assertNotNull(booleanArray15);
        org.junit.Assert.assertNotNull(booleanArray16);
        assertBooleanArrayEquals(booleanArray16, new boolean[] { false, true, true, false, false, true, true, false });
    }

    @Test
    public void test5156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5156");
        double[] doubleArray5 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray5, (double) 10L);
        double[] doubleArray8 = new double[] {};
        boolean boolean10 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray8, 0.0d);
        double[] doubleArray11 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray5, doubleArray8);
        org.apache.commons.lang3.ArrayUtils.shuffle(doubleArray5);
        double[] doubleArray14 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray5, 1.0d);
        double[] doubleArray15 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray14);
        int int19 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray15, (double) (short) 0, 11, (double) 5.0f);
        java.lang.Double[] doubleArray26 = new java.lang.Double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d };
        double[] doubleArray28 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray26, (double) (-1));
        org.apache.commons.lang3.ArrayUtils.swap((java.lang.Object[]) doubleArray26, 4, (int) (short) 0);
        java.lang.Double[] doubleArray32 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(doubleArray26);
        double[] doubleArray34 = org.apache.commons.lang3.ArrayUtils.toPrimitive(doubleArray26, 0.0d);
        double[] doubleArray36 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(doubleArray34, (double) (byte) 100);
        double[] doubleArray37 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray15, doubleArray34);
        int int40 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray37, 11.0d, (int) (short) 2);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray37, (int) (byte) 100, 103, 193);
        org.junit.Assert.assertNotNull(doubleArray5);
// flaky "16) test5156(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(doubleArray5, new double[] { 100.0d, (-1.0d), 97.0d, (-1.0d), 1.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray7);
        org.junit.Assert.assertArrayEquals(doubleArray7, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray8);
        org.junit.Assert.assertArrayEquals(doubleArray8, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(doubleArray11);
        org.junit.Assert.assertArrayEquals(doubleArray11, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray14);
// flaky "14) test5156(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(doubleArray14, new double[] { 100.0d, (-1.0d), 97.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray15);
// flaky "3) test5156(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(doubleArray15, new double[] { 100.0d, (-1.0d), 97.0d, (-1.0d) }, 1.0E-15);
// flaky "7) test5156(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertTrue("'" + int19 + "' != '" + 3 + "'", int19 == 3);
        org.junit.Assert.assertNotNull(doubleArray26);
        org.junit.Assert.assertArrayEquals(doubleArray26, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray28);
        org.junit.Assert.assertArrayEquals(doubleArray28, new double[] { 10.0d, 0.0d, 100.0d, (-1.0d), 100.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray32);
        org.junit.Assert.assertArrayEquals(doubleArray32, new java.lang.Double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d });
        org.junit.Assert.assertNotNull(doubleArray34);
        org.junit.Assert.assertArrayEquals(doubleArray34, new double[] { 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray36);
        org.junit.Assert.assertArrayEquals(doubleArray36, new double[] { 0.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray37);
// flaky "6) test5156(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(doubleArray37, new double[] { 100.0d, (-1.0d), 97.0d, (-1.0d), 100.0d, 0.0d, 100.0d, (-1.0d), 10.0d, 10.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
    }

    @Test
    public void test5157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5157");
        short[] shortArray0 = new short[] {};
        short[] shortArray1 = new short[] {};
        short[] shortArray2 = new short[] {};
        short[] shortArray3 = new short[] {};
        short[] shortArray4 = new short[] {};
        short[] shortArray5 = new short[] {};
        short[][] shortArray6 = new short[][] { shortArray0, shortArray1, shortArray2, shortArray3, shortArray4, shortArray5 };
        short[] shortArray7 = org.apache.commons.lang3.ArrayUtils.concat(shortArray6);
        short[] shortArray8 = new short[] {};
        short[] shortArray9 = new short[] {};
        short[] shortArray10 = new short[] {};
        short[] shortArray11 = new short[] {};
        short[] shortArray12 = new short[] {};
        short[] shortArray13 = new short[] {};
        short[][] shortArray14 = new short[][] { shortArray8, shortArray9, shortArray10, shortArray11, shortArray12, shortArray13 };
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        short[][] shortArray16 = org.apache.commons.lang3.ArrayUtils.nullTo(shortArray6, shortArray14);
        short[] shortArray17 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        double[] doubleArray23 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray25 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray23, (double) 10L);
        double[] doubleArray26 = new double[] {};
        boolean boolean28 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray26, 0.0d);
        double[] doubleArray29 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray23, doubleArray26);
        int int31 = org.apache.commons.lang3.ArrayUtils.indexOf(doubleArray29, (double) 0.0f);
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray29, 5, (int) 'a', (int) (byte) 100);
        java.util.BitSet bitSet38 = org.apache.commons.lang3.ArrayUtils.indexesOf(doubleArray29, (double) (short) 1, (double) (-2));
        int int40 = org.apache.commons.lang3.ArrayUtils.lastIndexOf((java.lang.Object[]) shortArray14, (java.lang.Object) (short) 1, 2147483640);
        short[] shortArray41 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        short[] shortArray42 = org.apache.commons.lang3.ArrayUtils.concat(shortArray14);
        short[] shortArray48 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray54 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray60 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray66 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[] shortArray72 = new short[] { (byte) 1, (short) 1, (short) 0, (byte) 100, (byte) 100 };
        short[][] shortArray73 = new short[][] { shortArray48, shortArray54, shortArray60, shortArray66, shortArray72 };
        short[] shortArray74 = org.apache.commons.lang3.ArrayUtils.concat(shortArray73);
        short[][] shortArray75 = org.apache.commons.lang3.ArrayUtils.addAll(shortArray14, shortArray73);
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
        org.junit.Assert.assertNotNull(shortArray8);
        org.junit.Assert.assertArrayEquals(shortArray8, new short[] {});
        org.junit.Assert.assertNotNull(shortArray9);
        org.junit.Assert.assertArrayEquals(shortArray9, new short[] {});
        org.junit.Assert.assertNotNull(shortArray10);
        org.junit.Assert.assertArrayEquals(shortArray10, new short[] {});
        org.junit.Assert.assertNotNull(shortArray11);
        org.junit.Assert.assertArrayEquals(shortArray11, new short[] {});
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray13);
        org.junit.Assert.assertArrayEquals(shortArray13, new short[] {});
        org.junit.Assert.assertNotNull(shortArray14);
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] {});
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new short[] {});
        org.junit.Assert.assertNotNull(doubleArray23);
        org.junit.Assert.assertArrayEquals(doubleArray23, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray25);
        org.junit.Assert.assertArrayEquals(doubleArray25, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray26);
        org.junit.Assert.assertArrayEquals(doubleArray26, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(doubleArray29);
        org.junit.Assert.assertArrayEquals(doubleArray29, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + (-1) + "'", int31 == (-1));
        org.junit.Assert.assertNotNull(bitSet38);
        org.junit.Assert.assertEquals(bitSet38.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + (-1) + "'", int40 == (-1));
        org.junit.Assert.assertNotNull(shortArray41);
        org.junit.Assert.assertArrayEquals(shortArray41, new short[] {});
        org.junit.Assert.assertNotNull(shortArray42);
        org.junit.Assert.assertArrayEquals(shortArray42, new short[] {});
        org.junit.Assert.assertNotNull(shortArray48);
        org.junit.Assert.assertArrayEquals(shortArray48, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray54);
        org.junit.Assert.assertArrayEquals(shortArray54, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray60);
        org.junit.Assert.assertArrayEquals(shortArray60, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray66);
        org.junit.Assert.assertArrayEquals(shortArray66, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray72);
        org.junit.Assert.assertArrayEquals(shortArray72, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray73);
        org.junit.Assert.assertNotNull(shortArray74);
        org.junit.Assert.assertArrayEquals(shortArray74, new short[] { (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100, (short) 1, (short) 1, (short) 0, (short) 100, (short) 100 });
        org.junit.Assert.assertNotNull(shortArray75);
    }

    @Test
    public void test5158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5158");
        java.lang.Byte[] byteArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray0);
        java.util.BitSet bitSet4 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray1, (byte) -1, (-1));
        byte[] byteArray6 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray1, (byte) 6);
        byte[] byteArray11 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray17 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray11, byteArray17);
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray17, (byte) 10);
        int int23 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray20, (byte) 0, 5);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray1, byteArray20);
        boolean boolean26 = org.apache.commons.lang3.ArrayUtils.contains(byteArray1, (byte) 6);
        byte[] byteArray28 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray1, (byte) 0);
        byte[] byteArray33 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray39 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean40 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray33, byteArray39);
        java.lang.Byte[] byteArray41 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray33);
        byte[] byteArray46 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray52 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean53 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray46, byteArray52);
        byte[] byteArray54 = org.apache.commons.lang3.ArrayUtils.removeElements(byteArray33, byteArray46);
        byte[] byteArray55 = org.apache.commons.lang3.ArrayUtils.addAll(byteArray28, byteArray46);
        java.util.BitSet bitSet58 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray55, (byte) 100, (int) (byte) 2);
        boolean boolean59 = org.apache.commons.lang3.ArrayUtils.isEmpty(byteArray55);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray55, (int) (byte) 1);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet4);
        org.junit.Assert.assertEquals(bitSet4.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 5 + "'", int23 == 5);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new java.lang.Byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 0, (byte) 0, (byte) -1, (byte) 100 });
        org.junit.Assert.assertNotNull(bitSet58);
        org.junit.Assert.assertEquals(bitSet58.toString(), "{2}");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test5159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5159");
        java.lang.Float[] floatArray0 = new java.lang.Float[] {};
        java.lang.Float[] floatArray1 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        float[] floatArray3 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray0, (float) (byte) -1);
        java.lang.Float[] floatArray4 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray0);
        java.lang.Float[] floatArray5 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray4);
        java.lang.Float[] floatArray6 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray4);
        float[] floatArray7 = org.apache.commons.lang3.ArrayUtils.toPrimitive(floatArray6);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray1);
        org.junit.Assert.assertArrayEquals(floatArray1, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray3);
        org.junit.Assert.assertArrayEquals(floatArray3, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray4);
        org.junit.Assert.assertArrayEquals(floatArray4, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray6);
        org.junit.Assert.assertArrayEquals(floatArray6, new java.lang.Float[] {});
        org.junit.Assert.assertNotNull(floatArray7);
        org.junit.Assert.assertArrayEquals(floatArray7, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test5160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5160");
        long[] longArray3 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray3, (int) (byte) 100);
        long[] longArray7 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray3, (long) (byte) 1);
        boolean boolean8 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray3);
        boolean boolean9 = org.apache.commons.lang3.ArrayUtils.isSorted(longArray3);
        long[] longArray11 = org.apache.commons.lang3.ArrayUtils.removeElement(longArray3, (long) (byte) 10);
        org.apache.commons.lang3.ArrayUtils.shift(longArray11, 0);
        long[] longArray15 = org.apache.commons.lang3.ArrayUtils.add(longArray11, 100L);
        long[] longArray16 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray11);
        long[] longArray17 = org.apache.commons.lang3.ArrayUtils.clone(longArray11);
        org.apache.commons.lang3.ArrayUtils.swap(longArray11, 99, 104);
        long[] longArray21 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray11);
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray7);
        org.junit.Assert.assertArrayEquals(longArray7, new long[] { 10L, 10L });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray15);
        org.junit.Assert.assertArrayEquals(longArray15, new long[] { 1L, 10L, 100L });
        org.junit.Assert.assertNotNull(longArray16);
        org.junit.Assert.assertArrayEquals(longArray16, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray17);
        org.junit.Assert.assertArrayEquals(longArray17, new long[] { 1L, 10L });
        org.junit.Assert.assertNotNull(longArray21);
        org.junit.Assert.assertArrayEquals(longArray21, new long[] { 1L, 10L });
    }

    @Test
    public void test5161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5161");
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
        long long33 = mutableInt1.longValue();
        int int35 = mutableInt1.getAndAdd((java.lang.Number) 0.0f);
        int int36 = mutableInt1.intValue();
        int int37 = mutableInt1.intValue();
        java.lang.Integer int38 = mutableInt1.getValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(mutableArray16);
        org.junit.Assert.assertNotNull(numberMutableArray17);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(numberMutableArray31);
        org.junit.Assert.assertArrayEquals(numberMutableArray31, new org.apache.commons.lang3.mutable.Mutable[] {});
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + long33 + "' != '" + 1L + "'", long33 == 1L);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 1 + "'", int35 == 1);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 1 + "'", int36 == 1);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 1 + "'", int37 == 1);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 1 + "'", int38 == 1);
    }

    @Test
    public void test5162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5162");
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
        java.util.BitSet bitSet81 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray67, (float) 112L);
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
        org.junit.Assert.assertNotNull(bitSet81);
        org.junit.Assert.assertEquals(bitSet81.toString(), "{}");
    }

    @Test
    public void test5163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5163");
        float[] floatArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray0, 10, (int) (short) 0);
        int int5 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(floatArray0, (float) 2147483640);
        float[] floatArray11 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet14 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray11, (float) (short) 0, (int) (short) -1);
        float[] floatArray15 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray15, 10, (int) (short) 0);
        boolean boolean19 = org.apache.commons.lang3.ArrayUtils.isSameLength(floatArray11, floatArray15);
        float[] floatArray21 = org.apache.commons.lang3.ArrayUtils.removeElement(floatArray11, (float) 2147483639);
        float[] floatArray22 = org.apache.commons.lang3.ArrayUtils.clone(floatArray11);
        float[] floatArray24 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(floatArray22, (float) (byte) 1);
        float[] floatArray25 = org.apache.commons.lang3.ArrayUtils.removeElements(floatArray0, floatArray24);
        float[] floatArray27 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(floatArray0, (float) (short) 0);
        float[] floatArray29 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(floatArray0, (float) 124);
        float[] floatArray30 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray29);
        org.junit.Assert.assertNotNull(floatArray0);
        org.junit.Assert.assertArrayEquals(floatArray0, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet14);
        org.junit.Assert.assertEquals(bitSet14.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray15);
        org.junit.Assert.assertArrayEquals(floatArray15, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(floatArray21);
        org.junit.Assert.assertArrayEquals(floatArray21, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray22);
        org.junit.Assert.assertArrayEquals(floatArray22, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray24);
        org.junit.Assert.assertArrayEquals(floatArray24, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray25);
        org.junit.Assert.assertArrayEquals(floatArray25, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray27);
        org.junit.Assert.assertArrayEquals(floatArray27, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray29);
        org.junit.Assert.assertArrayEquals(floatArray29, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray30);
        org.junit.Assert.assertArrayEquals(floatArray30, new float[] {}, (float) 1.0E-15);
    }

    @Test
    public void test5164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5164");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray10, (byte) 10);
        boolean boolean14 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray10);
        byte[] byteArray16 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray10, (byte) 0);
        int int18 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray10, (byte) 2);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1 });
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
    }

    @Test
    public void test5165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5165");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray10);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray4, (int) (short) 1);
        byte[] byteArray15 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences(byteArray4, (byte) 100);
        byte[] byteArray20 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray26 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean27 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray20, byteArray26);
        byte[] byteArray29 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray26, (byte) 10);
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray4, byteArray26);
        byte[] byteArray33 = org.apache.commons.lang3.ArrayUtils.subarray(byteArray26, (int) (byte) -1, 10);
        int int35 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(byteArray26, (byte) 5);
        byte[] byteArray37 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(byteArray26, (byte) 1);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 0, (byte) -1, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 0, (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + (-1) + "'", int35 == (-1));
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 100, (byte) -1, (byte) 0 });
    }

    @Test
    public void test5166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5166");
        long[] longArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_LONG_ARRAY;
        java.lang.Long[] longArray1 = org.apache.commons.lang3.ArrayUtils.toObject(longArray0);
        long[] longArray3 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray1, 0L);
        long[] longArray4 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray1);
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new long[] {});
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new java.lang.Long[] {});
        org.junit.Assert.assertNotNull(longArray3);
        org.junit.Assert.assertArrayEquals(longArray3, new long[] {});
        org.junit.Assert.assertNotNull(longArray4);
        org.junit.Assert.assertArrayEquals(longArray4, new long[] {});
    }

    @Test
    public void test5167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5167");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt((int) (byte) 1);
        int int2 = mutableInt1.intValue();
        int int4 = mutableInt1.addAndGet((-2));
        int int6 = mutableInt1.addAndGet(207);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 206 + "'", int6 == 206);
    }

    @Test
    public void test5168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5168");
        java.lang.String[] strArray0 = new java.lang.String[] {};
        java.lang.String[] strArray1 = new java.lang.String[] {};
        java.lang.String[] strArray2 = new java.lang.String[] {};
        java.lang.String[] strArray3 = new java.lang.String[] {};
        java.lang.String[][] strArray4 = new java.lang.String[][] { strArray0, strArray1, strArray2, strArray3 };
        java.lang.String[] strArray5 = new java.lang.String[] {};
        java.lang.String[] strArray6 = new java.lang.String[] {};
        java.lang.String[] strArray7 = new java.lang.String[] {};
        java.lang.String[] strArray8 = new java.lang.String[] {};
        java.lang.String[][] strArray9 = new java.lang.String[][] { strArray5, strArray6, strArray7, strArray8 };
        java.lang.String[] strArray10 = new java.lang.String[] {};
        java.lang.String[] strArray11 = new java.lang.String[] {};
        java.lang.String[] strArray12 = new java.lang.String[] {};
        java.lang.String[] strArray13 = new java.lang.String[] {};
        java.lang.String[][] strArray14 = new java.lang.String[][] { strArray10, strArray11, strArray12, strArray13 };
        java.lang.String[] strArray15 = new java.lang.String[] {};
        java.lang.String[] strArray16 = new java.lang.String[] {};
        java.lang.String[] strArray17 = new java.lang.String[] {};
        java.lang.String[] strArray18 = new java.lang.String[] {};
        java.lang.String[][] strArray19 = new java.lang.String[][] { strArray15, strArray16, strArray17, strArray18 };
        java.lang.String[] strArray20 = new java.lang.String[] {};
        java.lang.String[] strArray21 = new java.lang.String[] {};
        java.lang.String[] strArray22 = new java.lang.String[] {};
        java.lang.String[] strArray23 = new java.lang.String[] {};
        java.lang.String[][] strArray24 = new java.lang.String[][] { strArray20, strArray21, strArray22, strArray23 };
        java.lang.String[][][] strArray25 = new java.lang.String[][][] { strArray4, strArray9, strArray14, strArray19, strArray24 };
        java.lang.String[] strArray32 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[] strArray38 = new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" };
        java.lang.String[][] strArray39 = new java.lang.String[][] { strArray32, strArray38 };
        java.lang.String[] strArray41 = new java.lang.String[] { "" };
        java.lang.String[] strArray42 = new java.lang.String[] {};
        java.lang.String[] strArray43 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray41, strArray42);
        java.lang.String[] strArray44 = null;
        java.lang.String[] strArray45 = org.apache.commons.lang3.ArrayUtils.removeElements(strArray42, strArray44);
        java.lang.CharSequence[] charSequenceArray47 = new java.lang.CharSequence[] { "" };
        java.lang.CharSequence[] charSequenceArray48 = org.apache.commons.lang3.ArrayUtils.removeElements((java.lang.CharSequence[]) strArray42, charSequenceArray47);
        java.lang.String[][] strArray49 = org.apache.commons.lang3.ArrayUtils.add(strArray39, strArray42);
        java.lang.String[][][] strArray50 = org.apache.commons.lang3.ArrayUtils.add(strArray25, 0, strArray39);
        boolean[] booleanArray54 = new boolean[] { true, false, true };
        boolean[] booleanArray58 = new boolean[] { true, false, true };
        boolean[][] booleanArray59 = new boolean[][] { booleanArray54, booleanArray58 };
        boolean[][] booleanArray62 = org.apache.commons.lang3.ArrayUtils.subarray(booleanArray59, (int) '4', (int) (byte) 100);
        org.apache.commons.lang3.ArrayUtils.shift((java.lang.Object[]) booleanArray62, (int) (short) 10, (int) ' ', (int) (short) 0);
        boolean[] booleanArray67 = org.apache.commons.lang3.ArrayUtils.concat(booleanArray62);
        boolean boolean68 = org.apache.commons.lang3.ArrayUtils.contains((java.lang.Object[]) strArray25, (java.lang.Object) booleanArray67);
        short[] shortArray74 = new short[] { (byte) -1, (short) -1, (byte) 10, (byte) -1, (byte) 100 };
        boolean boolean75 = org.apache.commons.lang3.ArrayUtils.isSorted(shortArray74);
        short[] shortArray77 = org.apache.commons.lang3.ArrayUtils.remove(shortArray74, 0);
        org.apache.commons.lang3.ArrayUtils.shift(shortArray74, 3);
        org.apache.commons.lang3.ArrayUtils.swap(shortArray74, 5, (int) ' ');
        int int85 = org.apache.commons.lang3.ArrayUtils.indexOf(shortArray74, (short) 0, 101);
        java.lang.Short[] shortArray86 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray74);
        java.lang.Object[][] objArray87 = org.apache.commons.lang3.ArrayUtils.removeAllOccurences((java.lang.Object[][]) strArray25, (java.lang.Object[]) shortArray86);
        java.util.Random random88 = null;
        org.apache.commons.lang3.ArrayUtils.shuffle((java.lang.Object[]) shortArray86, random88);
        org.junit.Assert.assertNotNull(strArray0);
        org.junit.Assert.assertArrayEquals(strArray0, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray1);
        org.junit.Assert.assertArrayEquals(strArray1, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray2);
        org.junit.Assert.assertArrayEquals(strArray2, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray3);
        org.junit.Assert.assertArrayEquals(strArray3, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray4);
        org.junit.Assert.assertNotNull(strArray5);
        org.junit.Assert.assertArrayEquals(strArray5, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray6);
        org.junit.Assert.assertArrayEquals(strArray6, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray7);
        org.junit.Assert.assertArrayEquals(strArray7, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray12);
        org.junit.Assert.assertArrayEquals(strArray12, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray16);
        org.junit.Assert.assertArrayEquals(strArray16, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray17);
        org.junit.Assert.assertArrayEquals(strArray17, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray19);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray21);
        org.junit.Assert.assertArrayEquals(strArray21, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray22);
        org.junit.Assert.assertArrayEquals(strArray22, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray23);
        org.junit.Assert.assertArrayEquals(strArray23, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray24);
        org.junit.Assert.assertNotNull(strArray25);
        org.junit.Assert.assertNotNull(strArray32);
        org.junit.Assert.assertArrayEquals(strArray32, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray38);
        org.junit.Assert.assertArrayEquals(strArray38, new java.lang.String[] { "", "", "", "{false,true,false,true}", "hi!" });
        org.junit.Assert.assertNotNull(strArray39);
        org.junit.Assert.assertNotNull(strArray41);
        org.junit.Assert.assertArrayEquals(strArray41, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray42);
        org.junit.Assert.assertArrayEquals(strArray42, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray43);
        org.junit.Assert.assertArrayEquals(strArray43, new java.lang.String[] { "" });
        org.junit.Assert.assertNotNull(strArray45);
        org.junit.Assert.assertArrayEquals(strArray45, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(charSequenceArray47);
        org.junit.Assert.assertNotNull(charSequenceArray48);
        org.junit.Assert.assertArrayEquals(charSequenceArray48, new java.lang.String[] {});
        org.junit.Assert.assertNotNull(strArray49);
        org.junit.Assert.assertNotNull(strArray50);
        org.junit.Assert.assertNotNull(booleanArray54);
        assertBooleanArrayEquals(booleanArray54, new boolean[] { true, false, true });
        org.junit.Assert.assertNotNull(booleanArray58);
        assertBooleanArrayEquals(booleanArray58, new boolean[] { true, false, true });
        org.junit.Assert.assertNotNull(booleanArray59);
        org.junit.Assert.assertNotNull(booleanArray62);
        org.junit.Assert.assertArrayEquals(booleanArray62, new boolean[][] {});
        org.junit.Assert.assertNotNull(booleanArray67);
        assertBooleanArrayEquals(booleanArray67, new boolean[] {});
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(shortArray74);
        org.junit.Assert.assertArrayEquals(shortArray74, new short[] { (short) 10, (short) -1, (short) 100, (short) -1, (short) -1 });
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(shortArray77);
        org.junit.Assert.assertArrayEquals(shortArray77, new short[] { (short) -1, (short) 10, (short) -1, (short) 100 });
        org.junit.Assert.assertTrue("'" + int85 + "' != '" + (-1) + "'", int85 == (-1));
        org.junit.Assert.assertNotNull(shortArray86);
        org.junit.Assert.assertArrayEquals(shortArray86, new java.lang.Short[] { (short) 10, (short) -1, (short) 100, (short) -1, (short) -1 });
        org.junit.Assert.assertNotNull(objArray87);
    }

    @Test
    public void test5169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5169");
        java.lang.Long[][][][] longArray0 = new java.lang.Long[][][][] {};
        java.lang.Long[][][][] longArray1 = new java.lang.Long[][][][] {};
        java.lang.Long[][][][] longArray2 = org.apache.commons.lang3.ArrayUtils.nullTo(longArray0, longArray1);
        long[] longArray6 = new long[] { 10L, 10, 1L };
        org.apache.commons.lang3.ArrayUtils.shift(longArray6, (int) (byte) 100);
        java.lang.Long[] longArray9 = org.apache.commons.lang3.ArrayUtils.toObject(longArray6);
        long[] longArray10 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray9);
        java.lang.Long[] longArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(longArray9);
        long[] longArray13 = org.apache.commons.lang3.ArrayUtils.toPrimitive(longArray11, (long) (byte) 6);
        java.util.BitSet bitSet15 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray13, (long) 101);
        boolean boolean16 = org.apache.commons.lang3.ArrayUtils.isEmpty(longArray13);
        long[] longArray18 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(longArray13, 1L);
        long[] longArray20 = org.apache.commons.lang3.ArrayUtils.removeElement(longArray13, (long) 193);
        java.util.BitSet bitSet22 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) longArray0, (java.lang.Object) longArray20, (-1));
        java.util.BitSet bitSet24 = org.apache.commons.lang3.ArrayUtils.indexesOf(longArray20, (long) 194);
        int int27 = org.apache.commons.lang3.ArrayUtils.indexOf(longArray20, (long) (short) 4, (int) (short) 1);
        org.apache.commons.lang3.ArrayUtils.shift(longArray20, 57, 2147483639, (int) (short) 91);
        org.junit.Assert.assertNotNull(longArray0);
        org.junit.Assert.assertArrayEquals(longArray0, new java.lang.Long[][][][] {});
        org.junit.Assert.assertNotNull(longArray1);
        org.junit.Assert.assertArrayEquals(longArray1, new java.lang.Long[][][][] {});
        org.junit.Assert.assertNotNull(longArray2);
        org.junit.Assert.assertArrayEquals(longArray2, new java.lang.Long[][][][] {});
        org.junit.Assert.assertNotNull(longArray6);
        org.junit.Assert.assertArrayEquals(longArray6, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray9);
        org.junit.Assert.assertArrayEquals(longArray9, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray10);
        org.junit.Assert.assertArrayEquals(longArray10, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray11);
        org.junit.Assert.assertArrayEquals(longArray11, new java.lang.Long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(longArray13);
        org.junit.Assert.assertArrayEquals(longArray13, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet15);
        org.junit.Assert.assertEquals(bitSet15.toString(), "{}");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(longArray18);
        org.junit.Assert.assertArrayEquals(longArray18, new long[] { 10L, 10L });
        org.junit.Assert.assertNotNull(longArray20);
        org.junit.Assert.assertArrayEquals(longArray20, new long[] { 1L, 10L, 10L });
        org.junit.Assert.assertNotNull(bitSet22);
        org.junit.Assert.assertEquals(bitSet22.toString(), "{}");
        org.junit.Assert.assertNotNull(bitSet24);
        org.junit.Assert.assertEquals(bitSet24.toString(), "{}");
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + (-1) + "'", int27 == (-1));
    }

    @Test
    public void test5170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5170");
        short[] shortArray6 = new short[] { (short) -1, (byte) 10, (short) 1, (short) -1, (byte) 100, (short) 1 };
        org.apache.commons.lang3.ArrayUtils.reverse(shortArray6, (int) '#', 1);
        short[] shortArray12 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, (int) 'a', (int) (byte) 100);
        short[] shortArray15 = org.apache.commons.lang3.ArrayUtils.subarray(shortArray6, 1, (int) (byte) 100);
        java.lang.Short[] shortArray16 = org.apache.commons.lang3.ArrayUtils.toObject(shortArray6);
        java.lang.Short[] shortArray17 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(shortArray16);
        java.lang.Class<?> wildcardClass18 = shortArray16.getClass();
        org.junit.Assert.assertNotNull(shortArray6);
        org.junit.Assert.assertArrayEquals(shortArray6, new short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray12);
        org.junit.Assert.assertArrayEquals(shortArray12, new short[] {});
        org.junit.Assert.assertNotNull(shortArray15);
        org.junit.Assert.assertArrayEquals(shortArray15, new short[] { (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray16);
        org.junit.Assert.assertArrayEquals(shortArray16, new java.lang.Short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(shortArray17);
        org.junit.Assert.assertArrayEquals(shortArray17, new java.lang.Short[] { (short) -1, (short) 10, (short) 1, (short) -1, (short) 100, (short) 1 });
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test5171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5171");
        org.apache.commons.lang3.mutable.MutableInt mutableInt1 = new org.apache.commons.lang3.mutable.MutableInt(56);
        int int2 = mutableInt1.getAndIncrement();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 56 + "'", int2 == 56);
    }

    @Test
    public void test5172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5172");
        byte[] byteArray1 = new byte[] { (byte) -1 };
        byte[] byteArray3 = org.apache.commons.lang3.ArrayUtils.add(byteArray1, (byte) 0);
        byte[] byteArray5 = new byte[] { (byte) -1 };
        byte[] byteArray7 = org.apache.commons.lang3.ArrayUtils.add(byteArray5, (byte) 0);
        int int10 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray5, (byte) 10, (int) (byte) 10);
        boolean boolean11 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray3, byteArray5);
        java.lang.Byte[] byteArray12 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray13 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray12);
        java.util.BitSet bitSet16 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray13, (byte) -1, (-1));
        byte[] byteArray18 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray13, (byte) 6);
        byte[] byteArray23 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean30 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray23, byteArray29);
        byte[] byteArray32 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray29, (byte) 10);
        int int35 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray32, (byte) 0, 5);
        boolean boolean36 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray13, byteArray32);
        boolean boolean37 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray5, byteArray13);
        org.apache.commons.lang3.ArrayUtils.shift(byteArray5, 194);
        byte[] byteArray40 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(byteArray5);
        boolean boolean41 = org.apache.commons.lang3.ArrayUtils.isNotEmpty(byteArray40);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -1 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet16);
        org.junit.Assert.assertEquals(bitSet16.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 5 + "'", int35 == 5);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) -1 });
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test5173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5173");
        float[] floatArray5 = new float[] { 3, (byte) 0, 10L, 100L, 0 };
        java.util.BitSet bitSet8 = org.apache.commons.lang3.ArrayUtils.indexesOf(floatArray5, (float) (short) 0, (int) (short) -1);
        float[] floatArray10 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray5, (-1.0f));
        float[] floatArray11 = org.apache.commons.lang3.ArrayUtils.nullToEmpty(floatArray10);
        float[] floatArray12 = org.apache.commons.lang3.ArrayUtils.EMPTY_FLOAT_ARRAY;
        org.apache.commons.lang3.ArrayUtils.swap(floatArray12, 10, (int) (short) 0);
        float[] floatArray17 = org.apache.commons.lang3.ArrayUtils.addFirst(floatArray12, (float) (short) -1);
        int int19 = org.apache.commons.lang3.ArrayUtils.indexOf(floatArray17, (float) (byte) 10);
        float[] floatArray20 = org.apache.commons.lang3.ArrayUtils.removeElements(floatArray11, floatArray17);
        org.apache.commons.lang3.ArrayUtils.shuffle(floatArray20);
        org.apache.commons.lang3.ArrayUtils.reverse(floatArray20, 0, 85);
        org.junit.Assert.assertNotNull(floatArray5);
        org.junit.Assert.assertArrayEquals(floatArray5, new float[] { 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet8);
        org.junit.Assert.assertEquals(bitSet8.toString(), "{1, 4}");
        org.junit.Assert.assertNotNull(floatArray10);
        org.junit.Assert.assertArrayEquals(floatArray10, new float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray11);
        org.junit.Assert.assertArrayEquals(floatArray11, new float[] { (-1.0f), 3.0f, 0.0f, 10.0f, 100.0f, 0.0f }, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray12);
        org.junit.Assert.assertArrayEquals(floatArray12, new float[] {}, (float) 1.0E-15);
        org.junit.Assert.assertNotNull(floatArray17);
        org.junit.Assert.assertArrayEquals(floatArray17, new float[] { (-1.0f) }, (float) 1.0E-15);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + (-1) + "'", int19 == (-1));
        org.junit.Assert.assertNotNull(floatArray20);
// flaky "17) test5173(org.apache.commons.lang3.ArrayUtilsRandoopTest10)":         org.junit.Assert.assertArrayEquals(floatArray20, new float[] { 0.0f, 10.0f, 0.0f, 3.0f, 100.0f }, (float) 1.0E-15);
    }

    @Test
    public void test5174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5174");
        java.lang.Byte[] byteArray0 = org.apache.commons.lang3.ArrayUtils.EMPTY_BYTE_OBJECT_ARRAY;
        byte[] byteArray1 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray0);
        java.util.BitSet bitSet4 = org.apache.commons.lang3.ArrayUtils.indexesOf(byteArray1, (byte) -1, (-1));
        byte[] byteArray6 = org.apache.commons.lang3.ArrayUtils.removeElement(byteArray1, (byte) 6);
        byte[] byteArray11 = new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 };
        byte[] byteArray17 = new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 };
        boolean boolean18 = org.apache.commons.lang3.ArrayUtils.startsWith(byteArray11, byteArray17);
        byte[] byteArray20 = org.apache.commons.lang3.ArrayUtils.addFirst(byteArray17, (byte) 10);
        int int23 = org.apache.commons.lang3.ArrayUtils.indexOf(byteArray20, (byte) 0, 5);
        boolean boolean24 = org.apache.commons.lang3.ArrayUtils.isSameLength(byteArray1, byteArray20);
        java.lang.Byte[] byteArray25 = org.apache.commons.lang3.ArrayUtils.toObject(byteArray1);
        byte[] byteArray27 = org.apache.commons.lang3.ArrayUtils.toPrimitive(byteArray25, (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = org.apache.commons.lang3.ArrayUtils.remove(byteArray27, (-6));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Index: -6, Length: 0");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(bitSet4);
        org.junit.Assert.assertEquals(bitSet4.toString(), "{}");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 100, (byte) 1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 5 + "'", int23 == 5);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new java.lang.Byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
    }

    @Test
    public void test5175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5175");
        org.apache.commons.lang3.ArrayUtils.SOFT_MAX_ARRAY_LENGTH = (byte) 1;
    }

    @Test
    public void test5176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5176");
        double[] doubleArray0 = null;
        double[] doubleArray2 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray0, (double) 2147483640);
        org.junit.Assert.assertNull(doubleArray2);
    }

    @Test
    public void test5177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ArrayUtilsRandoopTest10.test5177");
        java.lang.Throwable throwable0 = null;
        java.lang.Throwable[] throwableArray1 = new java.lang.Throwable[] { throwable0 };
        java.lang.Throwable throwable2 = null;
        java.lang.Throwable[] throwableArray3 = new java.lang.Throwable[] { throwable2 };
        java.lang.Throwable[][] throwableArray4 = new java.lang.Throwable[][] { throwableArray1, throwableArray3 };
        java.lang.Throwable throwable5 = null;
        java.lang.Throwable[] throwableArray6 = new java.lang.Throwable[] { throwable5 };
        java.lang.Throwable throwable7 = null;
        java.lang.Throwable[] throwableArray8 = new java.lang.Throwable[] { throwable7 };
        java.lang.Throwable throwable9 = null;
        java.lang.Throwable[] throwableArray10 = new java.lang.Throwable[] { throwable9 };
        java.lang.Throwable throwable11 = null;
        java.lang.Throwable[] throwableArray12 = new java.lang.Throwable[] { throwable11 };
        java.lang.Throwable[][] throwableArray13 = new java.lang.Throwable[][] { throwableArray6, throwableArray8, throwableArray10, throwableArray12 };
        java.lang.Throwable[][] throwableArray14 = org.apache.commons.lang3.ArrayUtils.addAll(throwableArray4, throwableArray13);
        java.lang.Throwable throwable15 = null;
        java.lang.Throwable[] throwableArray16 = new java.lang.Throwable[] { throwable15 };
        java.lang.Throwable throwable17 = null;
        java.lang.Throwable[] throwableArray18 = new java.lang.Throwable[] { throwable17 };
        java.lang.Throwable[][] throwableArray19 = new java.lang.Throwable[][] { throwableArray16, throwableArray18 };
        java.lang.Throwable throwable20 = null;
        java.lang.Throwable[] throwableArray21 = new java.lang.Throwable[] { throwable20 };
        java.lang.Throwable throwable22 = null;
        java.lang.Throwable[] throwableArray23 = new java.lang.Throwable[] { throwable22 };
        java.lang.Throwable throwable24 = null;
        java.lang.Throwable[] throwableArray25 = new java.lang.Throwable[] { throwable24 };
        java.lang.Throwable throwable26 = null;
        java.lang.Throwable[] throwableArray27 = new java.lang.Throwable[] { throwable26 };
        java.lang.Throwable[][] throwableArray28 = new java.lang.Throwable[][] { throwableArray21, throwableArray23, throwableArray25, throwableArray27 };
        java.lang.Throwable[][] throwableArray29 = org.apache.commons.lang3.ArrayUtils.addAll(throwableArray19, throwableArray28);
        java.lang.Throwable[][] throwableArray30 = org.apache.commons.lang3.ArrayUtils.nullTo(throwableArray13, throwableArray19);
        double[] doubleArray37 = new double[] { 100.0f, (byte) 0, 10.0f, 10.0d, (-1.0f), (byte) 1 };
        org.apache.commons.lang3.ArrayUtils.shift(doubleArray37, (int) (short) 0, (int) (byte) 100, (int) 'a');
        double[] doubleArray47 = new double[] { 'a', (-1L), 1, (-1), (byte) 100 };
        double[] doubleArray49 = org.apache.commons.lang3.ArrayUtils.removeAllOccurrences(doubleArray47, (double) 10L);
        double[] doubleArray50 = new double[] {};
        boolean boolean52 = org.apache.commons.lang3.ArrayUtils.contains(doubleArray50, 0.0d);
        double[] doubleArray53 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray47, doubleArray50);
        double[] doubleArray54 = org.apache.commons.lang3.ArrayUtils.addAll(doubleArray37, doubleArray47);
        int int57 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray47, (double) (short) 1, (int) '4');
        int int60 = org.apache.commons.lang3.ArrayUtils.lastIndexOf(doubleArray47, (double) 100.0f, 9);
        double[] doubleArray63 = org.apache.commons.lang3.ArrayUtils.subarray(doubleArray47, 3, 10);
        double[] doubleArray65 = org.apache.commons.lang3.ArrayUtils.addFirst(doubleArray63, (double) 3);
        double[] doubleArray68 = org.apache.commons.lang3.ArrayUtils.add(doubleArray63, 0, (double) (short) 10);
        org.apache.commons.lang3.ArrayUtils.swap(doubleArray63, 102, (int) (short) -2, (-2147483646));
        java.util.BitSet bitSet73 = org.apache.commons.lang3.ArrayUtils.indexesOf((java.lang.Object[]) throwableArray13, (java.lang.Object) doubleArray63);
        org.junit.Assert.assertNotNull(throwableArray1);
        org.junit.Assert.assertArrayEquals(throwableArray1, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray3);
        org.junit.Assert.assertArrayEquals(throwableArray3, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray4);
        org.junit.Assert.assertNotNull(throwableArray6);
        org.junit.Assert.assertArrayEquals(throwableArray6, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray8);
        org.junit.Assert.assertArrayEquals(throwableArray8, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray10);
        org.junit.Assert.assertArrayEquals(throwableArray10, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray12);
        org.junit.Assert.assertArrayEquals(throwableArray12, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray13);
        org.junit.Assert.assertNotNull(throwableArray14);
        org.junit.Assert.assertNotNull(throwableArray16);
        org.junit.Assert.assertArrayEquals(throwableArray16, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray18);
        org.junit.Assert.assertArrayEquals(throwableArray18, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray19);
        org.junit.Assert.assertNotNull(throwableArray21);
        org.junit.Assert.assertArrayEquals(throwableArray21, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray23);
        org.junit.Assert.assertArrayEquals(throwableArray23, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray25);
        org.junit.Assert.assertArrayEquals(throwableArray25, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray27);
        org.junit.Assert.assertArrayEquals(throwableArray27, new java.lang.Throwable[] { null });
        org.junit.Assert.assertNotNull(throwableArray28);
        org.junit.Assert.assertNotNull(throwableArray29);
        org.junit.Assert.assertNotNull(throwableArray30);
        org.junit.Assert.assertNotNull(doubleArray37);
        org.junit.Assert.assertArrayEquals(doubleArray37, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d) }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray47);
        org.junit.Assert.assertArrayEquals(doubleArray47, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray49);
        org.junit.Assert.assertArrayEquals(doubleArray49, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray50);
        org.junit.Assert.assertArrayEquals(doubleArray50, new double[] {}, 1.0E-15);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(doubleArray53);
        org.junit.Assert.assertArrayEquals(doubleArray53, new double[] { 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray54);
        org.junit.Assert.assertArrayEquals(doubleArray54, new double[] { 1.0d, 100.0d, 0.0d, 10.0d, 10.0d, (-1.0d), 97.0d, (-1.0d), 1.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 2 + "'", int57 == 2);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 4 + "'", int60 == 4);
        org.junit.Assert.assertNotNull(doubleArray63);
        org.junit.Assert.assertArrayEquals(doubleArray63, new double[] { (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray65);
        org.junit.Assert.assertArrayEquals(doubleArray65, new double[] { 3.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(doubleArray68);
        org.junit.Assert.assertArrayEquals(doubleArray68, new double[] { 10.0d, (-1.0d), 100.0d }, 1.0E-15);
        org.junit.Assert.assertNotNull(bitSet73);
        org.junit.Assert.assertEquals(bitSet73.toString(), "{}");
    }
}
